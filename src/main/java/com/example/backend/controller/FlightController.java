package com.example.backend.controller;

import com.example.backend.model.Flight;
import com.example.backend.dto.FlightRequest;
import com.example.backend.model.Carrier;
import com.example.backend.repository.FlightRepository;
import com.example.backend.repository.CarrierRepository;
import com.example.backend.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private CarrierRepository carrierRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addFlight(@RequestBody FlightRequest flightRequest, HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();
        String token = extractToken(request);

        if (!isAdmin(token)) {
            response.put("success", false);
            response.put("message", "Access denied: Admins only.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        Optional<Carrier> carrierOpt = carrierRepository.findById(flightRequest.getCarrierId());

        if (carrierOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "Invalid carrier ID.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Flight flight = new Flight();
        flight.setCarrier(carrierOpt.get());
        flight.setOrigin(flightRequest.getOrigin());
        flight.setDestination(flightRequest.getDestination());
        flight.setAirFare(flightRequest.getAirFare());
        flight.setEconomySeats(flightRequest.getEconomySeats());
        flight.setBusinessSeats(flightRequest.getBusinessSeats());
        flight.setExecutiveSeats(flightRequest.getExecutiveSeats());

        Flight savedFlight = flightRepository.save(flight);

        response.put("success", true);
        response.put("message", "Flight added successfully.");
        response.put("data", savedFlight);
        return ResponseEntity.ok(response);
    }

    // ✅ Delete flight (Admin only)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteFlight(@PathVariable Long id, HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();
        String token = extractToken(request);

        if (!isAdmin(token)) {
            response.put("success", false);
            response.put("message", "Access denied: Admins only.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        if (!flightRepository.existsById(id)) {
            response.put("success", false);
            response.put("message", "Flight not found.");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        flightRepository.deleteById(id);
        response.put("success", true);
        response.put("message", "Flight deleted successfully.");
        return ResponseEntity.ok(response);
    }

    // ✅ View all flights (User + Admin)
    @GetMapping("/view")
    public ResponseEntity<Map<String, Object>> viewFlights() {
        Map<String, Object> response = new HashMap<>();
        List<Flight> flights = flightRepository.findAll();

        if (flights.isEmpty()) {
            response.put("success", false);
            response.put("message", "No flights available.");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("success", true);
        response.put("message", "Flights retrieved successfully.");
        response.put("data", flights);
        return ResponseEntity.ok(response);
    }

    // 🔧 Utility: Extract Bearer token
    private String extractToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }

    // 🔒 Utility: Check if token belongs to Admin
    private boolean isAdmin(String token) {
        return token != null &&
               jwtUtil.isTokenValid(token) &&
               "Admin".equalsIgnoreCase(jwtUtil.extractRole(token));
    }
}
