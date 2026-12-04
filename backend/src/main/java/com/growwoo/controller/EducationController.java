package com.growwoo.controller;

import com.growwoo.entity.Education;
import com.growwoo.service.EducationService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class EducationController {

    private final EducationService educationService;

    public EducationController(
            EducationService educationService) {
        this.educationService = educationService;
    }

    // Request DTO with validation
    public record EducationRequest(

            @NotBlank(message = "Qualification is required")
            String degree,

            @NotBlank(message = "Specialization is required")
            String specialization,

            @NotBlank(message = "Institution is required")
            String institution,

            @NotBlank(message = "University or board is required")
            String university,

            @NotBlank(message = "Current status is required")
            String currentStatus,

            @NotNull(message = "Start date is required")
            @PastOrPresent(message = "Start date cannot be in the future")
            LocalDate startDate,

            LocalDate completionDate,

            String grade,

            String gradeType,

            @NotBlank(message = "Institution address is required")
            String institutionAddress,

            Integer graduationYear,

            String additionalAcademicHistory

    ) {}

    // Response DTO
    public record EducationResponse(
            Long id,
            String degree,
            String specialization,
            String institution,
            String university,
            String currentStatus,
            LocalDate startDate,
            LocalDate completionDate,
            String grade,
            String gradeType,
            String institutionAddress,
            Integer graduationYear,
            String additionalAcademicHistory
    ) {}

    // Save Education Details
    @PostMapping("/education")
    public ResponseEntity<Map<String, String>> saveEducation(
            @Valid @RequestBody EducationRequest request,
            Authentication authentication) {

        // Validate education dates
        if (request.completionDate() != null
                && request.completionDate()
                .isBefore(request.startDate())) {

            return ResponseEntity.badRequest().body(
                    Map.of("message",
                            "Completion date cannot be before start date")
            );
        }

        // Validate grade type
        if (request.grade() != null
                && !request.grade().isBlank()
                && (request.gradeType() == null
                || request.gradeType().isBlank())) {

            return ResponseEntity.badRequest().body(
                    Map.of("message",
                            "Grade type is required when grade is provided")
            );
        }

        Education education = new Education();

        education.setDegree(request.degree());
        education.setSpecialization(request.specialization());
        education.setInstitution(request.institution());
        education.setUniversity(request.university());
        education.setCurrentStatus(request.currentStatus());

        education.setStartDate(request.startDate());
        education.setCompletionDate(request.completionDate());

        education.setGrade(request.grade());
        education.setGradeType(request.gradeType());

        education.setInstitutionAddress(
                request.institutionAddress());

        education.setGraduationYear(
                request.graduationYear());

        education.setAdditionalAcademicHistory(
                request.additionalAcademicHistory());

        Education savedEducation = educationService.saveEducation(
                authentication.getName(),
                education
        );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Education saved successfully",
                        "educationId", savedEducation.getId().toString()
                )
        );
    }

    // Retrieve All Education Details
    @GetMapping("/education")
    public ResponseEntity<List<EducationResponse>> getEducation(
            Authentication authentication) {

        List<Education> educationList =
                educationService.getEducation(
                        authentication.getName());

        List<EducationResponse> response = educationList
                .stream()
                .map(education -> new EducationResponse(
                        education.getId(),
                        education.getDegree(),
                        education.getSpecialization(),
                        education.getInstitution(),
                        education.getUniversity(),
                        education.getCurrentStatus(),
                        education.getStartDate(),
                        education.getCompletionDate(),
                        education.getGrade(),
                        education.getGradeType(),
                        education.getInstitutionAddress(),
                        education.getGraduationYear(),
                        education.getAdditionalAcademicHistory()
                ))
                .toList();

        return ResponseEntity.ok(response);
    }
}