package com.growwoo.controller;

import com.growwoo.entity.Experience;
import com.growwoo.service.ExperienceService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class ExperienceController {

    private final ExperienceService experienceService;

    public ExperienceController(
            ExperienceService experienceService) {

        this.experienceService = experienceService;
    }

    // ==========================================
    // EXPERIENCE SELECTION DTOs
    // ==========================================

    public record ExperienceTypeRequest(

            @NotBlank(message = "Experience type is required")
            @Pattern(
                    regexp = "FULL_TIME|INTERNSHIP|BOTH|NONE",
                    message = "Invalid experience type"
            )
            String experienceType

    ) {}

    public record ExperienceTypeResponse(
            String experienceType
    ) {}

    // ==========================================
    // EXPERIENCE REQUEST DTO
    // ==========================================

    public record ExperienceRequest(

            @NotBlank(message = "Company name is required")
            String companyName,

            @NotBlank(message = "Job title is required")
            String jobTitle,

            @NotBlank(message = "Employment type is required")
            @Pattern(
                    regexp = "FULL_TIME|INTERNSHIP",
                    message = "Invalid employment type"
            )
            String employmentType,

            @NotNull(message = "Start date is required")
            @PastOrPresent(
                    message = "Start date cannot be in the future"
            )
            LocalDate startDate,

            LocalDate endDate,

            Boolean currentlyWorking,

            @NotBlank(message = "Role purpose is required")
            String rolePurpose,

            @NotEmpty(message = "At least one task is required")
            List<@NotBlank(message = "Task cannot be empty")
                    String> tasks,

            @NotBlank(message = "Technologies and tools are required")
            String technologiesUsed,

            @NotBlank(message = "Implementation approach is required")
            String implementationApproach,

            @NotBlank(message = "Individual contribution is required")
            String individualContribution,

            @NotBlank(message = "Work result is required")
            String workResult,

            // Existing Fields
            String location,
            String domain,
            String duration,
            String description,
            String responsibilities,
            String achievements

    ) {}

    // ==========================================
    // EXPERIENCE RESPONSE DTO
    // ==========================================

    public record ExperienceResponse(

            Long id,
            String companyName,
            String jobTitle,
            String employmentType,
            LocalDate startDate,
            LocalDate endDate,
            Boolean currentlyWorking,
            String rolePurpose,
            List<String> tasks,
            String technologiesUsed,
            String implementationApproach,
            String individualContribution,
            String workResult,
            String location,
            String domain,
            String duration,
            String description,
            String responsibilities,
            String achievements

    ) {}

    // ==========================================
    // 1. SAVE OVERALL EXPERIENCE SELECTION
    // ==========================================

    @PutMapping("/experience/type")
    public ResponseEntity<Map<String, String>> saveExperienceType(
            @Valid @RequestBody ExperienceTypeRequest request,
            Authentication authentication) {

        String experienceType =
                experienceService.saveExperienceType(
                        authentication.getName(),
                        request.experienceType()
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Experience type saved successfully",
                        "experienceType",
                        experienceType
                )
        );
    }

    // ==========================================
    // 2. GET OVERALL EXPERIENCE SELECTION
    // ==========================================

    @GetMapping("/experience/type")
    public ResponseEntity<ExperienceTypeResponse> getExperienceType(
            Authentication authentication) {

        String experienceType =
                experienceService.getExperienceType(
                        authentication.getName()
                );

        return ResponseEntity.ok(
                new ExperienceTypeResponse(experienceType)
        );
    }

    // ==========================================
    // 3. SAVE INDIVIDUAL EXPERIENCE RECORD
    // ==========================================

    @PostMapping("/experience")
    public ResponseEntity<Map<String, String>> saveExperience(
            @Valid @RequestBody ExperienceRequest request,
            Authentication authentication) {

        String validationError = validateExperience(request);

        if (validationError != null) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", validationError)
            );
        }

        Experience experience = mapToEntity(request);

        Experience savedExperience =
                experienceService.saveExperience(
                        authentication.getName(),
                        experience
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Experience saved successfully",
                        "experienceId",
                        savedExperience.getId().toString()
                )
        );
    }

    // ==========================================
    // 4. GET ALL EXPERIENCE RECORDS
    // ==========================================

    @GetMapping("/experience")
    public ResponseEntity<List<ExperienceResponse>> getExperience(
            Authentication authentication) {

        List<Experience> experiences =
                experienceService.getExperience(
                        authentication.getName()
                );

        List<ExperienceResponse> response = experiences
                .stream()
                .map(this::mapToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    // ==========================================
    // 5. UPDATE INDIVIDUAL EXPERIENCE RECORD
    // ==========================================

    @PutMapping("/experience/{experienceId}")
    public ResponseEntity<Map<String, String>> updateExperience(
            @PathVariable("experienceId") Long experienceId,
            @Valid @RequestBody ExperienceRequest request,
            Authentication authentication) {

        String validationError = validateExperience(request);

        if (validationError != null) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", validationError)
            );
        }

        Experience experience = mapToEntity(request);

        Experience updatedExperience =
                experienceService.updateExperience(
                        authentication.getName(),
                        experienceId,
                        experience
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Experience updated successfully",
                        "experienceId",
                        updatedExperience.getId().toString()
                )
        );
    }

    // ==========================================
    // 6. DELETE INDIVIDUAL EXPERIENCE RECORD
    // ==========================================

    @DeleteMapping("/experience/{experienceId}")
    public ResponseEntity<Map<String, String>> deleteExperience(
            @PathVariable("experienceId") Long experienceId,
            Authentication authentication) {

        experienceService.deleteExperience(
                authentication.getName(),
                experienceId
        );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Experience deleted successfully"
                )
        );
    }

    // ==========================================
    // 7. COMMON EXPERIENCE VALIDATION
    // ==========================================

    private String validateExperience(
            ExperienceRequest request) {

        boolean currentlyWorking =
                Boolean.TRUE.equals(request.currentlyWorking());

        // End date is required for completed experience
        if (!currentlyWorking && request.endDate() == null) {

            return "End date is required";
        }

        // Validate end date
        if (!currentlyWorking && request.endDate() != null) {

            if (request.endDate().isBefore(request.startDate())) {

                return "End date cannot be before start date";
            }

            if (request.endDate().isAfter(LocalDate.now())) {

                return "End date cannot be in the future";
            }
        }

        return null;
    }

    // ==========================================
    // 8. CONVERT REQUEST DTO TO ENTITY
    // ==========================================

    private Experience mapToEntity(
            ExperienceRequest request) {

        Experience experience = new Experience();

        boolean currentlyWorking =
                Boolean.TRUE.equals(request.currentlyWorking());

        // Basic Experience Details
        experience.setCompanyName(
                request.companyName());

        experience.setJobTitle(
                request.jobTitle());

        experience.setEmploymentType(
                request.employmentType());

        // Experience Duration
        experience.setStartDate(
                request.startDate());

        experience.setCurrentlyWorking(
                currentlyWorking);

        experience.setEndDate(
                currentlyWorking ? null : request.endDate());

        // Purpose of the Role
        experience.setRolePurpose(
                request.rolePurpose());

        // Multiple Tasks
        experience.setTasks(
                request.tasks());

        // Technologies and Tools
        experience.setTechnologiesUsed(
                request.technologiesUsed());

        // Implementation Approach
        experience.setImplementationApproach(
                request.implementationApproach());

        // Individual Contribution
        experience.setIndividualContribution(
                request.individualContribution());

        // Result of Work
        experience.setWorkResult(
                request.workResult());

        // Existing Fields - Retained for Compatibility
        experience.setLocation(
                request.location());

        experience.setDomain(
                request.domain());

        experience.setDuration(
                request.duration());

        experience.setDescription(
                request.description());

        experience.setResponsibilities(
                request.responsibilities());

        experience.setAchievements(
                request.achievements());

        return experience;
    }

    // ==========================================
    // 9. CONVERT ENTITY TO RESPONSE DTO
    // ==========================================

    private ExperienceResponse mapToResponse(
            Experience experience) {

        return new ExperienceResponse(

                experience.getId(),
                experience.getCompanyName(),
                experience.getJobTitle(),
                experience.getEmploymentType(),
                experience.getStartDate(),
                experience.getEndDate(),
                experience.getCurrentlyWorking(),
                experience.getRolePurpose(),
                List.copyOf(experience.getTasks()),
                experience.getTechnologiesUsed(),
                experience.getImplementationApproach(),
                experience.getIndividualContribution(),
                experience.getWorkResult(),
                experience.getLocation(),
                experience.getDomain(),
                experience.getDuration(),
                experience.getDescription(),
                experience.getResponsibilities(),
                experience.getAchievements()
        );
    }
}