
package com.growwoo.controller;

import com.growwoo.service.SkillService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    public record SkillRequest(
            String programmingLanguages,
            String frameworksLibraries,
            String databases,
            String cloudTechnologies,
            String developmentTools,
            String domainKnowledge
    ) {}

    @PostMapping("/skills")
    public ResponseEntity<Map<String, String>> saveSkills(
            @RequestBody SkillRequest request,
            Authentication authentication) {

        skillService.saveSkills(
                authentication.getName(),
                request.programmingLanguages(),
                request.frameworksLibraries(),
                request.databases(),
                request.cloudTechnologies(),
                request.developmentTools(),
                request.domainKnowledge()
        );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Skills saved successfully"
                )
        );
    }
}
