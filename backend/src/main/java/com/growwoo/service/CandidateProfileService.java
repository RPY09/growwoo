
package com.growwoo.service;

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
            CandidateProfile profileData) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseGet(CandidateProfile::new);

        profile.setUser(user);

        profile.setMobileNumber(profileData.getMobileNumber());
        profile.setCurrentCity(profileData.getCurrentCity());
        profile.setCurrentState(profileData.getCurrentState());
        profile.setCountry(profileData.getCountry());
        profile.setLinkedinUrl(profileData.getLinkedinUrl());
        profile.setGithubUrl(profileData.getGithubUrl());
        profile.setPortfolioUrl(profileData.getPortfolioUrl());

        return profileRepository.save(profile);
    }
}
