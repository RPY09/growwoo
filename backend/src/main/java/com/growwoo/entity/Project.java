package com.growwoo.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_profile_id", nullable = false)
    private CandidateProfile candidateProfile;

    // Basic Project Details

    @Column(nullable = false)
    private String projectName;

    private String projectType;

    @Column(columnDefinition = "TEXT")
    private String problemStatement;

    // Technologies Used

    @Column(columnDefinition = "TEXT")
    private String languagesUsed;

    @Column(columnDefinition = "TEXT")
    private String frameworksUsed;

    @Column(columnDefinition = "TEXT")
    private String databaseUsed;

    @Column(columnDefinition = "TEXT")
    private String toolsAndLibraries;

    // Multiple Project Features

    @ElementCollection
    @CollectionTable(
            name = "project_features",
            joinColumns = @JoinColumn(name = "project_id")
    )
    @OrderColumn(name = "feature_order")
    @Column(name = "feature", columnDefinition = "TEXT")
    private List<String> projectFeatures = new ArrayList<>();

    // Individual Contribution

    @Column(columnDefinition = "TEXT")
    private String contributions;

    // APIs, Integrations and External Services

    @Column(columnDefinition = "TEXT")
    private String integrations;

    // Project Links

    private String githubUrl;

    private String liveUrl;

    private String documentationUrl;

    // Existing Fields - Retained for Compatibility

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String technologiesUsed;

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

    public void setCandidateProfile(
            CandidateProfile candidateProfile) {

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

    public String getToolsAndLibraries() {
        return toolsAndLibraries;
    }

    public void setToolsAndLibraries(
            String toolsAndLibraries) {

        this.toolsAndLibraries = toolsAndLibraries;
    }

    public List<String> getProjectFeatures() {
        return projectFeatures;
    }

    public void setProjectFeatures(
            List<String> projectFeatures) {

        this.projectFeatures = projectFeatures == null
                ? new ArrayList<>()
                : new ArrayList<>(projectFeatures);
    }

    public String getContributions() {
        return contributions;
    }

    public void setContributions(String contributions) {
        this.contributions = contributions;
    }

    public String getIntegrations() {
        return integrations;
    }

    public void setIntegrations(String integrations) {
        this.integrations = integrations;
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

    public String getDocumentationUrl() {
        return documentationUrl;
    }

    public void setDocumentationUrl(
            String documentationUrl) {

        this.documentationUrl = documentationUrl;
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

    public void setTechnologiesUsed(
            String technologiesUsed) {

        this.technologiesUsed = technologiesUsed;
    }

    public String getFeatures() {
        return features;
    }

    public void setFeatures(String features) {
        this.features = features;
    }
}