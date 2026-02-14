package com.lawyou.dashboard.model.dto.Response;

import com.lawyou.dashboard.model.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponse {
    private Long userId;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private UserRole role;
    
    // Location
    private String city;
    private String state;
    private String country;
    private String address;
    private String zipCode;
    
    // Lawyer specific
    private String barNumber;
    private String specialization;
    private Integer yearsOfExperience;
    private Boolean isVerified;
    private Double rating;
    private Integer totalCases;
    
    // Student specific
    private String university;
    private String course;
    private String yearOfStudy;
    private String expectedGraduation;
    
    // Common profile
    private String bio;
    private String profilePicture;
    private String linkedinUrl;
    
    // Status
    private Boolean isActive;
    private Boolean isProfileComplete;
}
