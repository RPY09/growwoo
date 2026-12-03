
package com.growwoo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_profile_id", nullable = false)
    private CandidateProfile candidateProfile;

    @Column(nullable = false)
    private String projectName;

    private String projectType;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String technologiesUsed;

    @Column(columnDefinition = "TEXT")
    private String contributions;

    private String githubUrl;
    private String liveUrl;

    // Additional fields matching GrowWoo frontend

    @Column(columnDefinition = "TEXT")
    private String problemStatement;

    @Column(columnDefinition = "TEXT")
    private String languagesUsed;

    @Column(columnDefinition = "TEXT")
    private String frameworksUsed;

    @Column(columnDefinition = "TEXT")
    private String databaseUsed;

    @Column(columnDefinition = "TEXT")
    private String features;

    public Project() {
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

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTechnologiesUsed() {
        return technologiesUsed;
    }

    public void setTechnologiesUsed(String technologiesUsed) {
        this.technologiesUsed = technologiesUsed;
    }

    public String getContributions() {
        return contributions;
    }

    public void setContributions(String contributions) {
        this.contributions = contributions;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getLiveUrl() {
        return liveUrl;
    }

    public void setLiveUrl(String liveUrl) {
        this.liveUrl = liveUrl;
    }

    public String getProblemStatement() {
        return problemStatement;
    }

    public void setProblemStatement(String problemStatement) {
        this.problemStatement = problemStatement;
    }

    public String getLanguagesUsed() {
        return languagesUsed;
    }

    public void setLanguagesUsed(String languagesUsed) {
        this.languagesUsed = languagesUsed;
    }

    public String getFrameworksUsed() {
        return frameworksUsed;
    }

    public void setFrameworksUsed(String frameworksUsed) {
        this.frameworksUsed = frameworksUsed;
    }

    public String getDatabaseUsed() {
        return databaseUsed;
    }

    public void setDatabaseUsed(String databaseUsed) {
        this.databaseUsed = databaseUsed;
    }

    public String getFeatures() {
        return features;
    }

    public void setFeatures(String features) {
        this.features = features;
    }
}
