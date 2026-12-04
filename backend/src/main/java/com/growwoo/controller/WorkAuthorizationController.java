package com.growwoo.controller;

import com.growwoo.entity.WorkAuthorization;
import com.growwoo.service.WorkAuthorizationService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class WorkAuthorizationController {

    private final WorkAuthorizationService
            workAuthorizationService;

    public WorkAuthorizationController(
            WorkAuthorizationService workAuthorizationService) {

        this.workAuthorizationService =
                workAuthorizationService;
    }

    // ==========================================
    // REQUEST DTO
    // ==========================================

    public record WorkAuthorizationRequest(

            @NotBlank(message = "Visa status is required")
            @Size(max = 255)
            String visaStatus,

            @NotNull(message = "Work authorization is required")
            Boolean workAuthorized,

            LocalDate visaExpiryDate

    ) {}

    // ==========================================
    // RESPONSE DTO
    // ==========================================

    public record WorkAuthorizationResponse(

            Long id,
            String visaStatus,
            Boolean workAuthorized,
            LocalDate visaExpiryDate

    ) {}

    // ==========================================
    // SAVE OR UPDATE WORK AUTHORIZATION
    // ==========================================

    @PutMapping("/work-authorization")
    public ResponseEntity<Map<String, Object>>
    saveWorkAuthorization(

            @Valid @RequestBody
            WorkAuthorizationRequest request,

            Authentication authentication) {

        WorkAuthorization workAuthorization =
                workAuthorizationService
                        .saveWorkAuthorization(
                                authentication.getName(),
                                request.visaStatus(),
                                request.workAuthorized(),
                                request.visaExpiryDate()
                        );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Work authorization saved successfully",

                        "workAuthorization",
                        toResponse(workAuthorization)
                )
        );
    }

    // ==========================================
    // RETRIEVE WORK AUTHORIZATION
    // ==========================================

    @GetMapping("/work-authorization")
    public ResponseEntity<WorkAuthorizationResponse>
    getWorkAuthorization(
            Authentication authentication) {

        WorkAuthorization workAuthorization =
                workAuthorizationService
                        .getWorkAuthorization(
                                authentication.getName()
                        );

        return ResponseEntity.ok(
                toResponse(workAuthorization));
    }

    // ==========================================
    // CONVERT ENTITY TO RESPONSE DTO
    // ==========================================

    private WorkAuthorizationResponse toResponse(
            WorkAuthorization workAuthorization) {

        return new WorkAuthorizationResponse(

                workAuthorization.getId(),
                workAuthorization.getVisaStatus(),
                workAuthorization.getWorkAuthorized(),
                workAuthorization.getVisaExpiryDate()

        );
    }
}