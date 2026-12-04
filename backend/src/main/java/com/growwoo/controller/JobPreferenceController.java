package com.growwoo.controller;

import com.growwoo.entity.JobPreference;
import com.growwoo.service.JobPreferenceService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class JobPreferenceController {

    private final JobPreferenceService preferenceService;

    public JobPreferenceController(
            JobPreferenceService preferenceService) {

        this.preferenceService = preferenceService;
    }

    // ==========================================
    // REQUEST DTO
    // ==========================================

    public record JobPreferenceRequest(

            @NotBlank(message = "Target job roles are required")
            String preferredJobRoles,

            List<@NotBlank @Size(max = 255) String> locations,

            List<@NotBlank @Size(max = 255) String> workModes,

            List<@NotBlank @Size(max = 255) String> employmentTypes,

            String salaryExpectations,

            @Size(max = 255)
            String availability,

            LocalDate availableStartDate

    ) {}

    // ==========================================
    // RESPONSE DTO
    // ==========================================

    public record JobPreferenceResponse(

            String preferredJobRoles,
            List<String> locations,
            List<String> workModes,
            List<String> employmentTypes,
            String salaryExpectations,
            String availability,
            LocalDate availableStartDate

    ) {}

    // ==========================================
    // SAVE OR UPDATE JOB PREFERENCES
    // ==========================================

    @PutMapping("/preferences")
    public ResponseEntity<Map<String, Object>> savePreferences(

            @Valid @RequestBody JobPreferenceRequest request,

            Authentication authentication) {

        JobPreference preference = new JobPreference();

        preference.setPreferredJobRoles(
                request.preferredJobRoles());

        preference.setLocations(
                request.locations());

        preference.setWorkModes(
                request.workModes());

        preference.setEmploymentTypes(
                request.employmentTypes());

        preference.setSalaryExpectations(
                request.salaryExpectations());

        preference.setAvailability(
                request.availability());

        preference.setAvailableStartDate(
                request.availableStartDate());

        JobPreference savedPreference =
                preferenceService.savePreferences(
                        authentication.getName(),
                        preference
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Job preferences saved successfully",

                        "preferenceId",
                        savedPreference.getId().toString()
                )
        );
    }

    // ==========================================
    // RETRIEVE JOB PREFERENCES
    // ==========================================

    @GetMapping("/preferences")
    public ResponseEntity<JobPreferenceResponse>
    getPreferences(Authentication authentication) {

        JobPreference preference =
                preferenceService.getPreferences(
                        authentication.getName()
                );

        return ResponseEntity.ok(
                toResponse(preference));
    }

    // ==========================================
    // CONVERT ENTITY TO RESPONSE DTO
    // ==========================================

    private JobPreferenceResponse toResponse(
            JobPreference preference) {

        return new JobPreferenceResponse(

                preference.getPreferredJobRoles(),

                List.copyOf(preference.getLocations()),

                List.copyOf(preference.getWorkModes()),

                List.copyOf(preference.getEmploymentTypes()),

                preference.getSalaryExpectations(),

                preference.getAvailability(),

                preference.getAvailableStartDate()

        );
    }
}