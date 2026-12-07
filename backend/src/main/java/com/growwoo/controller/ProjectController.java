package com.growwoo.controller;

import com.growwoo.entity.Project;
import com.growwoo.service.ProjectService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // ==========================================
    // PROJECT SELECTION DTOs
    // ==========================================

    public record ProjectSelectionRequest(

            @NotNull(message = "Project selection is required")
            Boolean hasProjects

    ) {}

    public record ProjectSelectionResponse(
            Boolean hasProjects
    ) {}

    // ==========================================
    // PROJECT REQUEST DTO
    // ==========================================

    public record ProjectRequest(

            @NotBlank(message = "Project title is required")
            String projectName,

            @NotBlank(message = "Project type is required")
            String projectType,

            @NotBlank(message = "Project purpose is required")
            String problemStatement,

            // Technologies Used
            String languagesUsed,
            String frameworksUsed,
            String databaseUsed,
            String toolsAndLibraries,

            // Multiple Project Features
            @NotEmpty(message = "At least one feature is required")
            List<@NotBlank(message = "Feature cannot be empty")
                    String> projectFeatures,

            @NotBlank(message = "Individual contribution is required")
            String contributions,

            @NotBlank(message = "APIs and integrations are required")
            String integrations,

            // Project Links
            String githubUrl,
            String liveUrl,
            String documentationUrl,

            // Existing Fields
            String description,
            String technologiesUsed,
            String features

    ) {}

    // ==========================================
    // PROJECT RESPONSE DTO
    // ==========================================

    public record ProjectResponse(

            Long id,
            String projectName,
            String projectType,
            String problemStatement,
            String languagesUsed,
            String frameworksUsed,
            String databaseUsed,
            String toolsAndLibraries,
            List<String> projectFeatures,
            String contributions,
            String integrations,
            String githubUrl,
            String liveUrl,
            String documentationUrl,
            String description,
            String technologiesUsed,
            String features

    ) {}

    // ==========================================
    // 1. SAVE OVERALL PROJECT SELECTION
    // ==========================================

    @PutMapping("/projects/selection")
    public ResponseEntity<Map<String, Object>> saveProjectSelection(
            @Valid @RequestBody ProjectSelectionRequest request,
            Authentication authentication) {

        Boolean hasProjects =
                projectService.saveProjectSelection(
                        authentication.getName(),
                        request.hasProjects()
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Project selection saved successfully",
                        "hasProjects",
                        hasProjects
                )
        );
    }

    // ==========================================
    // 2. GET OVERALL PROJECT SELECTION
    // ==========================================

    @GetMapping("/projects/selection")
    public ResponseEntity<ProjectSelectionResponse> getProjectSelection(
            Authentication authentication) {

        Boolean hasProjects =
                projectService.getProjectSelection(
                        authentication.getName()
                );

        return ResponseEntity.ok(
                new ProjectSelectionResponse(hasProjects)
        );
    }

    // ==========================================
    // 3. SAVE INDIVIDUAL PROJECT
    // ==========================================

    @PostMapping("/projects")
    public ResponseEntity<Map<String, String>> saveProject(
            @Valid @RequestBody ProjectRequest request,
            Authentication authentication) {

        String validationError = validateProject(request);

        if (validationError != null) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", validationError)
            );
        }

        Project project = mapToEntity(request);

        Project savedProject =
                projectService.saveProject(
                        authentication.getName(),
                        project
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Project saved successfully",
                        "projectId",
                        savedProject.getId().toString()
                )
        );
    }

    // ==========================================
    // 4. RETRIEVE ALL PROJECTS
    // ==========================================

    @GetMapping("/projects")
    public ResponseEntity<List<ProjectResponse>> getProjects(
            Authentication authentication) {

        List<Project> projects =
                projectService.getProjects(
                        authentication.getName()
                );

        List<ProjectResponse> response = projects
                .stream()
                .map(this::mapToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    // ==========================================
    // 5. UPDATE INDIVIDUAL PROJECT
    // ==========================================

    @PutMapping("/projects/{projectId}")
    public ResponseEntity<Map<String, String>> updateProject(
            @PathVariable("projectId") Long projectId,
            @Valid @RequestBody ProjectRequest request,
            Authentication authentication) {

        String validationError = validateProject(request);

        if (validationError != null) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", validationError)
            );
        }

        Project project = mapToEntity(request);

        Project updatedProject =
                projectService.updateProject(
                        authentication.getName(),
                        projectId,
                        project
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Project updated successfully",
                        "projectId",
                        updatedProject.getId().toString()
                )
        );
    }

    // ==========================================
    // 6. DELETE INDIVIDUAL PROJECT
    // ==========================================

    @DeleteMapping("/projects/{projectId}")
    public ResponseEntity<Map<String, String>> deleteProject(
            @PathVariable("projectId") Long projectId,
            Authentication authentication) {

        projectService.deleteProject(
                authentication.getName(),
                projectId
        );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Project deleted successfully"
                )
        );
    }

    // ==========================================
    // 7. COMMON PROJECT VALIDATION
    // ==========================================

    private String validateProject(ProjectRequest request) {

        // At least one technology category is required
        if (isBlank(request.languagesUsed())
                && isBlank(request.frameworksUsed())
                && isBlank(request.databaseUsed())
                && isBlank(request.toolsAndLibraries())) {

            return "At least one technology is required";
        }

        // At least one project link is required
        if (isBlank(request.githubUrl())
                && isBlank(request.liveUrl())
                && isBlank(request.documentationUrl())) {

            return "At least one project link is required";
        }

        // Validate GitHub URL
        if (!isBlank(request.githubUrl())
                && !isValidUrl(request.githubUrl())) {

            return "Invalid GitHub URL";
        }

        // Validate Live Demo URL
        if (!isBlank(request.liveUrl())
                && !isValidUrl(request.liveUrl())) {

            return "Invalid live demo URL";
        }

        // Validate Documentation or Video URL
        if (!isBlank(request.documentationUrl())
                && !isValidUrl(request.documentationUrl())) {

            return "Invalid documentation or video URL";
        }

        return null;
    }

    // ==========================================
    // 8. CONVERT REQUEST DTO TO ENTITY
    // ==========================================

    private Project mapToEntity(ProjectRequest request) {

        Project project = new Project();

        // Basic Project Details

        project.setProjectName(
                request.projectName());

        project.setProjectType(
                request.projectType());

        project.setProblemStatement(
                request.problemStatement());

        // Technologies Used

        project.setLanguagesUsed(
                request.languagesUsed());

        project.setFrameworksUsed(
                request.frameworksUsed());

        project.setDatabaseUsed(
                request.databaseUsed());

        project.setToolsAndLibraries(
                request.toolsAndLibraries());

        // Multiple Project Features

        project.setProjectFeatures(
                request.projectFeatures());

        // Individual Contribution

        project.setContributions(
                request.contributions());

        // APIs and Integrations

        project.setIntegrations(
                request.integrations());

        // Project Links

        project.setGithubUrl(
                normalizeUrl(request.githubUrl()));

        project.setLiveUrl(
                normalizeUrl(request.liveUrl()));

        project.setDocumentationUrl(
                normalizeUrl(request.documentationUrl()));

        // Existing Fields - Retained for Compatibility

        project.setDescription(
                request.description());

        project.setTechnologiesUsed(
                request.technologiesUsed());

        project.setFeatures(
                request.features());

        return project;
    }

    // ==========================================
    // 9. CONVERT ENTITY TO RESPONSE DTO
    // ==========================================

    private ProjectResponse mapToResponse(Project project) {

        return new ProjectResponse(

                project.getId(),
                project.getProjectName(),
                project.getProjectType(),
                project.getProblemStatement(),
                project.getLanguagesUsed(),
                project.getFrameworksUsed(),
                project.getDatabaseUsed(),
                project.getToolsAndLibraries(),
                List.copyOf(project.getProjectFeatures()),
                project.getContributions(),
                project.getIntegrations(),
                project.getGithubUrl(),
                project.getLiveUrl(),
                project.getDocumentationUrl(),
                project.getDescription(),
                project.getTechnologiesUsed(),
                project.getFeatures()
        );
    }

    // ==========================================
    // 10. HELPER METHODS
    // ==========================================

    private boolean isBlank(String value) {

        return value == null || value.isBlank();
    }

    private String normalizeUrl(String value) {

        return isBlank(value) ? null : value.trim();
    }

    private boolean isValidUrl(String value) {

        try {

            URI uri = new URI(value.trim());

            String scheme = uri.getScheme();

            return scheme != null
                    && ("http".equalsIgnoreCase(scheme)
                    || "https".equalsIgnoreCase(scheme))
                    && uri.getHost() != null
                    && uri.getUserInfo() == null;

        } catch (Exception exception) {

            return false;
        }
    }
}