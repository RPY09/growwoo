package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.CandidateSubscription;
import com.growwoo.entity.SubscriptionPlan;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.CandidateSubscriptionRepository;
import com.growwoo.repository.SubscriptionPlanRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Locale;

@Service
public class CandidateSubscriptionService {

    private final CandidateSubscriptionRepository subscriptionRepository;
    private final SubscriptionPlanRepository planRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;
    private final SubscriptionPlanService planService;

    public CandidateSubscriptionService(
            CandidateSubscriptionRepository subscriptionRepository,
            SubscriptionPlanRepository planRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository,
            SubscriptionPlanService planService) {

        this.subscriptionRepository = subscriptionRepository;
        this.planRepository = planRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
        this.planService = planService;
    }

    // Select or update subscription plan

    @Transactional
    public CandidateSubscriptionResponse selectPlan(
            String email,
            String planCode) {

        if (planCode == null || planCode.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Subscription plan is required");
        }

        CandidateProfile profile = getCandidateProfile(email);

        if (Boolean.TRUE.equals(profile.getRegistrationCompleted())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Registration is already completed");
        }

        String normalizedPlanCode =
                planCode.trim().toUpperCase(Locale.ROOT);

        SubscriptionPlan plan = planRepository
                .findByPlanCodeAndActiveTrue(normalizedPlanCode)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Subscription plan not found"));

        String currency =
                planService.resolveCurrency(profile.getCountry());

        BigDecimal price =
                planService.resolvePrice(plan, currency);

        if (price == null || price.signum() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Invalid subscription pricing");
        }

        CandidateSubscription subscription =
                subscriptionRepository
                        .findByCandidateProfileId(profile.getId())
                        .orElseGet(CandidateSubscription::new);

        // Preserve existing selection when nothing has changed

        if (subscription.getId() != null
                && subscription.getSubscriptionPlan().getId()
                        .equals(plan.getId())
                && currency.equals(subscription.getCurrency())
                && price.compareTo(subscription.getPrice()) == 0
                && plan.getBillingCycle()
                        .equals(subscription.getBillingCycle())) {

            return mapToResponse(subscription);
        }

        LocalDateTime now = LocalDateTime.now();

        subscription.setCandidateProfile(profile);
        subscription.setSubscriptionPlan(plan);
        subscription.setPrice(price);
        subscription.setCurrency(currency);
        subscription.setBillingCycle(plan.getBillingCycle());
        subscription.setSelectedAt(now);

        // Free plan activation

        if ("STARTER".equals(plan.getPlanCode())
                && price.compareTo(BigDecimal.ZERO) == 0) {

            subscription.setStatus("ACTIVE");
            subscription.setActivatedAt(now);
            subscription.setExpiresAt(null);

        } else {

            // Paid plans require verified payment

            subscription.setStatus("PENDING_PAYMENT");
            subscription.setActivatedAt(null);
            subscription.setExpiresAt(null);
        }

        CandidateSubscription savedSubscription =
                subscriptionRepository.save(subscription);

        return mapToResponse(savedSubscription);
    }

    // Retrieve selected subscription

    @Transactional(readOnly = true)
    public CandidateSubscriptionResponse getSubscription(
            String email) {

        CandidateProfile profile = getCandidateProfile(email);

        CandidateSubscription subscription =
                subscriptionRepository
                        .findByCandidateProfileId(profile.getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "No subscription plan selected"));

        return mapToResponse(subscription);
    }

    // Retrieve authenticated candidate profile

    private CandidateProfile getCandidateProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        return profileRepository.findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Candidate profile not found"));
    }

    // Convert entity into response

    private CandidateSubscriptionResponse mapToResponse(
            CandidateSubscription subscription) {

        SubscriptionPlan plan =
                subscription.getSubscriptionPlan();

        return new CandidateSubscriptionResponse(
                subscription.getId(),
                plan.getPlanCode(),
                plan.getPlanName(),
                subscription.getPrice(),
                subscription.getCurrency(),
                subscription.getBillingCycle(),
                subscription.getStatus(),
                "PENDING_PAYMENT".equals(subscription.getStatus()),
                subscription.getSelectedAt(),
                subscription.getActivatedAt(),
                subscription.getExpiresAt()
        );
    }

    // Response DTO

    public record CandidateSubscriptionResponse(
            Long id,
            String planCode,
            String planName,
            BigDecimal price,
            String currency,
            String billingCycle,
            String status,
            boolean paymentRequired,
            LocalDateTime selectedAt,
            LocalDateTime activatedAt,
            LocalDateTime expiresAt
    ) {}
}