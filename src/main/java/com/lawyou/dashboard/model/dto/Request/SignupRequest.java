package com.lawyou.dashboard.model.dto.Request;

import com.lawyou.dashboard.model.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignupRequest {
    
    // Name fields (flexible - can use either name OR firstName+lastName)
    private String name; // Single name field (will be split into firstName/lastName)
    private String firstName; // Or use separate fields
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    
    @NotBlank(message = "Password is required")
    private String password;
    
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    
    @NotBlank(message = "User role is required")
    private String role; // Will be converted to UserRole enum
    
    // Location fields (optional)
    private String city;
    private String state;
    private String country;
    private String address;
    private String zipCode;
    
    // Lawyer specific fields
    private String barNumber;
    private String specialization;
    private Integer yearsOfExperience;
    
    // Student specific fields
    private String university;
    private String course;
    
    // Employee specific fields
    private String department;
    private String designation;
}
