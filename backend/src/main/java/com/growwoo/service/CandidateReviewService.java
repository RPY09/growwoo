package com.growwoo.service;

import com.growwoo.dto.CandidateReviewResponse;
import com.growwoo.dto.CandidateReviewResponse.*;

import com.growwoo.entity.*;
import com.growwoo.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class CandidateReviewService {

    private final UserRepository userRepository;
    private final CandidateProfileRepository profileRepository;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final ProjectRepository projectRepository;
    private final SkillRepository skillRepository;
    private final WorkAuthorizationRepository workAuthorizationRepository;
    private final JobPreferenceRepository jobPreferenceRepository;
    private final JobPreferenceService jobPreferenceService;
    private final CertificationRepository certificationRepository;
    private final CandidateResumeRepository resumeRepository;

    public CandidateReviewService(
            UserRepository userRepository,
            CandidateProfileRepository profileRepository,
            EducationRepository educationRepository,
            ExperienceRepository experienceRepository,
            ProjectRepository projectRepository,
            SkillRepository skillRepository,
            WorkAuthorizationRepository workAuthorizationRepository,
            JobPreferenceRepository jobPreferenceRepository,
            JobPreferenceService jobPreferenceService,
            CertificationRepository certificationRepository,
            CandidateResumeRepository resumeRepository) {

        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
        this.projectRepository = projectRepository;
        this.skillRepository = skillRepository;
        this.workAuthorizationRepository =
                workAuthorizationRepository;
        this.jobPreferenceRepository = jobPreferenceRepository;
        this.jobPreferenceService = jobPreferenceService;
        this.certificationRepository = certificationRepository;
        this.resumeRepository = resumeRepository;
    }

    // ==========================================
    // RETRIEVE COMPLETE CANDIDATE PROFILE
    // ==========================================

    @Transactional(readOnly = true)
    public CandidateReviewResponse getReview(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        CandidateProfile profile =
                profileRepository.findByUserId(user.getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Candidate profile not found"));

        Long profileId = profile.getId();

        boolean isUS = isUnitedStates(profile.getCountry());

        // 1. Basic Personal Information

        PersonalInformation personalInformation =
                mapPersonalInformation(user, profile);

        // 2. Current Address - US Only

        AddressInformation address = isUS
                ? mapAddress(profile)
                : null;

        // 3. Education

        List<EducationDetails> education =
                educationRepository
                        .findByCandidateProfileId(profileId)
                        .stream()
                        .map(this::mapEducation)
                        .toList();

        // 4. Experience

        List<ExperienceDetails> experiences =
                experienceRepository
                        .findByCandidateProfileId(profileId)
                        .stream()
                        .map(this::mapExperience)
                        .toList();

        // 5. Projects

        List<ProjectDetails> projects =
                projectRepository
                        .findByCandidateProfileId(profileId)
                        .stream()
                        .map(this::mapProject)
                        .toList();

        // 6. Categorized Skills

        List<SkillDetails> skills =
                skillRepository
                        .findByCandidateProfileId(profileId)
                        .stream()
                        .map(this::mapSkill)
                        .toList();

        // 7. Work Authorization - US Only

        WorkAuthorizationDetails workAuthorization = null;

        if (isUS) {

            workAuthorization =
                    workAuthorizationRepository
                            .findByCandidateProfileId(profileId)
                            .map(this::mapWorkAuthorization)
                            .orElse(null);
        }

        // 8. Work Preferences

        WorkPreferenceDetails workPreferences = null;

        if (jobPreferenceRepository
                .existsByCandidateProfileId(profileId)) {

            JobPreference preferences =
                    jobPreferenceService.getPreferences(email);

            workPreferences = mapWorkPreferences(preferences);
        }

        // 9. Certifications

        List<CertificationDetails> certifications =
                certificationRepository
                        .findByCandidateProfileId(profileId)
                        .stream()
                        .map(this::mapCertification)
                        .toList();

        // 10. Resume Metadata

        ResumeDetails resume =
                resumeRepository
                        .findByCandidateProfileId(profileId)
                        .map(this::mapResume)
                        .orElse(null);

        // Combine All Registration Sections

        return new CandidateReviewResponse(

                personalInformation,
                address,
                education,
                profile.getExperienceType(),
                experiences,
                profile.getHasProjects(),
                projects,
                skills,
                workAuthorization,
                workPreferences,
                certifications,
                resume
        );
    }

    // ==========================================
    // 1. MAP PERSONAL INFORMATION
    // ==========================================

    private PersonalInformation mapPersonalInformation(
            User user,
            CandidateProfile profile) {

        return new PersonalInformation(

                user.getId(),
                profile.getId(),
                user.getFullName(),
                profile.getFirstName(),
                profile.getLastName(),
                user.getEmail(),
                profile.getMobileNumber(),
                profile.getCountryCode(),
                profile.getCountry(),
                profile.getDateOfBirth(),
                profile.getGender(),
                profile.getLinkedinUrl(),
                profile.getGithubUrl(),
                profile.getPortfolioUrl()
        );
    }

    // ==========================================
    // 2. MAP CURRENT ADDRESS
    // ==========================================

    private AddressInformation mapAddress(
            CandidateProfile profile) {

        return new AddressInformation(

                profile.getStreetAddress(),
                profile.getCurrentCity(),
                profile.getCurrentState(),
                profile.getCountry(),
                profile.getPostalCode()
        );
    }

    // ==========================================
    // 3. MAP EDUCATION
    // ==========================================

    private EducationDetails mapEducation(
            Education education) {

        return new EducationDetails(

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
        );
    }

    // ==========================================
    // 4. MAP EXPERIENCE
    // ==========================================

    private ExperienceDetails mapExperience(
            Experience experience) {

        return new ExperienceDetails(

                experience.getId(),
                experience.getCompanyName(),
                experience.getJobTitle(),
                experience.getEmploymentType(),
                experience.getStartDate(),
                experience.getEndDate(),
                experience.getCurrentlyWorking(),
                experience.getRolePurpose(),
                copyList(experience.getTasks()),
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

    // ==========================================
    // 5. MAP PROJECT
    // ==========================================

    private ProjectDetails mapProject(Project project) {

        return new ProjectDetails(

                project.getId(),
                project.getProjectName(),
                project.getProjectType(),
                project.getProblemStatement(),
                project.getLanguagesUsed(),
                project.getFrameworksUsed(),
                project.getDatabaseUsed(),
                project.getToolsAndLibraries(),
                copyList(project.getProjectFeatures()),
                project.getContributions(),
                project.getIntegrations(),
                project.getGithubUrl(),
                project.getLiveUrl(),
                project.getDocumentationUrl(),
                project.getDescription(),
                project.getTechnologiesUsed(),
                project.getFeatures()
        );
    }

    // ==========================================
    // 6. MAP SKILL
    // ==========================================

    private SkillDetails mapSkill(Skill skill) {

        return new SkillDetails(

                skill.getId(),
                skill.getSkillName(),
                skill.getCategory(),
                skill.getProficiency(),
                skill.getWhereUsed(),
                skill.getRecency(),
                skill.getSupportingProjectOrExperience()
        );
    }

    // ==========================================
    // 7. MAP WORK AUTHORIZATION
    // ==========================================

    private WorkAuthorizationDetails mapWorkAuthorization(
            WorkAuthorization authorization) {

        return new WorkAuthorizationDetails(

                authorization.getId(),
                authorization.getVisaStatus(),
                authorization.getWorkAuthorized(),
                authorization.getVisaExpiryDate()
        );
    }

    // ==========================================
    // 8. MAP WORK PREFERENCES
    // ==========================================

    private WorkPreferenceDetails mapWorkPreferences(
            JobPreference preferences) {

        return new WorkPreferenceDetails(

                preferences.getPreferredJobRoles(),
                copyList(preferences.getLocations()),
                copyList(preferences.getWorkModes()),
                copyList(preferences.getEmploymentTypes()),
                preferences.getSalaryExpectations(),
                preferences.getAvailability(),
                preferences.getAvailableStartDate()
        );
    }

    // ==========================================
    // 9. MAP CERTIFICATION
    // ==========================================

    private CertificationDetails mapCertification(
            Certification certification) {

        return new CertificationDetails(

                certification.getId(),
                certification.getCertificationName(),
                certification.getIssuingOrganisation(),
                certification.getIssueDate(),
                certification.getCredentialUrl()
        );
    }

    // ==========================================
    // 10. MAP RESUME METADATA
    // ==========================================

    private ResumeDetails mapResume(
            CandidateResume resume) {

        return new ResumeDetails(

                resume.getId(),
                resume.getOriginalFileName(),
                resume.getContentType(),
                resume.getFileSize(),
                resume.getUploadedAt()
        );
    }

    // ==========================================
    // CHECK COUNTRY
    // ==========================================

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

    // ==========================================
    // SAFELY COPY COLLECTIONS
    // ==========================================

    private List<String> copyList(List<String> values) {

        if (values == null) {
            return List.of();
        }

        return new java.util.ArrayList<>(values);
    }
}