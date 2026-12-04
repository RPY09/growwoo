package com.growwoo.repository;

import com.growwoo.entity.WorkAuthorization;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkAuthorizationRepository
        extends JpaRepository<WorkAuthorization, Long> {

    Optional<WorkAuthorization> findByCandidateProfileId(
            Long candidateProfileId
    );
}