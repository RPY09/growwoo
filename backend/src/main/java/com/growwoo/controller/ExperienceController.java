
package com.growwoo.controller;

import com.growwoo.entity.Experience;
import com.growwoo.service.ExperienceService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class ExperienceController {

    private final ExperienceService experienceService;

    public ExperienceController(ExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    public record ExperienceRequest(
            String companyName,
            String jobTitle,
            String domain,
            String duration,
            String responsibilities,
            String technologiesUsed,
            String achievements
    ) {}

    @PostMapping("/experience")
    public ResponseEntity<Map<String, String>> saveExperience(
            @RequestBody ExperienceRequest request,
            Authentication authentication) {

        Experience experience = new Experience();

        experience.setCompanyName(request.companyName());
        experience.setJobTitle(request.jobTitle());
        experience.setDomain(request.domain());
        experience.setDuration(request.duration());
        experience.setResponsibilities(request.responsibilities());
        experience.setTechnologiesUsed(request.technologiesUsed());
        experience.setAchievements(request.achievements());

        Experience savedExperience = experienceService.saveExperience(
                authentication.getName(),
                experience
        );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Experience saved successfully",
                        "experienceId", savedExperience.getId().toString()
                )
        );
    }
}
