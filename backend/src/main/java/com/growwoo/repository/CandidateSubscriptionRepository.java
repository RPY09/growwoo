package com.growwoo.repository;

import com.growwoo.entity.CandidateSubscription;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CandidateSubscriptionRepository
        extends JpaRepository<CandidateSubscription, Long> {

    Optional<CandidateSubscription> findByCandidateProfileId(
            Long candidateProfileId);

    boolean existsByCandidateProfileId(
            Long candidateProfileId);
}