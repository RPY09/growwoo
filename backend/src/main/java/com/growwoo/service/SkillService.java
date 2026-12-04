package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Skill;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.SkillRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

@Service
public class SkillService {

    private final SkillRepository skillRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    public SkillService(
            SkillRepository skillRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.skillRepository = skillRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    // ==========================================
    // SAVE MULTIPLE SKILLS
    // ==========================================

    @Transactional
    public List<Skill> saveSkills(
            String email,
            List<Skill> skillsData) {

        CandidateProfile profile = getCandidateProfile(email);

        if (skillsData == null || skillsData.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "At least one skill is required");
        }

        List<Skill> existingSkills = new ArrayList<>(
                skillRepository.findByCandidateProfileId(
                        profile.getId()));

        List<Skill> savedSkills = new ArrayList<>();

        for (Skill skillData : skillsData) {

            String skillName = skillData.getSkillName();

            if (skillName == null || skillName.isBlank()) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Skill name is required");
            }

            skillName = skillName.trim();

            String category =
                    normalizeCategory(skillData.getCategory());

            // Prevent duplicate skills (case-insensitive)
            for (Skill existingSkill : existingSkills) {

                if (normalizeCategory(existingSkill.getCategory())
                        .equals(category)
                        && existingSkill.getSkillName()
                        .trim()
                        .equalsIgnoreCase(skillName)) {

                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Skill already exists: " + skillName);
                }
            }

            Skill skill = new Skill();

            skill.setCandidateProfile(profile);

            // Basic Skill Details

            skill.setSkillName(skillName);

            skill.setCategory(category);

            // Proficiency

            skill.setProficiency(
                    skillData.getProficiency());

            // Where Used

            skill.setWhereUsed(
                    skillData.getWhereUsed());

            // How Recently Used

            skill.setRecency(
                    skillData.getRecency());

            // Supporting Project or Experience

            skill.setSupportingProjectOrExperience(
                    skillData.getSupportingProjectOrExperience());

            Skill savedSkill = skillRepository.save(skill);

            savedSkills.add(savedSkill);

            // Prevent duplicates within the same request
            existingSkills.add(savedSkill);
        }

        return savedSkills;
    }

    // ==========================================
    // RETRIEVE ALL CANDIDATE SKILLS
    // ==========================================

    @Transactional(readOnly = true)
    public List<Skill> getSkills(String email) {

        CandidateProfile profile = getCandidateProfile(email);

        return skillRepository.findByCandidateProfileId(
                profile.getId());
    }

    // ==========================================
    // RETRIEVE SKILLS BY PROFILE ID
    // ==========================================

    @Transactional(readOnly = true)
    public List<Skill> getSkillsByProfileId(Long profileId) {

        return skillRepository.findByCandidateProfileId(
                profileId);
    }

    // ==========================================
    // NORMALIZE SKILL CATEGORY
    // ==========================================

    private String normalizeCategory(String category) {

        if (category == null || category.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Skill category is required");
        }

        String normalized = category.trim()
                .toUpperCase(Locale.ROOT)
                .replaceAll("[\\s-]+", "_");

        return switch (normalized) {

            case "PROGRAMMING_LANGUAGE",
                 "PROGRAMMING_LANGUAGES"
                    -> "PROGRAMMING_LANGUAGE";

            case "FRAMEWORK",
                 "FRAMEWORKS",
                 "FRAMEWORKS_LIBRARIES"
                    -> "FRAMEWORK";

            case "DATABASE",
                 "DATABASES"
                    -> "DATABASE";

            case "CLOUD",
                 "CLOUD_TECHNOLOGIES"
                    -> "CLOUD";

            case "TOOL",
                 "TOOLS",
                 "DEVELOPMENT_TOOL",
                 "DEVELOPMENT_TOOLS"
                    -> "DEVELOPMENT_TOOL";

            case "DATA_TOOL",
                 "DATA_TOOLS"
                    -> "DATA_TOOL";

            case "OTHER_SKILL",
                 "OTHER_SKILLS",
                 "DOMAIN_KNOWLEDGE"
                    -> "OTHER_SKILL";

            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid skill category: " + category);
        };
    }

    // ==========================================
    // RETRIEVE CANDIDATE PROFILE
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