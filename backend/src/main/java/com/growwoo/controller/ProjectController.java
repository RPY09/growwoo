
package com.growwoo.controller;

import com.growwoo.entity.Project;
import com.growwoo.service.ProjectService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    public record ProjectRequest(
            String projectName,
            String problemStatement,
            String languagesUsed,
            String frameworksUsed,
            String databaseUsed,
            String contributions,
            String features,
            String githubUrl,
            String liveUrl
    ) {}

    @PostMapping("/projects")
    public ResponseEntity<Map<String, String>> saveProject(
            @RequestBody ProjectRequest request,
            Authentication authentication) {

        Project project = new Project();

        project.setProjectName(request.projectName());
        project.setProblemStatement(request.problemStatement());
        project.setLanguagesUsed(request.languagesUsed());
        project.setFrameworksUsed(request.frameworksUsed());
        project.setDatabaseUsed(request.databaseUsed());
        project.setContributions(request.contributions());
        project.setFeatures(request.features());
        project.setGithubUrl(request.githubUrl());
        project.setLiveUrl(request.liveUrl());

        Project savedProject = projectService.saveProject(
                authentication.getName(),
                project
        );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Project saved successfully",
                        "projectId", savedProject.getId().toString()
                )
        );
    }
}
