
package com.growwoo.controller;

import com.growwoo.entity.JobPreference;
import com.growwoo.service.JobPreferenceService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class JobPreferenceController {

    private final JobPreferenceService preferenceService;

    public JobPreferenceController(
            JobPreferenceService preferenceService) {
        this.preferenceService = preferenceService;
    }

    public record JobPreferenceRequest(
            String preferredJobRoles,
            String targetIndustries,
            String preferredLocations,
            String preferredWorkModes,
            String preferredEmploymentTypes
    ) {}

    @PutMapping("/preferences")
    public ResponseEntity<Map<String, String>> savePreferences(
            @RequestBody JobPreferenceRequest request,
            Authentication authentication) {

        JobPreference preference = new JobPreference();

        preference.setPreferredJobRoles(
                request.preferredJobRoles());

        preference.setTargetIndustries(
                request.targetIndustries());

        preference.setPreferredLocations(
                request.preferredLocations());

        preference.setPreferredWorkModes(
                request.preferredWorkModes());

        preference.setPreferredEmploymentTypes(
                request.preferredEmploymentTypes());

        JobPreference savedPreference =
                preferenceService.savePreferences(
                        authentication.getName(),
                        preference
                );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Job preferences saved successfully",
                        "preferenceId", savedPreference.getId().toString()
                )
        );
    }
}
