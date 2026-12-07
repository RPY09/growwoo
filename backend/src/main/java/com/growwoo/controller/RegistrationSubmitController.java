package com.growwoo.controller;

import com.growwoo.dto.RegistrationSubmitResponse;
import com.growwoo.service.RegistrationSubmitService;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidate/submit")
public class RegistrationSubmitController {

    private final RegistrationSubmitService registrationSubmitService;

    public RegistrationSubmitController(
            RegistrationSubmitService registrationSubmitService) {

        this.registrationSubmitService =
                registrationSubmitService;
    }

    @PostMapping
    public ResponseEntity<RegistrationSubmitResponse> submitRegistration(
            Authentication authentication) {

        RegistrationSubmitResponse response =
                registrationSubmitService.submitRegistration(
                        authentication.getName());

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }
}