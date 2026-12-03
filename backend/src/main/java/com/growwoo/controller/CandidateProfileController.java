
package com.growwoo.controller;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.service.CandidateProfileService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class CandidateProfileController {

    private final CandidateProfileService profileService;

    public CandidateProfileController(
            CandidateProfileService profileService) {
        this.profileService = profileService;
    }

    @PutMapping("/profile")
    public ResponseEntity<Map<String, String>> saveProfile(
            @RequestBody CandidateProfile profileData,
            Authentication authentication) {

        String email = authentication.getName();

        CandidateProfile savedProfile =
                profileService.saveProfile(email, profileData);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Candidate profile saved successfully",
                        "profileId", savedProfile.getId().toString()
                )
        );
    }
}
