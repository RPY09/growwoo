package com.growwoo.service;

import com.growwoo.dto.CandidateReviewResponse;
import com.growwoo.dto.CandidateReviewResponse.*;
import com.growwoo.dto.RegistrationStatusResponse;
import com.growwoo.dto.RegistrationStatusResponse.SectionStatus;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class RegistrationStatusService {

    private final UserRepository userRepository;
    private final CandidateProfileRepository profileRepository;
    private final CandidateReviewService reviewService;

    public RegistrationStatusService(
            UserRepository userRepository,
            CandidateProfileRepository profileRepository,
            CandidateReviewService reviewService) {

        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.reviewService = reviewService;
    }

    // ==========================================
    // CALCULATE REGISTRATION STATUS
    // ==========================================

    @Transactional(readOnly = true)
    public RegistrationStatusResponse getRegistrationStatus(
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        CandidateProfile profile =
                profileRepository.findByUserId(user.getId())
                        .orElse(null);

        CandidateReviewResponse review = profile == null
                ? null
                : reviewService.getReview(email);

        String country = profile == null
                ? null
                : profile.getCountry();

        boolean isUS = isUnitedStates(country);

        List<SectionStatus> sections = new ArrayList<>();

        sections.add(checkPersonalInformation(
                review == null
                        ? null
                        : review.personalInformation()));

        sections.add(checkAddress(
                review == null ? null : review.address(),
                isUS));

        sections.add(checkEducation(
                review == null ? List.of() : review.education()));

        sections.add(checkExperience(
                review == null ? null : review.experienceType(),
                review == null ? List.of() : review.experiences()));

        sections.add(checkProjects(
                review == null ? null : review.hasProjects(),
                review == null ? List.of() : review.projects()));

        sections.add(checkSkills(
                review == null ? List.of() : review.skills()));

        sections.add(checkWorkAuthorization(
                review == null ? null : review.workAuthorization(),
                isUS));

        sections.add(checkWorkPreferences(
                review == null ? null : review.workPreferences()));

        sections.add(checkCertifications(
                review == null ? List.of() : review.certifications()));

        sections.add(checkResume(
                review == null ? null : review.resume()));

        int totalRequiredSections = (int) sections.stream()
                .filter(SectionStatus::applicable)
                .filter(SectionStatus::required)
                .count();

        int completedRequiredSections = (int) sections.stream()
                .filter(SectionStatus::applicable)
                .filter(SectionStatus::required)
                .filter(SectionStatus::completed)
                .count();

        int completionPercentage =
                totalRequiredSections == 0
                        ? 0
                        : (int) Math.round(
                                completedRequiredSections
                                        * 100.0
                                        / totalRequiredSections);

        boolean profileComplete =
                totalRequiredSections > 0
                        && completedRequiredSections
                        == totalRequiredSections;

        List<String> completedSections = sections.stream()
                .filter(SectionStatus::applicable)
                .filter(SectionStatus::completed)
                .map(SectionStatus::sectionKey)
                .toList();

        List<String> pendingSections = sections.stream()
                .filter(SectionStatus::applicable)
                .filter(SectionStatus::required)
                .filter(section -> !section.completed())
                .map(SectionStatus::sectionKey)
                .toList();

        return new RegistrationStatusResponse(

                country,
                totalRequiredSections,
                completedRequiredSections,
                completionPercentage,
                profileComplete,
                profile != null
                        && Boolean.TRUE.equals(
                                profile.getRegistrationCompleted()),
                profile == null
                        ? null
                        : profile.getRegistrationCompletedAt(),
                completedSections,
                pendingSections,
                sections
        );
    }

    // ==========================================
    // 1. PERSONAL INFORMATION
    // ==========================================

    private SectionStatus checkPersonalInformation(
            PersonalInformation personal) {

        List<String> missing = new ArrayList<>();

        requireText(missing, "fullName",
                personal == null ? null : personal.fullName());

        requireText(missing, "firstName",
                personal == null ? null : personal.firstName());

        requireText(missing, "lastName",
                personal == null ? null : personal.lastName());

        requireText(missing, "email",
                personal == null ? null : personal.email());

        requireText(missing, "mobileNumber",
                personal == null ? null : personal.mobileNumber());

        requireText(missing, "countryCode",
                personal == null ? null : personal.countryCode());

        String country = personal == null
                ? null
                : personal.country();

        if (!isIndia(country) && !isUnitedStates(country)) {
            missing.add("country");
        }

        if (personal == null
                || personal.dateOfBirth() == null
                || !personal.dateOfBirth()
                        .isBefore(LocalDate.now())) {

            missing.add("dateOfBirth");
        }

        requireText(missing, "gender",
                personal == null ? null : personal.gender());

        requireText(missing, "linkedinUrl",
                personal == null ? null : personal.linkedinUrl());

        return createSection(
                "PERSONAL_INFORMATION",
                "Basic Personal Information",
                true,
                true,
                missing);
    }

    // ==========================================
    // 2. ADDRESS - US ONLY
    // ==========================================

    private SectionStatus checkAddress(
            AddressInformation address,
            boolean isUS) {

        List<String> missing = new ArrayList<>();

        if (isUS) {

            requireText(missing, "streetAddress",
                    address == null ? null : address.streetAddress());

            requireText(missing, "city",
                    address == null ? null : address.city());

            requireText(missing, "state",
                    address == null ? null : address.state());

            requireText(missing, "postalCode",
                    address == null ? null : address.postalCode());
        }

        return createSection(
                "ADDRESS",
                "Current Address",
                isUS,
                isUS,
                missing);
    }

    // ==========================================
    // 3. EDUCATION
    // ==========================================

    private SectionStatus checkEducation(
            List<EducationDetails> education) {

        List<String> missing = new ArrayList<>();

        if (education == null || education.isEmpty()) {

            missing.add("education");

        } else {

            for (int i = 0; i < education.size(); i++) {

                EducationDetails item = education.get(i);

                String prefix = "education[" + i + "].";

                requireText(missing,
                        prefix + "degree", item.degree());

                requireText(missing,
                        prefix + "specialization",
                        item.specialization());

                requireText(missing,
                        prefix + "institution",
                        item.institution());

                requireText(missing,
                        prefix + "university",
                        item.university());

                requireText(missing,
                        prefix + "currentStatus",
                        item.currentStatus());

                requireText(missing,
                        prefix + "institutionAddress",
                        item.institutionAddress());

                if (item.startDate() == null
                        || item.startDate().isAfter(LocalDate.now())) {

                    missing.add(prefix + "startDate");
                }

                if (item.startDate() != null
                        && item.completionDate() != null
                        && item.completionDate()
                                .isBefore(item.startDate())) {

                    missing.add(prefix + "completionDate");
                }

                if (hasText(item.grade())
                        && !hasText(item.gradeType())) {

                    missing.add(prefix + "gradeType");
                }
            }
        }

        return createSection(
                "EDUCATION",
                "Education Details",
                true,
                true,
                missing);
    }

    // ==========================================
    // 4. EXPERIENCE
    // ==========================================

    private SectionStatus checkExperience(
            String experienceType,
            List<ExperienceDetails> experiences) {

        List<String> missing = new ArrayList<>();

        List<ExperienceDetails> records =
                experiences == null
                        ? List.of()
                        : experiences;

        if (!hasText(experienceType)) {

            missing.add("experienceType");

        } else if ("NONE".equals(experienceType)) {

            if (!records.isEmpty()) {
                missing.add("experienceSelectionConflict");
            }

        } else if (List.of(
                "FULL_TIME",
                "INTERNSHIP",
                "BOTH").contains(experienceType)) {

            if (records.isEmpty()) {
                missing.add("experiences");
            }

            boolean hasFullTime = false;
            boolean hasInternship = false;

            for (int i = 0; i < records.size(); i++) {

                ExperienceDetails item = records.get(i);

                String prefix = "experiences[" + i + "].";

                if ("FULL_TIME".equals(item.employmentType())) {
                    hasFullTime = true;
                }

                if ("INTERNSHIP".equals(item.employmentType())) {
                    hasInternship = true;
                }

                if (!"FULL_TIME".equals(item.employmentType())
                        && !"INTERNSHIP".equals(item.employmentType())) {

                    missing.add(prefix + "employmentType");

                } else if (!"BOTH".equals(experienceType)
                        && !experienceType.equals(item.employmentType())) {

                    missing.add(prefix + "employmentType");
                }

                requireText(missing,
                        prefix + "companyName",
                        item.companyName());

                requireText(missing,
                        prefix + "jobTitle",
                        item.jobTitle());

                requireText(missing,
                        prefix + "rolePurpose",
                        item.rolePurpose());

                requireText(missing,
                        prefix + "technologiesUsed",
                        item.technologiesUsed());

                requireText(missing,
                        prefix + "implementationApproach",
                        item.implementationApproach());

                requireText(missing,
                        prefix + "individualContribution",
                        item.individualContribution());

                requireText(missing,
                        prefix + "workResult",
                        item.workResult());

                if (!validTextList(item.tasks())) {
                    missing.add(prefix + "tasks");
                }

                if (item.startDate() == null
                        || item.startDate().isAfter(LocalDate.now())) {

                    missing.add(prefix + "startDate");
                }

                if (!Boolean.TRUE.equals(item.currentlyWorking())) {

                    if (item.endDate() == null
                            || item.endDate().isAfter(LocalDate.now())
                            || (item.startDate() != null
                            && item.endDate()
                                    .isBefore(item.startDate()))) {

                        missing.add(prefix + "endDate");
                    }
                }
            }

            if ("FULL_TIME".equals(experienceType)
                    || "BOTH".equals(experienceType)) {

                if (!hasFullTime) {
                    missing.add("fullTimeExperience");
                }
            }

            if ("INTERNSHIP".equals(experienceType)
                    || "BOTH".equals(experienceType)) {

                if (!hasInternship) {
                    missing.add("internshipExperience");
                }
            }

        } else {

            missing.add("experienceType");
        }

        return createSection(
                "EXPERIENCE",
                "Work and Internship Experience",
                true,
                true,
                missing);
    }

    // ==========================================
    // 5. PROJECTS
    // ==========================================

    private SectionStatus checkProjects(
            Boolean hasProjects,
            List<ProjectDetails> projects) {

        List<String> missing = new ArrayList<>();

        List<ProjectDetails> records =
                projects == null ? List.of() : projects;

        if (hasProjects == null) {

            missing.add("hasProjects");

        } else if (!hasProjects) {

            if (!records.isEmpty()) {
                missing.add("projectSelectionConflict");
            }

        } else {

            if (records.isEmpty()) {
                missing.add("projects");
            }

            for (int i = 0; i < records.size(); i++) {

                ProjectDetails item = records.get(i);

                String prefix = "projects[" + i + "].";

                requireText(missing,
                        prefix + "projectName",
                        item.projectName());

                requireText(missing,
                        prefix + "projectType",
                        item.projectType());

                requireText(missing,
                        prefix + "problemStatement",
                        item.problemStatement());

                requireText(missing,
                        prefix + "contributions",
                        item.contributions());

                requireText(missing,
                        prefix + "integrations",
                        item.integrations());

                if (!validTextList(item.projectFeatures())) {
                    missing.add(prefix + "projectFeatures");
                }

                if (!hasText(item.languagesUsed())
                        && !hasText(item.frameworksUsed())
                        && !hasText(item.databaseUsed())
                        && !hasText(item.toolsAndLibraries())) {

                    missing.add(prefix + "technologies");
                }

                if (!hasText(item.githubUrl())
                        && !hasText(item.liveUrl())
                        && !hasText(item.documentationUrl())) {

                    missing.add(prefix + "projectLinks");
                }
            }
        }

        return createSection(
                "PROJECTS",
                "Projects",
                true,
                true,
                missing);
    }

    // ==========================================
    // 6. SKILLS
    // ==========================================

    private SectionStatus checkSkills(
            List<SkillDetails> skills) {

        List<String> missing = new ArrayList<>();

        if (skills == null || skills.isEmpty()) {

            missing.add("skills");

        } else {

            for (int i = 0; i < skills.size(); i++) {

                SkillDetails item = skills.get(i);

                String prefix = "skills[" + i + "].";

                requireText(missing,
                        prefix + "skillName",
                        item.skillName());

                requireText(missing,
                        prefix + "category",
                        item.category());

                requireText(missing,
                        prefix + "proficiency",
                        item.proficiency());

                requireText(missing,
                        prefix + "whereUsed",
                        item.whereUsed());

                requireText(missing,
                        prefix + "recency",
                        item.recency());
            }
        }

        return createSection(
                "SKILLS",
                "Categorized Skills",
                true,
                true,
                missing);
    }

    // ==========================================
    // 7. WORK AUTHORIZATION - US ONLY
    // ==========================================

    private SectionStatus checkWorkAuthorization(
            WorkAuthorizationDetails authorization,
            boolean isUS) {

        List<String> missing = new ArrayList<>();

        if (isUS) {

            requireText(missing, "visaStatus",
                    authorization == null
                            ? null
                            : authorization.visaStatus());

            if (authorization == null
                    || authorization.workAuthorized() == null) {

                missing.add("workAuthorized");
            }
        }

        return createSection(
                "WORK_AUTHORIZATION",
                "Work Authorization",
                isUS,
                isUS,
                missing);
    }

    // ==========================================
    // 8. WORK PREFERENCES
    // ==========================================

    private SectionStatus checkWorkPreferences(
            WorkPreferenceDetails preferences) {

        List<String> missing = new ArrayList<>();

        requireText(missing, "preferredJobRoles",
                preferences == null
                        ? null
                        : preferences.preferredJobRoles());

        if (preferences != null
                && "Select a date".equalsIgnoreCase(
                        preferences.availability())
                && preferences.availableStartDate() == null) {

            missing.add("availableStartDate");
        }

        return createSection(
                "WORK_PREFERENCES",
                "Work Preferences",
                true,
                true,
                missing);
    }

    // ==========================================
    // 9. CERTIFICATIONS - OPTIONAL
    // ==========================================

    private SectionStatus checkCertifications(
            List<CertificationDetails> certifications) {

        boolean hasCertifications =
                certifications != null
                        && !certifications.isEmpty();

        return new SectionStatus(
                "CERTIFICATIONS",
                "Certifications",
                false,
                true,
                hasCertifications,
                List.of());
    }

    // ==========================================
    // 10. RESUME - MANDATORY
    // ==========================================

    private SectionStatus checkResume(
            ResumeDetails resume) {

        List<String> missing = new ArrayList<>();

        if (resume == null
                || resume.id() == null
                || !hasText(resume.originalFileName())
                || resume.fileSize() == null
                || resume.fileSize() <= 0) {

            missing.add("resume");
        }

        return createSection(
                "RESUME",
                "Resume Upload",
                true,
                true,
                missing);
    }

    // ==========================================
    // CREATE SECTION STATUS
    // ==========================================

    private SectionStatus createSection(
            String sectionKey,
            String sectionName,
            boolean required,
            boolean applicable,
            List<String> missingFields) {

        return new SectionStatus(
                sectionKey,
                sectionName,
                required,
                applicable,
                applicable && missingFields.isEmpty(),
                List.copyOf(missingFields));
    }

    // ==========================================
    // HELPER METHODS
    // ==========================================

    private boolean hasText(String value) {

        return value != null && !value.isBlank();
    }

    private void requireText(
            List<String> missing,
            String fieldName,
            String value) {

        if (!hasText(value)) {
            missing.add(fieldName);
        }
    }

    private boolean validTextList(List<String> values) {

        return values != null
                && !values.isEmpty()
                && values.stream().allMatch(this::hasText);
    }

    private boolean isIndia(String country) {

        if (country == null) {
            return false;
        }

        String value = country.trim();

        return value.equalsIgnoreCase("India")
                || value.equalsIgnoreCase("IN");
    }

    private boolean isUnitedStates(String country) {

        if (country == null) {
            return false;
        }

        String value = country.trim();

        return value.equalsIgnoreCase("United States")
                || value.equalsIgnoreCase("United States of America")
                || value.equalsIgnoreCase("USA")
                || value.equalsIgnoreCase("US");
    }
}