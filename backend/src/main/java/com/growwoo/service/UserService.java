
package com.growwoo.service;

import com.growwoo.dto.RegisterRequest;
import com.growwoo.dto.LoginRequest;
import com.growwoo.entity.User;
import com.growwoo.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection
    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ==========================
    // CANDIDATE REGISTRATION
    // ==========================

    public void registerUser(RegisterRequest request) {

        String email = request.getEmail().trim().toLowerCase();

        // Check if email is already registered
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "Email is already registered"
            );
        }

        // Create new user
        User user = new User();

        user.setFullName(request.getFullName().trim());
        user.setEmail(email);

        // Encrypt password using BCrypt
        user.setPassword(
            passwordEncoder.encode(request.getPassword())
        );

        // Set default role
        user.setRole("CANDIDATE");

        // Save user in PostgreSQL
        userRepository.save(user);
    }

    // ==========================
    // CANDIDATE LOGIN
    // ==========================

    public User loginUser(LoginRequest request) {

        String email = request.getEmail().trim().toLowerCase();

        // Find user by email
        User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Invalid email or password"
                )
            );

        // Verify password using BCrypt
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new IllegalArgumentException(
                "Invalid email or password"
            );
        }

        // Return authenticated user
        return user;
    }
}
