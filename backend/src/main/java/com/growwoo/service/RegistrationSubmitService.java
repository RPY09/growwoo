package com.growwoo.service;

import com.growwoo.dto.RegistrationStatusResponse;
import com.growwoo.dto.RegistrationSubmitResponse;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.CandidateSubscription;
import com.growwoo.entity.SubscriptionPlan;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.CandidateSubscriptionRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationSubmitService {

    private final UserRepository userRepository;

    private final CandidateProfileRepository profileRepository;

    private final CandidateSubscriptionRepository subscriptionRepository;

    private final RegistrationStatusService registrationStatusService;

    private final SubscriptionPlanService subscriptionPlanService;

    public RegistrationSubmitService(
            UserRepository userRepository,
            CandidateProfileRepository profileRepository,
            CandidateSubscriptionRepository subscriptionRepository,
            RegistrationStatusService registrationStatusService,
            SubscriptionPlanService subscriptionPlanService) {

        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.registrationStatusService = registrationStatusService;
        this.subscriptionPlanService = subscriptionPlanService;
    }

    @Transactional
    public RegistrationSubmitResponse submitRegistration(
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        CandidateProfile profile = profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Candidate profile not found"));

        RegistrationStatusResponse registrationStatus =
                registrationStatusService
                        .getRegistrationStatus(email);

        // Handle repeated registration submission

        if (Boolean.TRUE.equals(
                profile.getRegistrationCompleted())) {

            CandidateSubscription subscription =
                    getSubscription(profile.getId());

            return buildResponse(
                    "Registration already completed",
                    profile,
                    subscription,
                    registrationStatus
            );
        }

        // Validate all mandatory profile sections

        if (!registrationStatus.profileComplete()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Incomplete registration. Pending sections: "
                            + String.join(
                                    ", ",
                                    registrationStatus.pendingSections())
            );
        }

        // Validate specialist preference

        if (profile.getSpecialistRequested() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Please select your specialist preference");
        }

        // Validate subscription selection

        CandidateSubscription subscription =
                getSubscription(profile.getId());

        SubscriptionPlan plan =
                subscription.getSubscriptionPlan();

        if (!Boolean.TRUE.equals(plan.getActive())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Selected subscription plan is no longer available");
        }

        // Validate country-based pricing

        String expectedCurrency =
                subscriptionPlanService.resolveCurrency(
                        profile.getCountry());

        BigDecimal expectedPrice =
                subscriptionPlanService.resolvePrice(
                        plan,
                        expectedCurrency);

        if (expectedPrice == null
                || expectedPrice.signum() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Invalid subscription pricing");
        }

        if (!expectedCurrency.equals(subscription.getCurrency())
                || subscription.getPrice() == null
                || expectedPrice.compareTo(subscription.getPrice()) != 0
                || !plan.getBillingCycle()
                        .equals(subscription.getBillingCycle())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Subscription details have changed. "
                            + "Please select your plan again");
        }

        // Validate subscription status

        boolean freePlan =
                "STARTER".equals(plan.getPlanCode())
                        && expectedPrice.compareTo(
                                BigDecimal.ZERO) == 0;

        if (freePlan) {

            if (!"ACTIVE".equals(subscription.getStatus())) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Starter subscription is not active");
            }

        } else {

            if (!"PENDING_PAYMENT".equals(
                    subscription.getStatus())) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Invalid paid subscription status");
            }
        }

        // Complete candidate registration

        profile.setRegistrationCompleted(true);

        profile.setRegistrationCompletedAt(
                LocalDateTime.now());

        profileRepository.save(profile);

        return buildResponse(
                "Registration completed successfully",
                profile,
                subscription,
                registrationStatus
        );
    }

    // Retrieve candidate subscription

    private CandidateSubscription getSubscription(
            Long profileId) {

        return subscriptionRepository
                .findByCandidateProfileId(profileId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.BAD_REQUEST,
                                "Please select a subscription plan"));
    }

    // Build final registration response

    private RegistrationSubmitResponse buildResponse(
            String message,
            CandidateProfile profile,
            CandidateSubscription subscription,
            RegistrationStatusResponse registrationStatus) {

        return new RegistrationSubmitResponse(
                message,
                Boolean.TRUE.equals(
                        profile.getRegistrationCompleted()),
                profile.getRegistrationCompletedAt(),
                registrationStatus.completionPercentage(),
                subscription.getSubscriptionPlan().getPlanCode(),
                subscription.getStatus(),
                "PENDING_PAYMENT".equals(
                        subscription.getStatus()),
                List.copyOf(
                        registrationStatus.pendingSections())
        );
    }
}