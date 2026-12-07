package com.growwoo.repository;

import com.growwoo.entity.SubscriptionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionPlanRepository
        extends JpaRepository<SubscriptionPlan, Long> {

    Optional<SubscriptionPlan> findByPlanCode(String planCode);

    boolean existsByPlanCode(String planCode);

    List<SubscriptionPlan> findByActiveTrueOrderByIndiaPriceAsc();

    Optional<SubscriptionPlan> findByPlanCodeAndActiveTrue(
            String planCode);
}