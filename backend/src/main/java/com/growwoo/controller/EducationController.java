
package com.growwoo.controller;

import com.growwoo.entity.Education;
import com.growwoo.service.EducationService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class EducationController {

    private final EducationService educationService;

    public EducationController(EducationService educationService) {
        this.educationService = educationService;
    }

    public record EducationRequest(
            String degree,
            String specialization,
            String institution,
            Integer graduationYear,
            String grade,
            String gradeType,
            String additionalAcademicHistory
    ) {}

    @PostMapping("/education")
    public ResponseEntity<Map<String, String>> saveEducation(
            @RequestBody EducationRequest request,
            Authentication authentication) {

        Education education = new Education();

        education.setDegree(request.degree());
        education.setSpecialization(request.specialization());
        education.setInstitution(request.institution());
        education.setGraduationYear(request.graduationYear());
        education.setGrade(request.grade());
        education.setGradeType(request.gradeType());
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
}
