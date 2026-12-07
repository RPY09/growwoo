package com.growwoo.controller;

import com.growwoo.dto.RegistrationStatusResponse;
import com.growwoo.service.RegistrationStatusService;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidate")
public class RegistrationStatusController {

    private final RegistrationStatusService registrationStatusService;

    public RegistrationStatusController(
            RegistrationStatusService registrationStatusService) {

        this.registrationStatusService =
                registrationStatusService;
    }

    // ==========================================
    // GET REGISTRATION PROGRESS
    // ==========================================

    @GetMapping("/registration-status")
    public ResponseEntity<RegistrationStatusResponse>
            getRegistrationStatus(Authentication authentication) {

        RegistrationStatusResponse response =
                registrationStatusService.getRegistrationStatus(
                        authentication.getName());

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }
}