package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Project;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.ProjectRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ProjectService(
            ProjectRepository projectRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.projectRepository = projectRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    // ==========================================
    // 1. SAVE OVERALL PROJECT SELECTION
    // ==========================================

    @Transactional
    public Boolean saveProjectSelection(
            String email,
            Boolean hasProjects) {

        if (hasProjects == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Project selection is required");
        }

        CandidateProfile profile = getCandidateProfile(email);

        List<Project> existingProjects =
                projectRepository.findByCandidateProfileId(
                        profile.getId());

        // Prevent selecting No when projects already exist
        if (Boolean.FALSE.equals(hasProjects)
                && !existingProjects.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Project records already exist");
        }

        profile.setHasProjects(hasProjects);

        profileRepository.save(profile);

        return profile.getHasProjects();
    }

    // ==========================================
    // 2. RETRIEVE OVERALL PROJECT SELECTION
    // ==========================================

    @Transactional(readOnly = true)
    public Boolean getProjectSelection(String email) {

        CandidateProfile profile = getCandidateProfile(email);

        return profile.getHasProjects();
    }

    // ==========================================
    // 3. SAVE INDIVIDUAL PROJECT
    // ==========================================

    @Transactional
    public Project saveProject(
            String email,
            Project projectData) {

        CandidateProfile profile = getCandidateProfile(email);

        validateProjectSelection(profile);

        Project project = new Project();

        project.setCandidateProfile(profile);

        mapProjectDetails(project, projectData);

        return projectRepository.save(project);
    }

    // ==========================================
    // 4. RETRIEVE ALL PROJECTS
    // ==========================================

    @Transactional(readOnly = true)
    public List<Project> getProjects(String email) {

        CandidateProfile profile = getCandidateProfile(email);

        List<Project> projects =
                projectRepository.findByCandidateProfileId(
                        profile.getId());

        // Initialize features before transaction closes
        for (Project project : projects) {

            project.getProjectFeatures().size();
        }

        return projects;
    }

    // ==========================================
    // 5. UPDATE INDIVIDUAL PROJECT
    // ==========================================

    @Transactional
    public Project updateProject(
            String email,
            Long projectId,
            Project projectData) {

        CandidateProfile profile = getCandidateProfile(email);

        Project project = projectRepository
                .findByIdAndCandidateProfileId(
                        projectId,
                        profile.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Project record not found"));

        validateProjectSelection(profile);

        mapProjectDetails(project, projectData);

        Project updatedProject =
                projectRepository.save(project);

        // Initialize features before transaction closes
        updatedProject.getProjectFeatures().size();

        return updatedProject;
    }

    // ==========================================
    // 6. DELETE INDIVIDUAL PROJECT
    // ==========================================

    @Transactional
    public void deleteProject(
            String email,
            Long projectId) {

        CandidateProfile profile = getCandidateProfile(email);

        Project project = projectRepository
                .findByIdAndCandidateProfileId(
                        projectId,
                        profile.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Project record not found"));

        projectRepository.delete(project);
    }

    // ==========================================
    // 7. VALIDATE PROJECT SELECTION
    // ==========================================

    private void validateProjectSelection(
            CandidateProfile profile) {

        // Ensure project selection is submitted
        if (profile.getHasProjects() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Select whether you have projects first");
        }

        // Candidates who selected No cannot add or update projects
        if (Boolean.FALSE.equals(profile.getHasProjects())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Candidate has selected no projects");
        }
    }

    // ==========================================
    // 8. MAP PROJECT DETAILS
    // ==========================================

    private void mapProjectDetails(
            Project project,
            Project projectData) {

        // Basic Project Details

        project.setProjectName(
                projectData.getProjectName());

        project.setProjectType(
                projectData.getProjectType());

        project.setProblemStatement(
                projectData.getProblemStatement());

        // Technologies Used

        project.setLanguagesUsed(
                projectData.getLanguagesUsed());

        project.setFrameworksUsed(
                projectData.getFrameworksUsed());

        project.setDatabaseUsed(
                projectData.getDatabaseUsed());

        project.setToolsAndLibraries(
                projectData.getToolsAndLibraries());

        // Multiple Project Features

        project.setProjectFeatures(
                projectData.getProjectFeatures());

        // Individual Contribution

        project.setContributions(
                projectData.getContributions());

        // APIs, Integrations and External Services

        project.setIntegrations(
                projectData.getIntegrations());

        // Project Links

        project.setGithubUrl(
                projectData.getGithubUrl());

        project.setLiveUrl(
                projectData.getLiveUrl());

        project.setDocumentationUrl(
                projectData.getDocumentationUrl());

        // Existing Fields - Retained for Compatibility

        project.setDescription(
                projectData.getDescription());

        project.setTechnologiesUsed(
                projectData.getTechnologiesUsed());

        project.setFeatures(
                projectData.getFeatures());
    }

    // ==========================================
    // 9. RETRIEVE AUTHENTICATED CANDIDATE PROFILE
    // ==========================================

    private CandidateProfile getCandidateProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        return profileRepository.findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Candidate profile not found"));
    }
}