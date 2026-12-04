package com.growwoo.repository;

import com.growwoo.entity.Certification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CertificationRepository
        extends JpaRepository<Certification, Long> {

    List<Certification> findByCandidateProfileId(
            Long candidateProfileId
    );

    Optional<Certification> findByIdAndCandidateProfileId(
            Long id,
            Long candidateProfileId
    );
}