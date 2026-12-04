package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.User;
import com.growwoo.entity.WorkAuthorization;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.UserRepository;
import com.growwoo.repository.WorkAuthorizationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;

@Service
public class WorkAuthorizationService {

    private final WorkAuthorizationRepository
            workAuthorizationRepository;

    private final CandidateProfileRepository
            profileRepository;

    private final UserRepository userRepository;

    public WorkAuthorizationService(
            WorkAuthorizationRepository workAuthorizationRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.workAuthorizationRepository =
                workAuthorizationRepository;

        this.profileRepository = profileRepository;

        this.userRepository = userRepository;
    }

    // ==========================================
    // SAVE OR UPDATE WORK AUTHORIZATION
    // ==========================================

    @Transactional
    public WorkAuthorization saveWorkAuthorization(
            String email,
            String visaStatus,
            Boolean workAuthorized,
            LocalDate visaExpiryDate) {

        CandidateProfile profile =
                getCandidateProfile(email);

        if (visaStatus == null || visaStatus.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Visa status is required");
        }

        if (workAuthorized == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Work authorization is required");
        }

        WorkAuthorization workAuthorization =
                workAuthorizationRepository
                        .findByCandidateProfileId(profile.getId())
                        .orElseGet(WorkAuthorization::new);

        workAuthorization.setCandidateProfile(profile);

        workAuthorization.setVisaStatus(
                visaStatus.trim());

        workAuthorization.setWorkAuthorized(
                workAuthorized);

        workAuthorization.setVisaExpiryDate(
                visaExpiryDate);

        return workAuthorizationRepository.save(
                workAuthorization);
    }

    // ==========================================
    // RETRIEVE WORK AUTHORIZATION
    // ==========================================

    @Transactional(readOnly = true)
    public WorkAuthorization getWorkAuthorization(
            String email) {

        CandidateProfile profile =
                getCandidateProfile(email);

        return workAuthorizationRepository
                .findByCandidateProfileId(profile.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Work authorization details not found"));
    }

    // ==========================================
    // RETRIEVE CANDIDATE PROFILE
    // ==========================================

    private CandidateProfile getCandidateProfile(
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        return profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Candidate profile not found"));
    }
}