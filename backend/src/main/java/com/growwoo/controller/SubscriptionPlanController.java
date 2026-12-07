package com.growwoo.controller;

import com.growwoo.service.SubscriptionPlanService;
import com.growwoo.service.SubscriptionPlanService.SubscriptionPlanResponse;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/subscription/plans")
public class SubscriptionPlanController {

    private final SubscriptionPlanService subscriptionPlanService;

    public SubscriptionPlanController(
            SubscriptionPlanService subscriptionPlanService) {

        this.subscriptionPlanService = subscriptionPlanService;
    }

    @GetMapping
    public ResponseEntity<List<SubscriptionPlanResponse>> getPlans(
            Authentication authentication) {

        List<SubscriptionPlanResponse> plans =
                subscriptionPlanService.getPlans(
                        authentication.getName());

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(plans);
    }
}