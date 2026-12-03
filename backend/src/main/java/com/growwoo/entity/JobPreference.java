
package com.growwoo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "job_preferences")
public class JobPreference {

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

    @Column(columnDefinition = "TEXT")
    private String preferredJobRoles;

    @Column(columnDefinition = "TEXT")
    private String targetIndustries;

    @Column(columnDefinition = "TEXT")
    private String preferredLocations;

    @Column(columnDefinition = "TEXT")
    private String preferredWorkModes;

    @Column(columnDefinition = "TEXT")
    private String preferredEmploymentTypes;

    public JobPreference() {
    }

    public Long getId() {
        return id;
    }

    public CandidateProfile getCandidateProfile() {
        return candidateProfile;
    }

    public void setCandidateProfile(CandidateProfile candidateProfile) {
        this.candidateProfile = candidateProfile;
    }

    public String getPreferredJobRoles() {
        return preferredJobRoles;
    }

    public void setPreferredJobRoles(String preferredJobRoles) {
        this.preferredJobRoles = preferredJobRoles;
    }

    public String getTargetIndustries() {
        return targetIndustries;
    }

    public void setTargetIndustries(String targetIndustries) {
        this.targetIndustries = targetIndustries;
    }

    public String getPreferredLocations() {
        return preferredLocations;
    }

    public void setPreferredLocations(String preferredLocations) {
        this.preferredLocations = preferredLocations;
    }

    public String getPreferredWorkModes() {
        return preferredWorkModes;
    }

    public void setPreferredWorkModes(String preferredWorkModes) {
        this.preferredWorkModes = preferredWorkModes;
    }

    public String getPreferredEmploymentTypes() {
        return preferredEmploymentTypes;
    }

    public void setPreferredEmploymentTypes(
            String preferredEmploymentTypes) {
        this.preferredEmploymentTypes =
                preferredEmploymentTypes;
    }
}
