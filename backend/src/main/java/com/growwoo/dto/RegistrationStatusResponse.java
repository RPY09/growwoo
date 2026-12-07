package com.growwoo.dto;

import java.time.LocalDateTime;
import java.util.List;

public record RegistrationStatusResponse(

        String country,
        int totalRequiredSections,
        int completedRequiredSections,
        int completionPercentage,
        boolean profileComplete,
        boolean registrationCompleted,
        LocalDateTime registrationCompletedAt,
        List<String> completedSections,
        List<String> pendingSections,
        List<SectionStatus> sections

) {

    public record SectionStatus(

            String sectionKey,
            String sectionName,
            boolean required,
            boolean applicable,
            boolean completed,
            List<String> missingFields

    ) {}
}