package com.lawyou.dashboard.model.dto.Request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompleteProfileRequest {
    
    // Location details
    private String city;
    private String state;
    private String country;
    private String address;
    private String zipCode;
    
    // Lawyer fields
    private String barNumber;
    private String specialization;
    private Integer yearsOfExperience;
    private String additionalSpecializations;
    
    // Student fields
    private String university;
    private String course;
    private String yearOfStudy;
    private String expectedGraduation;
    
    // Common profile fields
    private String bio;
    private String profilePicture;
    private String linkedinUrl;
}
