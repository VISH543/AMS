package com.example.backend.controller;

import com.example.backend.dto.UserLoginRequest;
import com.example.backend.dto.UserSignupRequest;
import com.example.backend.model.User;
import com.example.backend.repository.UserRepository;
import com.example.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Helper to generate unique username from email
    private String generateUniqueUsername(String base) {
        String timestamp = DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
        return base.toLowerCase().replaceAll("\\s+", "") + "_" + timestamp;
    }

    // ✅ Signup - username generated from email
    @PostMapping("/signup")
    public ResponseEntity<Map<String, Object>> signup(@RequestBody UserSignupRequest request) {
        Map<String, Object> response = new HashMap<>();

        if (userRepository.findByEmailId(request.emailId).isPresent()) {
            response.put("success", false);
            response.put("message", "Email already registered.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        String generatedUsername = generateUniqueUsername(request.emailId.split("@")[0]);

        User user = new User();
        user.setUserName(generatedUsername);
        user.setPassword(passwordEncoder.encode(request.password));
        user.setRole(request.role);
        user.setCustomerCategory(request.customerCategory);
        user.setPhone(request.phone);
        user.setEmailId(request.emailId);
        user.setAddress1(request.address1);
        user.setAddress2(request.address2);
        user.setCity(request.city);
        user.setState(request.state);
        user.setCountry(request.country);
        user.setZipCode(request.zipCode);
        user.setDob(request.dob);

        userRepository.save(user);

        response.put("success", true);
        response.put("message", "User registered successfully");
        Map<String, Object> data = new HashMap<>();
        data.put("generatedUserName", generatedUsername);
        response.put("data", data);

        return ResponseEntity.ok(response);
    }

    // ✅ Login - with generated username and password
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody UserLoginRequest request) {
        Map<String, Object> response = new HashMap<>();

        Optional<User> userOpt = userRepository.findByUserName(request.userName);

        if (userOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "Invalid username or password.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        User user = userOpt.get();
        if (!passwordEncoder.matches(request.password, user.getPassword())) {
            response.put("success", false);
            response.put("message", "Invalid username or password.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        String token = jwtUtil.generateToken(user.getUserName(), user.getRole());

        response.put("success", true);
        response.put("message", "Login successful");
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("role", user.getRole());
        data.put("userId", user.getUserId());
        data.put("userName", user.getUserName());
        response.put("data", data);

        return ResponseEntity.ok(response);
    }
}
