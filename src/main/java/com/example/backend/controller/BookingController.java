package com.example.backend.controller;

import com.example.backend.dto.BookingRequest;
import com.example.backend.model.*;
import com.example.backend.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Add Booking (user authenticated)
    @PostMapping("/add")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> addBooking(@RequestBody BookingRequest request, Authentication authentication) {
        String username = authentication.getName();
        Optional<User> userOpt = userRepository.findByUserName(username);
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found");
        }

        Optional<Schedule> scheduleOpt = scheduleRepository.findById(request.getScheduleId());
        if (scheduleOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Schedule not found");
        }

        Schedule schedule = scheduleOpt.get();
        Flight flight = schedule.getFlight();

        // Get fare based on travel class
        int farePerSeat;
        switch (request.getTravelClass().toLowerCase()) {
            case "business":
                farePerSeat = flight.getBusinessSeats();
                break;
            case "executive":
                farePerSeat = flight.getExecutiveSeats();
                break;
            default:
                farePerSeat = flight.getEconomySeats();
        }

        int totalPrice = farePerSeat * request.getNumSeats();

        Booking booking = new Booking();
        booking.setUser(userOpt.get());
        booking.setSchedule(schedule);
        booking.setNumSeats(request.getNumSeats());
        booking.setTravelClass(request.getTravelClass());
        booking.setTotalPrice(totalPrice);

        Booking saved = bookingRepository.save(booking);
        return ResponseEntity.ok("Booking successful. Total fare: ₹" + totalPrice);
    }

    // ✅ View Bookings (User can view their own, Admin can view all)
    @GetMapping("/view")
    @PreAuthorize("hasAnyRole('User', 'Admin')")
    public ResponseEntity<?> viewBookings(Authentication authentication) {
        String username = authentication.getName();
        Optional<User> userOpt = userRepository.findByUserName(username);

        if (userOpt.isEmpty()) return ResponseEntity.badRequest().body("User not found");

        User user = userOpt.get();
        if (user.getRole().equalsIgnoreCase("Admin")) {
            return ResponseEntity.ok(bookingRepository.findAll());
        } else {
            return ResponseEntity.ok(bookingRepository.findByUser(user));
        }
    }

    // ✅ Cancel Booking with refund logic
    @PutMapping("/cancel/{id}")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id, Authentication authentication) {
        Optional<Booking> bookingOpt = bookingRepository.findById(id);
        if (bookingOpt.isEmpty()) return ResponseEntity.badRequest().body("Booking not found");

        Booking booking = bookingOpt.get();

        if (!booking.getUser().getUserName().equals(authentication.getName())) {
            return ResponseEntity.status(403).body("Unauthorized to cancel this booking");
        }

        booking.setBookingStatus("Cancelled");
        bookingRepository.save(booking);

        // Calculate refund amount
        long daysBefore = ChronoUnit.DAYS.between(LocalDate.now(), booking.getSchedule().getScheduleDate());
        int refundPercentage = (daysBefore >= 2) ? 80 : 50;
        int refundAmount = (booking.getTotalPrice() * refundPercentage) / 100;

        String message = String.format(
            "Booking cancelled. Refund amount: ₹%d (%d%% of ₹%d)",
            refundAmount, refundPercentage, booking.getTotalPrice()
        );

        return ResponseEntity.ok(message);
    }
}
