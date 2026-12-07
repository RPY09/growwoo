package com.growwoo.controller;

import com.growwoo.dto.CandidateReviewResponse;
import com.growwoo.service.CandidateReviewService;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidate")
public class CandidateReviewController {

    private final CandidateReviewService reviewService;

    public CandidateReviewController(
            CandidateReviewService reviewService) {

        this.reviewService = reviewService;
    }

    // ==========================================
    // RETRIEVE COMPLETE CANDIDATE PROFILE
    // ==========================================

    @GetMapping("/review")
    public ResponseEntity<CandidateReviewResponse> getReview(
            Authentication authentication) {

        CandidateReviewResponse response =
                reviewService.getReview(
                        authentication.getName()
                );

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }
}