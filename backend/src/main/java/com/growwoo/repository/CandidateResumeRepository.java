package com.growwoo.repository;

import com.growwoo.entity.CandidateResume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CandidateResumeRepository
        extends JpaRepository<CandidateResume, Long> {

    Optional<CandidateResume> findByCandidateProfileId(
            Long candidateProfileId
    );

    boolean existsByCandidateProfileId(
            Long candidateProfileId
    );
}