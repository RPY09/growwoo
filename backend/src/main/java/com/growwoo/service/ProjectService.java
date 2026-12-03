
package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Project;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.ProjectRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    public Project saveProject(String email, Project projectData) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Candidate profile not found"));

        Project project = new Project();

        project.setCandidateProfile(profile);
        project.setProjectName(projectData.getProjectName());
        project.setProblemStatement(projectData.getProblemStatement());
        project.setLanguagesUsed(projectData.getLanguagesUsed());
        project.setFrameworksUsed(projectData.getFrameworksUsed());
        project.setDatabaseUsed(projectData.getDatabaseUsed());
        project.setContributions(projectData.getContributions());
        project.setFeatures(projectData.getFeatures());
        project.setGithubUrl(projectData.getGithubUrl());
        project.setLiveUrl(projectData.getLiveUrl());

        return projectRepository.save(project);
    }
}
