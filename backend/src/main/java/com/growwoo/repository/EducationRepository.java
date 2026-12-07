package com.growwoo.repository;

import com.growwoo.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EducationRepository
        extends JpaRepository<Education, Long> {

    List<Education> findByCandidateProfileId(
            Long candidateProfileId);

    Optional<Education> findByIdAndCandidateProfileId(
            Long id,
            Long candidateProfileId);
}