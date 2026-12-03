
package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Experience;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.ExperienceRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExperienceService {

    private final ExperienceRepository experienceRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ExperienceService(
            ExperienceRepository experienceRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.experienceRepository = experienceRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Experience saveExperience(
            String email,
            Experience experienceData) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Candidate profile not found"));

        Experience experience = new Experience();

        experience.setCandidateProfile(profile);
        experience.setCompanyName(experienceData.getCompanyName());
        experience.setJobTitle(experienceData.getJobTitle());
        experience.setDomain(experienceData.getDomain());
        experience.setDuration(experienceData.getDuration());
        experience.setResponsibilities(
                experienceData.getResponsibilities());
        experience.setTechnologiesUsed(
                experienceData.getTechnologiesUsed());
        experience.setAchievements(
                experienceData.getAchievements());

        return experienceRepository.save(experience);
    }
}
