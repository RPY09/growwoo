package com.growwoo.controller;

import com.growwoo.service.SpecialistPreferenceService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidate/specialist-preference")
public class SpecialistPreferenceController {

    private final SpecialistPreferenceService specialistPreferenceService;

    public SpecialistPreferenceController(
            SpecialistPreferenceService specialistPreferenceService) {

        this.specialistPreferenceService =
                specialistPreferenceService;
    }

    // Save or update specialist preference

    @PutMapping
    public ResponseEntity<SpecialistPreferenceResponse> savePreference(
            Authentication authentication,
            @Valid @RequestBody SpecialistPreferenceRequest request) {

        Boolean preference =
                specialistPreferenceService.savePreference(
                        authentication.getName(),
                        request.specialistRequested());

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(new SpecialistPreferenceResponse(preference));
    }

    // Retrieve specialist preference

    @GetMapping
    public ResponseEntity<SpecialistPreferenceResponse> getPreference(
            Authentication authentication) {

        Boolean preference =
                specialistPreferenceService.getPreference(
                        authentication.getName());

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(new SpecialistPreferenceResponse(preference));
    }

    // Request DTO

    public record SpecialistPreferenceRequest(

            @NotNull(message = "Specialist preference is required")
            Boolean specialistRequested

    ) {}

    // Response DTO

    public record SpecialistPreferenceResponse(

            Boolean specialistRequested

    ) {}
}