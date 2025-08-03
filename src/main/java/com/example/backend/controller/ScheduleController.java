package com.example.backend.controller;
import com.example.backend.dto.ScheduleRequest;
import com.example.backend.model.Flight;
import com.example.backend.model.Schedule;
import com.example.backend.repository.FlightRepository;
import com.example.backend.repository.ScheduleRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private FlightRepository flightRepository;

    // ✅ Add Schedule (Admin Only)
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> addSchedule(@RequestBody ScheduleRequest dto) {
        Optional<Flight> flightOpt = flightRepository.findById(dto.getFlightId());
        if (flightOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Flight not found.");
        }

        Schedule schedule = new Schedule();
        schedule.setFlight(flightOpt.get());
        schedule.setScheduleDate(dto.getScheduleDate());
        schedule.setDepartureTime(dto.getDepartureTime());
        schedule.setArrivalTime(dto.getArrivalTime());
        schedule.setStatus(dto.getStatus());

        Schedule saved = scheduleRepository.save(schedule);
        return ResponseEntity.ok(saved);
    }

    // ✅ View All Schedules (Accessible to all authenticated users)
    @GetMapping("/view")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<Schedule>> getAllSchedules() {
        List<Schedule> schedules = scheduleRepository.findAll();
        return ResponseEntity.ok(schedules);
    }
}
