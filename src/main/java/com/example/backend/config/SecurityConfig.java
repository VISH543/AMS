package com.example.backend.config;

import com.example.backend.security.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .headers(headers -> headers.frameOptions().sameOrigin())
            .authorizeHttpRequests(auth -> auth

                // ✅ Public endpoints
                .requestMatchers(
                    "/api/auth/signup",
                    "/api/auth/login",
                    "/api/flights/view",
                    "/api/carriers/view",
                    "/api/schedule/view",
                    "/api/users/view/**",
                    "/h2-console/**"
                ).permitAll()

                // 🔒 Admin-only endpoints
                .requestMatchers(
                    "/api/carriers/add",
                    "/api/carriers/delete/**",
                    "/api/flights/add",
                    "/api/flights/delete/**",
                    "/api/schedule/add",
                    "/api/users/delete/**",
                    "/api/users/view-all"
                ).hasAuthority("Admin")

                // 🔒 User-only or Admin + User
                .requestMatchers(
                    "/api/bookings/add",
                    "/api/bookings/view",
                    "/api/bookings/cancel/**"
                ).hasAnyAuthority("User", "Admin")

                // 🔐 All other authenticated routes
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
