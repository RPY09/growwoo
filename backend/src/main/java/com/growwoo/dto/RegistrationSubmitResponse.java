package com.growwoo.dto;

import java.time.LocalDateTime;
import java.util.List;

public record RegistrationSubmitResponse(

        String message,

        boolean registrationCompleted,

        LocalDateTime registrationCompletedAt,

        int completionPercentage,

        String planCode,

        String subscriptionStatus,

        boolean paymentRequired,

        List<String> pendingSections

) {}