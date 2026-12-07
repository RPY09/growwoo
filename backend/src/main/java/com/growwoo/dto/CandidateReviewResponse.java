package com.growwoo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record CandidateReviewResponse(

        PersonalInformation personalInformation,
        AddressInformation address,
        List<EducationDetails> education,
        String experienceType,
        List<ExperienceDetails> experiences,
        Boolean hasProjects,
        List<ProjectDetails> projects,
        List<SkillDetails> skills,
        WorkAuthorizationDetails workAuthorization,
        WorkPreferenceDetails workPreferences,
        List<CertificationDetails> certifications,
        ResumeDetails resume

) {

    // ==========================================
    // 1. BASIC PERSONAL INFORMATION
    // ==========================================

    public record PersonalInformation(

            Long userId,
            Long profileId,
            String fullName,
            String firstName,
            String lastName,
            String email,
            String mobileNumber,
            String countryCode,
            String country,
            LocalDate dateOfBirth,
            String gender,
            String linkedinUrl,
            String githubUrl,
            String portfolioUrl

    ) {}

    // ==========================================
    // 2. CURRENT ADDRESS (US ONLY)
    // ==========================================

    public record AddressInformation(

            String streetAddress,
            String city,
            String state,
            String country,
            String postalCode

    ) {}

    // ==========================================
    // 3. EDUCATION DETAILS
    // ==========================================

    public record EducationDetails(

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

    // ==========================================
    // 4. EXPERIENCE DETAILS
    // ==========================================

    public record ExperienceDetails(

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
    // 5. PROJECT DETAILS
    // ==========================================

    public record ProjectDetails(

            Long id,
            String projectName,
            String projectType,
            String problemStatement,
            String languagesUsed,
            String frameworksUsed,
            String databaseUsed,
            String toolsAndLibraries,
            List<String> projectFeatures,
            String contributions,
            String integrations,
            String githubUrl,
            String liveUrl,
            String documentationUrl,
            String description,
            String technologiesUsed,
            String features

    ) {}

    // ==========================================
    // 6. CATEGORIZED SKILLS
    // ==========================================

    public record SkillDetails(

            Long id,
            String skillName,
            String category,
            String proficiency,
            String whereUsed,
            String recency,
            String supportingProjectOrExperience

    ) {}

    // ==========================================
    // 7. WORK AUTHORIZATION (US ONLY)
    // ==========================================

    public record WorkAuthorizationDetails(

            Long id,
            String visaStatus,
            Boolean workAuthorized,
            LocalDate visaExpiryDate

    ) {}

    // ==========================================
    // 8. WORK PREFERENCES
    // ==========================================

    public record WorkPreferenceDetails(

            String preferredJobRoles,
            List<String> locations,
            List<String> workModes,
            List<String> employmentTypes,
            String salaryExpectations,
            String availability,
            LocalDate availableStartDate

    ) {}

    // ==========================================
    // 9. CERTIFICATION DETAILS
    // ==========================================

    public record CertificationDetails(

            Long id,
            String certificationName,
            String issuingOrganisation,
            LocalDate issueDate,
            String credentialUrl

    ) {}

    // ==========================================
    // 10. RESUME DETAILS
    // ==========================================

    public record ResumeDetails(

            Long id,
            String originalFileName,
            String contentType,
            Long fileSize,
            LocalDateTime uploadedAt

    ) {}
}