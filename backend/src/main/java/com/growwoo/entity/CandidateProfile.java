package com.growwoo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "candidate_profiles")
public class CandidateProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Basic Personal Information
    private String firstName;
    private String lastName;
    private String mobileNumber;
    private String countryCode;
    private String country;
    private LocalDate dateOfBirth;
    private String gender;

    // Address Details
    private String streetAddress;
    private String currentCity;
    private String currentState;
    private String postalCode;

    // Professional Links
    private String linkedinUrl;
    private String githubUrl;
    private String portfolioUrl;

    // Overall Experience Selection
    private String experienceType;

    // Overall Project Selection
    private Boolean hasProjects;

    // Registration Completion
    private Boolean registrationCompleted = false;

    private LocalDateTime registrationCompletedAt;

    // Specialist Preference
    private Boolean specialistRequested;

    public CandidateProfile() {
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCurrentCity() {
        return currentCity;
    }

    public void setCurrentCity(String currentCity) {
        this.currentCity = currentCity;
    }

    public String getCurrentState() {
        return currentState;
    }

    public void setCurrentState(String currentState) {
        this.currentState = currentState;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getPortfolioUrl() {
        return portfolioUrl;
    }

    public void setPortfolioUrl(String portfolioUrl) {
        this.portfolioUrl = portfolioUrl;
    }

    public String getExperienceType() {
        return experienceType;
    }

    public void setExperienceType(String experienceType) {
        this.experienceType = experienceType;
    }

    public Boolean getHasProjects() {
        return hasProjects;
    }

    public void setHasProjects(Boolean hasProjects) {
        this.hasProjects = hasProjects;
    }

    // Registration Completion Getters and Setters

    public Boolean getRegistrationCompleted() {
        return Boolean.TRUE.equals(registrationCompleted);
    }

    public void setRegistrationCompleted(
            Boolean registrationCompleted) {

        this.registrationCompleted =
                Boolean.TRUE.equals(registrationCompleted);
    }

    public LocalDateTime getRegistrationCompletedAt() {
        return registrationCompletedAt;
    }

    public void setRegistrationCompletedAt(
            LocalDateTime registrationCompletedAt) {

        this.registrationCompletedAt =
                registrationCompletedAt;
    }

    // Specialist Preference Getters and Setters

    public Boolean getSpecialistRequested() {
        return specialistRequested;
    }

    public void setSpecialistRequested(
            Boolean specialistRequested) {

        this.specialistRequested = specialistRequested;
    }
}