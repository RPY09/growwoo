
package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Education;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.EducationRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    public Education saveEducation(
            String email,
            Education educationData) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Candidate profile not found"));

        Education education = new Education();

        education.setCandidateProfile(profile);
        education.setDegree(educationData.getDegree());
        education.setSpecialization(
                educationData.getSpecialization());
        education.setInstitution(
                educationData.getInstitution());
        education.setGraduationYear(
                educationData.getGraduationYear());
        education.setGrade(educationData.getGrade());
        education.setGradeType(educationData.getGradeType());
        education.setAdditionalAcademicHistory(
                educationData.getAdditionalAcademicHistory());

        return educationRepository.save(education);
    }
}
