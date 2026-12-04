package com.growwoo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "certifications")
public class Certification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "candidate_profile_id",
            nullable = false
    )
    private CandidateProfile candidateProfile;

    @Column(nullable = false)
    private String certificationName;

    @Column(nullable = false)
    private String issuingOrganisation;

    private LocalDate issueDate;

    @Column(columnDefinition = "TEXT")
    private String credentialUrl;

    // Default Constructor

    public Certification() {
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public CandidateProfile getCandidateProfile() {
        return candidateProfile;
    }

    public void setCandidateProfile(
            CandidateProfile candidateProfile) {
        this.candidateProfile = candidateProfile;
    }

    public String getCertificationName() {
        return certificationName;
    }

    public void setCertificationName(
            String certificationName) {
        this.certificationName = certificationName;
    }

    public String getIssuingOrganisation() {
        return issuingOrganisation;
    }

    public void setIssuingOrganisation(
            String issuingOrganisation) {
        this.issuingOrganisation = issuingOrganisation;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public String getCredentialUrl() {
        return credentialUrl;
    }

    public void setCredentialUrl(String credentialUrl) {
        this.credentialUrl = credentialUrl;
    }
}