package com.growwoo.config;

import com.growwoo.entity.SubscriptionPlan;
import com.growwoo.repository.SubscriptionPlanRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class SubscriptionPlanInitializer
        implements CommandLineRunner {

    private final SubscriptionPlanRepository planRepository;

    public SubscriptionPlanInitializer(
            SubscriptionPlanRepository planRepository) {

        this.planRepository = planRepository;
    }

    @Override
    public void run(String... args) {

        createPlan(
                "STARTER",
                "Starter",
                "Central UniqueRole Profile, Curated verified opportunities, Basic application tracker",
                "0.00",
                "0.00",
                false
        );

        createPlan(
                "PRO_CAREER",
                "Pro Career",
                "Everything in Starter, Job-specific tailored resumes, Priority eligibility matching",
                "499.00",
                "19.00",
                true
        );

        createPlan(
                "ELITE_MENTORSHIP",
                "Elite Mentorship",
                "Everything in Pro Career, 1-on-1 Topmate specialist reviews, LinkedIn and portfolio optimization",
                "1499.00",
                "49.00",
                false
        );
    }

    private void createPlan(
            String planCode,
            String planName,
            String description,
            String indiaPrice,
            String usaPrice,
            boolean recommended) {

        if (planRepository.existsByPlanCode(planCode)) {
            return;
        }

        SubscriptionPlan plan = new SubscriptionPlan();

        plan.setPlanCode(planCode);
        plan.setPlanName(planName);
        plan.setDescription(description);
        plan.setIndiaPrice(new BigDecimal(indiaPrice));
        plan.setUsaPrice(new BigDecimal(usaPrice));
        plan.setBillingCycle("MONTHLY");
        plan.setRecommended(recommended);
        plan.setActive(true);

        planRepository.save(plan);
    }
}