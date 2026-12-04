package com.growwoo.controller;

import com.growwoo.entity.Certification;
import com.growwoo.service.CertificationService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PastOrPresent;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class CertificationController {

    private final CertificationService certificationService;

    public CertificationController(
            CertificationService certificationService) {

        this.certificationService = certificationService;
    }

    // ==========================================
    // REQUEST DTO
    // ==========================================

    public record CertificationRequest(

            @NotBlank(message = "Certification name is required")
            @Size(max = 255)
            String certificationName,

            @NotBlank(message = "Issuing organisation is required")
            @Size(max = 255)
            String issuingOrganisation,

            @PastOrPresent(
                    message = "Issue date cannot be in the future")
            LocalDate issueDate,

            String credentialUrl

    ) {}

    // ==========================================
    // RESPONSE DTO
    // ==========================================

    public record CertificationResponse(

            Long id,
            String certificationName,
            String issuingOrganisation,
            LocalDate issueDate,
            String credentialUrl

    ) {}

    // ==========================================
    // ADD CERTIFICATION
    // ==========================================

    @PostMapping("/certifications")
    public ResponseEntity<Map<String, Object>> saveCertification(

            @Valid @RequestBody CertificationRequest request,

            Authentication authentication) {

        Certification certification =
                toEntity(request);

        Certification savedCertification =
                certificationService.saveCertification(
                        authentication.getName(),
                        certification
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Certification saved successfully",

                        "certification",
                        toResponse(savedCertification)
                )
        );
    }

    // ==========================================
    // RETRIEVE ALL CERTIFICATIONS
    // ==========================================

    @GetMapping("/certifications")
    public ResponseEntity<List<CertificationResponse>>
    getCertifications(Authentication authentication) {

        List<CertificationResponse> certifications =
                certificationService
                        .getCertifications(
                                authentication.getName())
                        .stream()
                        .map(this::toResponse)
                        .toList();

        return ResponseEntity.ok(certifications);
    }

    // ==========================================
    // UPDATE CERTIFICATION
    // ==========================================

    @PutMapping("/certifications/{certificationId}")
    public ResponseEntity<Map<String, Object>> updateCertification(

            @PathVariable Long certificationId,

            @Valid @RequestBody CertificationRequest request,

            Authentication authentication) {

        Certification certification =
                toEntity(request);

        Certification updatedCertification =
                certificationService.updateCertification(
                        authentication.getName(),
                        certificationId,
                        certification
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Certification updated successfully",

                        "certification",
                        toResponse(updatedCertification)
                )
        );
    }

    // ==========================================
    // DELETE CERTIFICATION
    // ==========================================

    @DeleteMapping("/certifications/{certificationId}")
    public ResponseEntity<Map<String, String>> deleteCertification(

            @PathVariable Long certificationId,

            Authentication authentication) {

        certificationService.deleteCertification(
                authentication.getName(),
                certificationId
        );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Certification deleted successfully"
                )
        );
    }

    // ==========================================
    // CONVERT REQUEST DTO TO ENTITY
    // ==========================================

    private Certification toEntity(
            CertificationRequest request) {

        Certification certification =
                new Certification();

        certification.setCertificationName(
                request.certificationName());

        certification.setIssuingOrganisation(
                request.issuingOrganisation());

        certification.setIssueDate(
                request.issueDate());

        certification.setCredentialUrl(
                request.credentialUrl());

        return certification;
    }

    // ==========================================
    // CONVERT ENTITY TO RESPONSE DTO
    // ==========================================

    private CertificationResponse toResponse(
            Certification certification) {

        return new CertificationResponse(

                certification.getId(),

                certification.getCertificationName(),

                certification.getIssuingOrganisation(),

                certification.getIssueDate(),

                certification.getCredentialUrl()

        );
    }
}