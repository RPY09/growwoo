package com.growwoo.controller;

import com.growwoo.entity.Skill;
import com.growwoo.service.SkillService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    // ==========================================
    // INDIVIDUAL SKILL REQUEST DTO
    // ==========================================

    public record SkillRequest(

            @NotBlank(message = "Skill name is required")
            @Size(max = 255)
            String skillName,

            @NotBlank(message = "Skill category is required")
            @Size(max = 255)
            String category,

            @NotBlank(message = "Proficiency is required")
            @Size(max = 255)
            String proficiency,

            @NotBlank(message = "Where used is required")
            @Size(max = 255)
            String whereUsed,

            @NotBlank(message = "Recency is required")
            @Size(max = 255)
            String recency,

            String supportingProjectOrExperience

    ) {}

    // ==========================================
    // MULTIPLE SKILLS REQUEST DTO
    // ==========================================

    public record SkillsRequest(

            @NotEmpty(message = "At least one skill is required")
            List<@NotNull @Valid SkillRequest> skills

    ) {}

    // ==========================================
    // SKILL RESPONSE DTO
    // ==========================================

    public record SkillResponse(

            Long id,
            String skillName,
            String category,
            String proficiency,
            String whereUsed,
            String recency,
            String supportingProjectOrExperience

    ) {}

    // ==========================================
    // SAVE MULTIPLE SKILLS
    // ==========================================

    @PostMapping("/skills")
    public ResponseEntity<Map<String, Object>> saveSkills(
            @Valid @RequestBody SkillsRequest request,
            Authentication authentication) {

        List<Skill> skills = request.skills()
                .stream()
                .map(skillRequest -> {

                    Skill skill = new Skill();

                    skill.setSkillName(
                            skillRequest.skillName().trim());

                    skill.setCategory(
                            skillRequest.category().trim());

                    skill.setProficiency(
                            skillRequest.proficiency().trim());

                    skill.setWhereUsed(
                            skillRequest.whereUsed().trim());

                    skill.setRecency(
                            skillRequest.recency().trim());

                    skill.setSupportingProjectOrExperience(
                            normalizeOptionalValue(
                                    skillRequest
                                    .supportingProjectOrExperience()
                            )
                    );

                    return skill;

                })
                .toList();

        List<Skill> savedSkills =
                skillService.saveSkills(
                        authentication.getName(),
                        skills
                );

        List<SkillResponse> response = savedSkills
                .stream()
                .map(this::toSkillResponse)
                .toList();

        return ResponseEntity.ok(
                Map.of(
                        "message", "Skills saved successfully",
                        "savedCount", savedSkills.size(),
                        "skills", response
                )
        );
    }

    // ==========================================
    // RETRIEVE ALL CANDIDATE SKILLS
    // ==========================================

    @GetMapping("/skills")
    public ResponseEntity<List<SkillResponse>> getSkills(
            Authentication authentication) {

        List<Skill> skills =
                skillService.getSkills(
                        authentication.getName()
                );

        List<SkillResponse> response = skills
                .stream()
                .map(this::toSkillResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    // ==========================================
    // CONVERT ENTITY TO RESPONSE DTO
    // ==========================================

    private SkillResponse toSkillResponse(Skill skill) {

        return new SkillResponse(

                skill.getId(),
                skill.getSkillName(),
                skill.getCategory(),
                skill.getProficiency(),
                skill.getWhereUsed(),
                skill.getRecency(),
                skill.getSupportingProjectOrExperience()

        );
    }

    // ==========================================
    // NORMALIZE OPTIONAL TEXT
    // ==========================================

    private String normalizeOptionalValue(String value) {

        return value == null || value.isBlank()
                ? null
                : value.trim();
    }
}