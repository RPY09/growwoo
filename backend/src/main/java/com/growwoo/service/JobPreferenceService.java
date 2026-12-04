package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.JobPreference;
import com.growwoo.entity.User;

import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.JobPreferenceRepository;
import com.growwoo.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.Arrays;

@Service
public class JobPreferenceService {

    private final JobPreferenceRepository preferenceRepository;
    private final CandidateProfileRepository profileRepository;
    private final UserRepository userRepository;

    private static final Set<String> VALID_WORK_MODES =
            Set.of(
                    "Remote",
                    "Hybrid",
                    "On-site",
                    "No preference"
            );

    private static final Set<String> VALID_EMPLOYMENT_TYPES =
            Set.of(
                    "Full-time",
                    "Internship",
                    "Contract",
                    "Apprenticeship"
            );

    private static final Set<String> VALID_AVAILABILITY =
            Set.of(
                    "Immediately",
                    "Within 15 days",
                    "Within 30 days",
                    "Within 60 days",
                    "After graduation",
                    "Select a date"
            );

    public JobPreferenceService(
            JobPreferenceRepository preferenceRepository,
            CandidateProfileRepository profileRepository,
            UserRepository userRepository) {

        this.preferenceRepository = preferenceRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    // ==========================================
    // SAVE OR UPDATE JOB PREFERENCES
    // ==========================================

    @Transactional
    public JobPreference savePreferences(
            String email,
            JobPreference preferenceData) {

        CandidateProfile profile =
                getCandidateProfile(email);

        String jobRoles =
                preferenceData.getPreferredJobRoles();

        if (jobRoles == null || jobRoles.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Target job roles are required");
        }

        List<String> locations =
                normalizeList(preferenceData.getLocations());

        List<String> workModes =
                normalizeList(preferenceData.getWorkModes());

        List<String> employmentTypes =
                normalizeList(
                        preferenceData.getEmploymentTypes());

        // Validate preferred work arrangements

        for (String workMode : workModes) {

            if (!VALID_WORK_MODES.contains(workMode)) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid work arrangement: " + workMode);
            }
        }

        // No preference cannot be combined with other modes

        if (workModes.contains("No preference")
                && workModes.size() > 1) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No preference cannot be combined "
                            + "with other work arrangements");
        }

        // Validate employment types

        for (String employmentType : employmentTypes) {

            if (!VALID_EMPLOYMENT_TYPES.contains(
                    employmentType)) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid employment type: "
                                + employmentType);
            }
        }

        // Validate availability

        String availability = normalizeOptionalValue(
                preferenceData.getAvailability());

        if (availability != null
                && !VALID_AVAILABILITY.contains(availability)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid availability option");
        }

        LocalDate availableStartDate =
                preferenceData.getAvailableStartDate();

        // Validate custom start date

        if ("Select a date".equals(availability)) {

            if (availableStartDate == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Available start date is required");
            }

            if (availableStartDate.isBefore(LocalDate.now())) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Available start date cannot be in the past");
            }

        } else {

            availableStartDate = null;
        }

        // Find existing record or create a new record

        JobPreference preference = preferenceRepository
                .findByCandidateProfileId(profile.getId())
                .orElseGet(JobPreference::new);

        preference.setCandidateProfile(profile);

        // Target Job Roles

        preference.setPreferredJobRoles(jobRoles.trim());

        // Multiple Preferred Locations

        preference.setLocations(locations);

        // Multiple Work Arrangements

        preference.setWorkModes(workModes);

        // Multiple Employment Types

        preference.setEmploymentTypes(employmentTypes);

        // Salary Expectations

        preference.setSalaryExpectations(
                normalizeOptionalValue(
                        preferenceData.getSalaryExpectations()));

        // Availability

        preference.setAvailability(availability);

        // Custom Start Date

        preference.setAvailableStartDate(availableStartDate);

        // Synchronize legacy text fields

        preference.setPreferredLocations(
                String.join(", ", locations));

        preference.setPreferredWorkModes(
                String.join(", ", workModes));

        preference.setPreferredEmploymentTypes(
                String.join(", ", employmentTypes));

        // Existing targetIndustries is preserved

        return preferenceRepository.save(preference);
    }

    // ==========================================
    // RETRIEVE JOB PREFERENCES
    // ==========================================

    @Transactional(readOnly = true)
    public JobPreference getPreferences(String email) {

        CandidateProfile profile =
                getCandidateProfile(email);

        JobPreference preference = preferenceRepository
                .findByCandidateProfileId(profile.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Job preferences not found"));

        // Create a detached response object

        JobPreference result = new JobPreference();

        result.setPreferredJobRoles(
                preference.getPreferredJobRoles());

        result.setTargetIndustries(
                preference.getTargetIndustries());

        result.setPreferredLocations(
                preference.getPreferredLocations());

        result.setPreferredWorkModes(
                preference.getPreferredWorkModes());

        result.setPreferredEmploymentTypes(
                preference.getPreferredEmploymentTypes());

        result.setSalaryExpectations(
                preference.getSalaryExpectations());

        result.setAvailability(
                preference.getAvailability());

        result.setAvailableStartDate(
                preference.getAvailableStartDate());

        // Support previously saved legacy preferences

        result.setLocations(
                resolveList(
                        preference.getLocations(),
                        preference.getPreferredLocations()));

        result.setWorkModes(
                resolveList(
                        preference.getWorkModes(),
                        preference.getPreferredWorkModes()));

        result.setEmploymentTypes(
                resolveList(
                        preference.getEmploymentTypes(),
                        preference.getPreferredEmploymentTypes()));

        return result;
    }

    // ==========================================
    // RESOLVE STRUCTURED OR LEGACY LIST
    // ==========================================

    private List<String> resolveList(
            List<String> structuredValues,
            String legacyValues) {

        if (structuredValues != null
                && !structuredValues.isEmpty()) {

            return new ArrayList<>(structuredValues);
        }

        if (legacyValues == null || legacyValues.isBlank()) {

            return new ArrayList<>();
        }

        return normalizeList(
                Arrays.asList(legacyValues.split(",")));
    }

    // ==========================================
    // NORMALIZE LIST AND REMOVE DUPLICATES
    // ==========================================

    private List<String> normalizeList(List<String> values) {

        List<String> result = new ArrayList<>();

        if (values == null) {
            return result;
        }

        for (String value : values) {

            if (value == null || value.isBlank()) {
                continue;
            }

            String trimmedValue = value.trim();

            if (trimmedValue.length() > 255) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Preference value is too long");
            }

            boolean exists = result.stream()
                    .anyMatch(existing ->
                            existing.equalsIgnoreCase(
                                    trimmedValue));

            if (!exists) {
                result.add(trimmedValue);
            }
        }

        return result;
    }

    // ==========================================
    // NORMALIZE OPTIONAL TEXT
    // ==========================================

    private String normalizeOptionalValue(String value) {

        return value == null || value.isBlank()
                ? null
                : value.trim();
    }

    // ==========================================
    // RETRIEVE CANDIDATE PROFILE
    // ==========================================

    private CandidateProfile getCandidateProfile(
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"));

        return profileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Candidate profile not found"));
    }
}