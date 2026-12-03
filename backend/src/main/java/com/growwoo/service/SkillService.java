
package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.Skill;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.SkillRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    @Transactional
    public void saveSkills(
            String email,
            String programmingLanguages,
            String frameworksLibraries,
            String databases,
            String cloudTechnologies,
            String developmentTools,
            String domainKnowledge) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Candidate profile not found"));

        saveCategory(profile, programmingLanguages,
                "PROGRAMMING_LANGUAGE");

        saveCategory(profile, frameworksLibraries,
                "FRAMEWORK");

        saveCategory(profile, databases,
                "DATABASE");

        saveCategory(profile, cloudTechnologies,
                "CLOUD");

        saveCategory(profile, developmentTools,
                "DEVELOPMENT_TOOL");

        saveCategory(profile, domainKnowledge,
                "DOMAIN_KNOWLEDGE");
    }

    private void saveCategory(
            CandidateProfile profile,
            String skills,
            String category) {

        if (skills == null || skills.isBlank()) {
            return;
        }

        String[] skillNames = skills.split(",");

        for (String name : skillNames) {

            String skillName = name.trim();

            if (skillName.isEmpty()) {
                continue;
            }

            boolean exists = skillRepository
                    .existsByCandidateProfileIdAndCategoryAndSkillName(
                            profile.getId(),
                            category,
                            skillName
                    );

            if (!exists) {

                Skill skill = new Skill();
                skill.setCandidateProfile(profile);
                skill.setSkillName(skillName);
                skill.setCategory(category);

                skillRepository.save(skill);
            }
        }
    }

    public List<Skill> getSkillsByProfileId(Long profileId) {
        return skillRepository.findByCandidateProfileId(profileId);
    }
}
