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
    
    // Lawyer additional fields (if lawyer)
    private String additionalSpecializations;
    private String licenseDocument; // URL or path after upload
    
    // Student additional fields (if student)
    private String yearOfStudy;
    private String expectedGraduation;
    
    // Employee additional fields (if employee)
    private String department;
    private String designation;
    private String joiningDate;
    
    // Common profile fields
    private String profilePicture; // URL or path after upload
    private String bio;
    private String linkedinUrl;
}
