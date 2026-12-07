package com.growwoo.repository;

import com.growwoo.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SkillRepository
        extends JpaRepository<Skill, Long> {

    List<Skill> findByCandidateProfileId(
            Long candidateProfileId);

    boolean existsByCandidateProfileIdAndCategoryAndSkillName(
            Long candidateProfileId,
            String category,
            String skillName
    );

    Optional<Skill> findByIdAndCandidateProfileId(
            Long id,
            Long candidateProfileId
    );
}