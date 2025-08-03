package com.example.backend.controller;

import com.example.backend.dto.CarrierRequest;
import com.example.backend.model.Carrier;
import com.example.backend.repository.CarrierRepository;
import com.example.backend.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/carriers")
public class CarrierController {

    @Autowired
    private CarrierRepository carrierRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Add Carrier (Admin only)
    @PostMapping("/add")
    public ResponseEntity<?> addCarrier(@RequestBody CarrierRequest carrierRequest, HttpServletRequest request) {
        String token = extractToken(request);
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Access denied: Admins only.");
        }

        Carrier carrier = new Carrier();
        carrier.setCarrierName(carrierRequest.getCarrierName());
        carrier.setCarrierAddress(carrierRequest.getCarrierAddress());
        carrier.setPhone(carrierRequest.getPhone());
        carrier.setDiscountPercentageThirtyDaysAdvanceBooking(carrierRequest.getDiscountPercentageThirtyDaysAdvanceBooking());
        carrier.setDiscountPercentageSixtyDaysAdvanceBooking(carrierRequest.getDiscountPercentageSixtyDaysAdvanceBooking());
        carrier.setDiscountPercentageNinetyDaysAdvanceBooking(carrierRequest.getDiscountPercentageNinetyDaysAdvanceBooking());
        carrier.setSilverUserDiscount(carrierRequest.getSilverUserDiscount());
        carrier.setGoldUserDiscount(carrierRequest.getGoldUserDiscount());
        carrier.setPlatinumUserDiscount(carrierRequest.getPlatinumUserDiscount());
        carrier.setRefundPercentageWithin24Hrs(carrierRequest.getRefundPercentageWithin24Hrs());
        carrier.setRefundPercentage24To48Hrs(carrierRequest.getRefundPercentage24To48Hrs());
        carrier.setRefundPercentage48To72Hrs(carrierRequest.getRefundPercentage48To72Hrs());
        carrier.setRefundPercentageAbove72Hrs(carrierRequest.getRefundPercentageAbove72Hrs());

        Carrier savedCarrier = carrierRepository.save(carrier);
        return ResponseEntity.ok(savedCarrier);
    }

    // ✅ Delete Carrier (Admin only)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCarrier(@PathVariable Long id, HttpServletRequest request) {
        String token = extractToken(request);
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Access denied: Admins only.");
        }

        if (!carrierRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Carrier not found.");
        }

        carrierRepository.deleteById(id);
        return ResponseEntity.ok("Carrier deleted successfully.");
    }

    // ✅ View all carriers (User + Admin)
    @GetMapping("/view")
    public ResponseEntity<List<Carrier>> viewCarriers() {
        return ResponseEntity.ok(carrierRepository.findAll());
    }

    // ====================
    // 🔒 Utility methods
    // ====================
    private String extractToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }

    private boolean isAdmin(String token) {
        return token != null && jwtUtil.isTokenValid(token) && "Admin".equalsIgnoreCase(jwtUtil.extractRole(token));
    }
}
