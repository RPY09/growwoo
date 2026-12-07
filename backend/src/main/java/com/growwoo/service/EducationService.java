package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Education;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.EducationRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EducationService {

    private final EducationRepository educationRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public EducationService(
            EducationRepository educationRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.educationRepository = educationRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    // 1. Save Education Details
    @Transactional
    public Education saveEducation(
            String email,
            Education educationData) {

        CandidateProfile profile = getCandidateProfile(email);

        Education education = new Education();

        education.setCandidateProfile(profile);

        mapEducationDetails(education, educationData);

        return educationRepository.save(education);
    }

    // 2. Retrieve All Education Details
    @Transactional(readOnly = true)
    public List<Education> getEducation(String email) {

        CandidateProfile profile = getCandidateProfile(email);

        return educationRepository
                .findByCandidateProfileId(profile.getId());
    }

    // 3. Update Education Details
    @Transactional
    public Education updateEducation(
            String email,
            Long educationId,
            Education educationData) {

        CandidateProfile profile = getCandidateProfile(email);

        Education education = educationRepository
                .findByIdAndCandidateProfileId(
                        educationId,
                        profile.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Education record not found"));

        mapEducationDetails(education, educationData);

        return educationRepository.save(education);
    }

    // 4. Delete Education Details
    @Transactional
    public void deleteEducation(
            String email,
            Long educationId) {

        CandidateProfile profile = getCandidateProfile(email);

        Education education = educationRepository
                .findByIdAndCandidateProfileId(
                        educationId,
                        profile.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Education record not found"));

        educationRepository.delete(education);
    }

    // 5. Map Education Fields
    private void mapEducationDetails(
            Education education,
            Education educationData) {

        // Education Details
        education.setDegree(
                educationData.getDegree());

        education.setSpecialization(
                educationData.getSpecialization());

        education.setInstitution(
                educationData.getInstitution());

        education.setUniversity(
                educationData.getUniversity());

        education.setCurrentStatus(
                educationData.getCurrentStatus());

        // Education Duration
        education.setStartDate(
                educationData.getStartDate());

        education.setCompletionDate(
                educationData.getCompletionDate());

        // Academic Performance
        education.setGrade(
                educationData.getGrade());

        education.setGradeType(
                educationData.getGradeType());

        // Institution Address
        education.setInstitutionAddress(
                educationData.getInstitutionAddress());

        // Existing Fields
        education.setGraduationYear(
                educationData.getGraduationYear());

        education.setAdditionalAcademicHistory(
                educationData.getAdditionalAcademicHistory());
    }

    // 6. Retrieve Authenticated Candidate Profile
    private CandidateProfile getCandidateProfile(String email) {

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