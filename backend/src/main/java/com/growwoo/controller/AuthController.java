
package com.growwoo.controller;

import com.growwoo.dto.RegisterRequest;
import com.growwoo.dto.LoginRequest;
import com.growwoo.entity.User;
import com.growwoo.service.UserService;
import com.growwoo.security.JwtService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    // Constructor Injection
    public AuthController(
            UserService userService,
            JwtService jwtService) {

        this.userService = userService;
        this.jwtService = jwtService;
    }

    // ==========================
    // CANDIDATE REGISTRATION
    // ==========================

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(
            @Valid @RequestBody RegisterRequest request) {

        try {
            userService.registerUser(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(Map.of(
                        "message", "Registration successful"
                    ));

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(Map.of(
                        "message", e.getMessage()
                    ));
        }
    }

    // ==========================
    // CANDIDATE LOGIN WITH JWT
    // ==========================

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest request) {

        try {

            // Verify email and password
            User user = userService.loginUser(request);

            // Generate JWT token
            String token = jwtService.generateToken(
                user.getEmail()
            );

            // Return token and user details
            return ResponseEntity.ok(
                Map.of(
                    "message", "Login successful",
                    "token", token,
                    "tokenType", "Bearer",
                    "id", user.getId(),
                    "fullName", user.getFullName(),
                    "email", user.getEmail(),
                    "role", user.getRole()
                )
            );

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "message", "Invalid email or password"
                    ));
        }
    }
}
