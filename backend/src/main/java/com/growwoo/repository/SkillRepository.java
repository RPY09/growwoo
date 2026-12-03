
package com.growwoo.repository;

import com.growwoo.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository
        extends JpaRepository<Skill, Long> {

    List<Skill> findByCandidateProfileId(Long candidateProfileId);

    boolean existsByCandidateProfileIdAndCategoryAndSkillName(
            Long candidateProfileId,
            String category,
            String skillName
    );
}
