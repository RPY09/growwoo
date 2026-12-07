package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SpecialistPreferenceService {

    private final UserRepository userRepository;
    private final CandidateProfileRepository profileRepository;

    public SpecialistPreferenceService(
            UserRepository userRepository,
            CandidateProfileRepository profileRepository) {

        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    // Save or update specialist preference

    @Transactional
    public Boolean savePreference(
            String email,
            Boolean specialistRequested) {

        if (specialistRequested == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Specialist preference is required");
        }

        CandidateProfile profile = getCandidateProfile(email);

        profile.setSpecialistRequested(specialistRequested);

        profileRepository.save(profile);

        return profile.getSpecialistRequested();
    }

    // Retrieve specialist preference

    @Transactional(readOnly = true)
    public Boolean getPreference(String email) {

        CandidateProfile profile = getCandidateProfile(email);

        return profile.getSpecialistRequested();
    }

    // Retrieve authenticated candidate profile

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