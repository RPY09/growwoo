
package com.growwoo.repository;

import com.growwoo.entity.JobPreference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobPreferenceRepository
        extends JpaRepository<JobPreference, Long> {

    Optional<JobPreference> findByCandidateProfileId(
            Long candidateProfileId
    );

    boolean existsByCandidateProfileId(
            Long candidateProfileId
    );
}
