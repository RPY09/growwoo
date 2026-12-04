package com.growwoo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "experiences")
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_profile_id", nullable = false)
    private CandidateProfile candidateProfile;

    // Basic Experience Details
    private String jobTitle;
    private String companyName;
    private String employmentType;

    private LocalDate startDate;
    private LocalDate endDate;

    private Boolean currentlyWorking = false;

    // Purpose of the Role
    @Column(columnDefinition = "TEXT")
    private String rolePurpose;

    // Specific Tasks Performed
    @ElementCollection
    @CollectionTable(
        name = "experience_tasks",
        joinColumns = @JoinColumn(name = "experience_id")
    )
    @OrderColumn(name = "task_order")
    @Column(name = "task", columnDefinition = "TEXT")
    private List<String> tasks = new ArrayList<>();

    // Technologies and Tools
    @Column(columnDefinition = "TEXT")
    private String technologiesUsed;

    // Implementation Approach
    @Column(columnDefinition = "TEXT")
    private String implementationApproach;

    // Individual Contribution
    @Column(columnDefinition = "TEXT")
    private String individualContribution;

    // Result of Work
    @Column(columnDefinition = "TEXT")
    private String workResult;

    // Existing Fields - Retained for Compatibility
    private String location;
    private String domain;
    private String duration;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String responsibilities;

    @Column(columnDefinition = "TEXT")
    private String achievements;

    public Experience() {
    }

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

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Boolean getCurrentlyWorking() {
        return currentlyWorking;
    }

    public void setCurrentlyWorking(Boolean currentlyWorking) {
        this.currentlyWorking = currentlyWorking;
    }

    public String getRolePurpose() {
        return rolePurpose;
    }

    public void setRolePurpose(String rolePurpose) {
        this.rolePurpose = rolePurpose;
    }

    public List<String> getTasks() {
        return tasks;
    }

    public void setTasks(List<String> tasks) {
        this.tasks = tasks == null
                ? new ArrayList<>()
                : new ArrayList<>(tasks);
    }

    public String getTechnologiesUsed() {
        return technologiesUsed;
    }

    public void setTechnologiesUsed(String technologiesUsed) {
        this.technologiesUsed = technologiesUsed;
    }

    public String getImplementationApproach() {
        return implementationApproach;
    }

    public void setImplementationApproach(
            String implementationApproach) {
        this.implementationApproach = implementationApproach;
    }

    public String getIndividualContribution() {
        return individualContribution;
    }

    public void setIndividualContribution(
            String individualContribution) {
        this.individualContribution = individualContribution;
    }

    public String getWorkResult() {
        return workResult;
    }

    public void setWorkResult(String workResult) {
        this.workResult = workResult;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResponsibilities() {
        return responsibilities;
    }

    public void setResponsibilities(String responsibilities) {
        this.responsibilities = responsibilities;
    }

    public String getAchievements() {
        return achievements;
    }

    public void setAchievements(String achievements) {
        this.achievements = achievements;
    }
}