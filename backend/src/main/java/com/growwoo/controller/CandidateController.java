package com.growwoo.controller;

import com.growwoo.dto.CandidateProfileRequest;
import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.User;
import com.growwoo.repository.UserRepository;
import com.growwoo.service.CandidateProfileService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class CandidateController {

    private final UserRepository userRepository;
    private final CandidateProfileService profileService;

    public CandidateController(
            UserRepository userRepository,
            CandidateProfileService profileService) {

        this.userRepository = userRepository;
        this.profileService = profileService;
    }

    // Save or update candidate profile
    @PutMapping("/profile")
    public ResponseEntity<Map<String, String>> saveProfile(
            @RequestBody CandidateProfileRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        CandidateProfile savedProfile =
                profileService.saveProfile(email, request);

        return ResponseEntity.ok(Map.of(
                "message", "Candidate profile saved successfully",
                "profileId", savedProfile.getId().toString()
        ));
    }

    // Retrieve candidate profile
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(
            Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileService.getProfile(email);

        Map<String, Object> response = new LinkedHashMap<>();

        // User Account Information
        response.put("id", user.getId());
        response.put("profileId", profile.getId());
        response.put("fullName", user.getFullName());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());

        // Basic Personal Information
        response.put("firstName", profile.getFirstName());
        response.put("lastName", profile.getLastName());
        response.put("mobileNumber", profile.getMobileNumber());
        response.put("countryCode", profile.getCountryCode());
        response.put("country", profile.getCountry());
        response.put("dateOfBirth", profile.getDateOfBirth());
        response.put("gender", profile.getGender());

        // Address Details
        response.put("streetAddress", profile.getStreetAddress());
        response.put("currentCity", profile.getCurrentCity());
        response.put("currentState", profile.getCurrentState());
        response.put("postalCode", profile.getPostalCode());

        // Professional Links
        response.put("linkedinUrl", profile.getLinkedinUrl());
        response.put("githubUrl", profile.getGithubUrl());
        response.put("portfolioUrl", profile.getPortfolioUrl());

        return ResponseEntity.ok(response);
    }
}