package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Certification;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.CertificationRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.net.URI;
import java.util.List;

@Service
public class CertificationService {

    private final CertificationRepository certificationRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public CertificationService(
            CertificationRepository certificationRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.certificationRepository = certificationRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    // ==========================================
    // SAVE CERTIFICATION
    // ==========================================

    @Transactional
    public Certification saveCertification(
            String email,
            Certification certificationData) {

        CandidateProfile profile =
                getCandidateProfile(email);

        validateCertification(certificationData);

        Certification certification = new Certification();

        certification.setCandidateProfile(profile);

        updateCertificationFields(
                certification,
                certificationData);

        return certificationRepository.save(certification);
    }

    // ==========================================
    // RETRIEVE ALL CERTIFICATIONS
    // ==========================================

    @Transactional(readOnly = true)
    public List<Certification> getCertifications(
            String email) {

        CandidateProfile profile =
                getCandidateProfile(email);

        return certificationRepository
                .findByCandidateProfileId(profile.getId());
    }

    // ==========================================
    // UPDATE CERTIFICATION
    // ==========================================

    @Transactional
    public Certification updateCertification(
            String email,
            Long certificationId,
            Certification certificationData) {

        CandidateProfile profile =
                getCandidateProfile(email);

        Certification certification =
                certificationRepository
                        .findByIdAndCandidateProfileId(
                                certificationId,
                                profile.getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Certification not found"));

        validateCertification(certificationData);

        updateCertificationFields(
                certification,
                certificationData);

        return certificationRepository.save(certification);
    }

    // ==========================================
    // DELETE CERTIFICATION
    // ==========================================

    @Transactional
    public void deleteCertification(
            String email,
            Long certificationId) {

        CandidateProfile profile =
                getCandidateProfile(email);

        Certification certification =
                certificationRepository
                        .findByIdAndCandidateProfileId(
                                certificationId,
                                profile.getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Certification not found"));

        certificationRepository.delete(certification);
    }

    // ==========================================
    // MAP CERTIFICATION FIELDS
    // ==========================================

    private void updateCertificationFields(
            Certification certification,
            Certification certificationData) {

        certification.setCertificationName(
                certificationData
                        .getCertificationName().trim());

        certification.setIssuingOrganisation(
                certificationData
                        .getIssuingOrganisation().trim());

        certification.setIssueDate(
                certificationData.getIssueDate());

        String credentialUrl =
                certificationData.getCredentialUrl();

        certification.setCredentialUrl(
                credentialUrl == null
                        || credentialUrl.isBlank()
                        ? null
                        : credentialUrl.trim());
    }

    // ==========================================
    // VALIDATE CERTIFICATION
    // ==========================================

    private void validateCertification(
            Certification certification) {

        String certificationName =
                certification.getCertificationName();

        String issuingOrganisation =
                certification.getIssuingOrganisation();

        if (certificationName == null
                || certificationName.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Certification name is required");
        }

        if (issuingOrganisation == null
                || issuingOrganisation.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Issuing organisation is required");
        }

        if (certificationName.trim().length() > 255
                || issuingOrganisation.trim().length() > 255) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Certification name and issuing organisation "
                            + "must not exceed 255 characters");
        }

        LocalDate issueDate =
                certification.getIssueDate();

        if (issueDate != null
                && issueDate.isAfter(LocalDate.now())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Issue date cannot be in the future");
        }

        String credentialUrl =
                certification.getCredentialUrl();

        if (credentialUrl != null
                && !credentialUrl.isBlank()
                && !isValidUrl(credentialUrl.trim())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid credential URL");
        }
    }

    // ==========================================
    // VALIDATE CREDENTIAL URL
    // ==========================================

    private boolean isValidUrl(String url) {

        try {

            URI uri = URI.create(url);

            return ("http".equalsIgnoreCase(uri.getScheme())
                    || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getHost() != null
                    && uri.getUserInfo() == null;

        } catch (IllegalArgumentException exception) {

            return false;
        }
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