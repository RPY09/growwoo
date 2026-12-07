package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.SubscriptionPlan;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.SubscriptionPlanRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Arrays;
import java.util.Comparator;

@Service
public class SubscriptionPlanService {

    private final SubscriptionPlanRepository planRepository;
    private final UserRepository userRepository;
    private final CandidateProfileRepository profileRepository;

    public SubscriptionPlanService(
            SubscriptionPlanRepository planRepository,
            UserRepository userRepository,
            CandidateProfileRepository profileRepository) {

        this.planRepository = planRepository;
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    @Transactional(readOnly = true)
    public List<SubscriptionPlanResponse> getPlans(String email) {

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

        String currency = resolveCurrency(profile.getCountry());

        return planRepository
                .findByActiveTrueOrderByIndiaPriceAsc()
                .stream()
                .map(plan -> mapToResponse(plan, currency))
                .sorted(Comparator.comparing(
                        SubscriptionPlanResponse::price))
                .toList();
    }

    public String resolveCurrency(String country) {

        if (country == null || country.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Please select your country first");
        }

        String normalizedCountry =
                country.trim().toUpperCase(Locale.ROOT);

        return switch (normalizedCountry) {

            case "INDIA", "IN" -> "INR";

            case "UNITED STATES",
                 "UNITED STATES OF AMERICA",
                 "USA",
                 "US" -> "USD";

            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unsupported country");
        };
    }

    public BigDecimal resolvePrice(
            SubscriptionPlan plan,
            String currency) {

        return switch (currency) {

            case "INR" -> plan.getIndiaPrice();

            case "USD" -> plan.getUsaPrice();

            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unsupported currency");
        };
    }

    private SubscriptionPlanResponse mapToResponse(
            SubscriptionPlan plan,
            String currency) {

        List<String> features =
                plan.getDescription() == null
                        ? List.of()
                        : Arrays.stream(
                                plan.getDescription().split(","))
                                .map(String::trim)
                                .filter(feature -> !feature.isBlank())
                                .toList();

        return new SubscriptionPlanResponse(
                plan.getId(),
                plan.getPlanCode(),
                plan.getPlanName(),
                resolvePrice(plan, currency),
                currency,
                plan.getBillingCycle(),
                plan.getRecommended(),
                features
        );
    }

    public record SubscriptionPlanResponse(
            Long id,
            String planCode,
            String planName,
            BigDecimal price,
            String currency,
            String billingCycle,
            Boolean recommended,
            List<String> features
    ) {}
}