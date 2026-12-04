package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Experience;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.ExperienceRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Set;

@Service
public class ExperienceService {

    private final ExperienceRepository experienceRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    private static final Set<String> VALID_EXPERIENCE_TYPES =
            Set.of("FULL_TIME", "INTERNSHIP", "BOTH", "NONE");

    public ExperienceService(
            ExperienceRepository experienceRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.experienceRepository = experienceRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    // Save Overall Experience Selection
    @Transactional
    public String saveExperienceType(
            String email,
            String experienceType) {

        if (experienceType == null ||
                !VALID_EXPERIENCE_TYPES.contains(experienceType)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid experience type");
        }

        CandidateProfile profile = getCandidateProfile(email);

        List<Experience> existingExperiences =
                experienceRepository.findByCandidateProfileId(
                        profile.getId());

        // Prevent selection of NONE when records exist
        if ("NONE".equals(experienceType)
                && !existingExperiences.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Experience records already exist");
        }

        // Prevent incompatible experience selection
        for (Experience experience : existingExperiences) {

            String employmentType =
                    experience.getEmploymentType();

            if ("FULL_TIME".equals(experienceType)
                    && "INTERNSHIP".equals(employmentType)) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Internship records already exist");
            }

            if ("INTERNSHIP".equals(experienceType)
                    && "FULL_TIME".equals(employmentType)) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Full-time experience records already exist");
            }
        }

        profile.setExperienceType(experienceType);

        profileRepository.save(profile);

        return profile.getExperienceType();
    }

    // Retrieve Overall Experience Selection
    @Transactional(readOnly = true)
    public String getExperienceType(String email) {

        CandidateProfile profile = getCandidateProfile(email);

        return profile.getExperienceType();
    }

    // Save Individual Experience Record
    @Transactional
    public Experience saveExperience(
            String email,
            Experience experienceData) {

        CandidateProfile profile = getCandidateProfile(email);

        String experienceType = profile.getExperienceType();

        String employmentType =
                experienceData.getEmploymentType();

        // Validate individual employment type
        if (!"FULL_TIME".equals(employmentType)
                && !"INTERNSHIP".equals(employmentType)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid employment type");
        }

        // Ensure overall experience selection is completed
        if (experienceType == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Select your experience type first");
        }

        // Freshers cannot add experience records
        if ("NONE".equals(experienceType)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Candidate has selected no experience");
        }

        // Validate selection against individual record
        if (!"BOTH".equals(experienceType)
                && !experienceType.equals(employmentType)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Employment type does not match experience selection");
        }

        Experience experience = new Experience();

        experience.setCandidateProfile(profile);

        // Basic Experience Details
        experience.setCompanyName(
                experienceData.getCompanyName());

        experience.setJobTitle(
                experienceData.getJobTitle());

        experience.setEmploymentType(
                experienceData.getEmploymentType());

        experience.setStartDate(
                experienceData.getStartDate());

        experience.setCurrentlyWorking(
                Boolean.TRUE.equals(
                        experienceData.getCurrentlyWorking()));

        if (Boolean.TRUE.equals(
                experience.getCurrentlyWorking())) {

            experience.setEndDate(null);

        } else {

            experience.setEndDate(
                    experienceData.getEndDate());
        }

        // Detailed Experience Information
        experience.setRolePurpose(
                experienceData.getRolePurpose());

        experience.setTasks(
                experienceData.getTasks());

        experience.setTechnologiesUsed(
                experienceData.getTechnologiesUsed());

        experience.setImplementationApproach(
                experienceData.getImplementationApproach());

        experience.setIndividualContribution(
                experienceData.getIndividualContribution());

        experience.setWorkResult(
                experienceData.getWorkResult());

        // Existing Fields - Retained for Compatibility
        experience.setLocation(
                experienceData.getLocation());

        experience.setDomain(
                experienceData.getDomain());

        experience.setDuration(
                experienceData.getDuration());

        experience.setDescription(
                experienceData.getDescription());

        experience.setResponsibilities(
                experienceData.getResponsibilities());

        experience.setAchievements(
                experienceData.getAchievements());

        return experienceRepository.save(experience);
    }

    // Retrieve All Experience Records
    @Transactional(readOnly = true)
    public List<Experience> getExperience(String email) {

        CandidateProfile profile = getCandidateProfile(email);

        List<Experience> experiences =
                experienceRepository.findByCandidateProfileId(
                        profile.getId());

        // Initialize tasks before transaction closes
        for (Experience experience : experiences) {

            experience.getTasks().size();
        }

        return experiences;
    }

    // Retrieve Candidate Profile
    private CandidateProfile getCandidateProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        return profileRepository.findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Candidate profile not found"));
    }
}