package com.growwoo.service;

import com.growwoo.dto.CandidateProfileRequest;
import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CandidateProfileService {

    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public CandidateProfileService(
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CandidateProfile saveProfile(
            String email,
            CandidateProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseGet(CandidateProfile::new);

        profile.setUser(user);

        // Basic Personal Information
        profile.setFirstName(request.getFirstName());
        profile.setLastName(request.getLastName());
        profile.setMobileNumber(request.getMobileNumber());
        profile.setCountryCode(request.getCountryCode());
        profile.setCountry(request.getCountry());
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setGender(request.getGender());

        // Address Details
        profile.setStreetAddress(request.getStreetAddress());
        profile.setCurrentCity(request.getCurrentCity());
        profile.setCurrentState(request.getCurrentState());
        profile.setPostalCode(request.getPostalCode());

        // Professional Links
        profile.setLinkedinUrl(request.getLinkedinUrl());
        profile.setGithubUrl(request.getGithubUrl());
        profile.setPortfolioUrl(request.getPortfolioUrl());

        return profileRepository.save(profile);
    }
    @Transactional(readOnly = true)
public CandidateProfile getProfile(String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                    new IllegalArgumentException("User not found"));

    return profileRepository.findByUserId(user.getId())
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "Candidate profile not found"));
}
}