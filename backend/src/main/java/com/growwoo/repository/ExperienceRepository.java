
package com.growwoo.repository;

import com.growwoo.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperienceRepository
        extends JpaRepository<Experience, Long> {

    List<Experience> findByCandidateProfileId(Long candidateProfileId);
}
