package com.growwoo.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "work_authorizations")
public class WorkAuthorization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "candidate_profile_id",
            nullable = false,
            unique = true
    )
    private CandidateProfile candidateProfile;

    @Column(nullable = false)
    private String visaStatus;

    @Column(nullable = false)
    private Boolean workAuthorized;

    private LocalDate visaExpiryDate;

    // Default Constructor

    public WorkAuthorization() {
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

    public String getVisaStatus() {
        return visaStatus;
    }

    public void setVisaStatus(String visaStatus) {
        this.visaStatus = visaStatus;
    }

    public Boolean getWorkAuthorized() {
        return workAuthorized;
    }

    public void setWorkAuthorized(Boolean workAuthorized) {
        this.workAuthorized = workAuthorized;
    }

    public LocalDate getVisaExpiryDate() {
        return visaExpiryDate;
    }

    public void setVisaExpiryDate(LocalDate visaExpiryDate) {
        this.visaExpiryDate = visaExpiryDate;
    }
}