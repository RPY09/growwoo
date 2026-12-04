package com.growwoo.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

    // Target Job Roles

    @Column(columnDefinition = "TEXT")
    private String preferredJobRoles;

    // Legacy Fields

    @Column(columnDefinition = "TEXT")
    private String targetIndustries;

    @Column(columnDefinition = "TEXT")
    private String preferredLocations;

    @Column(columnDefinition = "TEXT")
    private String preferredWorkModes;

    @Column(columnDefinition = "TEXT")
    private String preferredEmploymentTypes;

    // Multiple Preferred Locations

    @ElementCollection
    @CollectionTable(
            name = "preferred_locations",
            joinColumns = @JoinColumn(
                    name = "job_preference_id")
    )
    @OrderColumn(name = "location_order")
    @Column(name = "location", nullable = false)
    private List<String> locations = new ArrayList<>();

    // Multiple Work Arrangements

    @ElementCollection
    @CollectionTable(
            name = "preferred_work_modes",
            joinColumns = @JoinColumn(
                    name = "job_preference_id")
    )
    @OrderColumn(name = "work_mode_order")
    @Column(name = "work_mode", nullable = false)
    private List<String> workModes = new ArrayList<>();

    // Multiple Employment Types

    @ElementCollection
    @CollectionTable(
            name = "preferred_employment_types",
            joinColumns = @JoinColumn(
                    name = "job_preference_id")
    )
    @OrderColumn(name = "employment_type_order")
    @Column(name = "employment_type", nullable = false)
    private List<String> employmentTypes = new ArrayList<>();

    // Salary Expectations

    @Column(columnDefinition = "TEXT")
    private String salaryExpectations;

    // Availability

    private String availability;

    // Custom Start Date

    private LocalDate availableStartDate;

    // Default Constructor

    public JobPreference() {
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

    public String getPreferredJobRoles() {
        return preferredJobRoles;
    }

    public void setPreferredJobRoles(
            String preferredJobRoles) {
        this.preferredJobRoles = preferredJobRoles;
    }

    public String getTargetIndustries() {
        return targetIndustries;
    }

    public void setTargetIndustries(
            String targetIndustries) {
        this.targetIndustries = targetIndustries;
    }

    public String getPreferredLocations() {
        return preferredLocations;
    }

    public void setPreferredLocations(
            String preferredLocations) {
        this.preferredLocations = preferredLocations;
    }

    public String getPreferredWorkModes() {
        return preferredWorkModes;
    }

    public void setPreferredWorkModes(
            String preferredWorkModes) {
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

    public List<String> getLocations() {
        return locations;
    }

    public void setLocations(List<String> locations) {
        this.locations = locations == null
                ? new ArrayList<>()
                : new ArrayList<>(locations);
    }

    public List<String> getWorkModes() {
        return workModes;
    }

    public void setWorkModes(List<String> workModes) {
        this.workModes = workModes == null
                ? new ArrayList<>()
                : new ArrayList<>(workModes);
    }

    public List<String> getEmploymentTypes() {
        return employmentTypes;
    }

    public void setEmploymentTypes(
            List<String> employmentTypes) {
        this.employmentTypes = employmentTypes == null
                ? new ArrayList<>()
                : new ArrayList<>(employmentTypes);
    }

    public String getSalaryExpectations() {
        return salaryExpectations;
    }

    public void setSalaryExpectations(
            String salaryExpectations) {
        this.salaryExpectations = salaryExpectations;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public LocalDate getAvailableStartDate() {
        return availableStartDate;
    }

    public void setAvailableStartDate(
            LocalDate availableStartDate) {
        this.availableStartDate = availableStartDate;
    }
}