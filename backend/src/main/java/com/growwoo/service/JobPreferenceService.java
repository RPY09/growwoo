
package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.JobPreference;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.JobPreferenceRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class JobPreferenceService {

    private final JobPreferenceRepository preferenceRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public JobPreferenceService(
            JobPreferenceRepository preferenceRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.preferenceRepository = preferenceRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public JobPreference savePreferences(
            String email,
            JobPreference preferenceData) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Candidate profile not found"));

        JobPreference preference = preferenceRepository
                .findByCandidateProfileId(profile.getId())
                .orElseGet(JobPreference::new);

        preference.setCandidateProfile(profile);

        preference.setPreferredJobRoles(
                preferenceData.getPreferredJobRoles());

        preference.setTargetIndustries(
                preferenceData.getTargetIndustries());

        preference.setPreferredLocations(
                preferenceData.getPreferredLocations());

        preference.setPreferredWorkModes(
                preferenceData.getPreferredWorkModes());

        preference.setPreferredEmploymentTypes(
                preferenceData.getPreferredEmploymentTypes());

        return preferenceRepository.save(preference);
    }
}
