package com.growwoo.controller;

import com.growwoo.service.CandidateSubscriptionService;
import com.growwoo.service.CandidateSubscriptionService.CandidateSubscriptionResponse;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidate/subscription")
public class CandidateSubscriptionController {

    private final CandidateSubscriptionService subscriptionService;

    public CandidateSubscriptionController(
            CandidateSubscriptionService subscriptionService) {

        this.subscriptionService = subscriptionService;
    }

    // Select or update subscription plan

    @PutMapping
    public ResponseEntity<CandidateSubscriptionResponse> selectPlan(
            Authentication authentication,
            @Valid @RequestBody SubscriptionSelectionRequest request) {

        CandidateSubscriptionResponse response =
                subscriptionService.selectPlan(
                        authentication.getName(),
                        request.planCode());

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }

    // Retrieve selected subscription

    @GetMapping
    public ResponseEntity<CandidateSubscriptionResponse> getSubscription(
            Authentication authentication) {

        CandidateSubscriptionResponse response =
                subscriptionService.getSubscription(
                        authentication.getName());

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }

    // Request DTO

    public record SubscriptionSelectionRequest(

            @NotBlank(message = "Subscription plan is required")
            String planCode

    ) {}
}