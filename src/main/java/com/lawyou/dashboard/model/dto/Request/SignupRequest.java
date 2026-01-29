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
    
    // Required for all users
    @NotBlank(message = "First name is required")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$",
            message = "Password must be at least 8 characters with uppercase, lowercase, number and special character")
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
    
    // Student specific fields
    private String university;
    private String course;
    
    // Employee specific fields
    private String department;
    private String designation;
}
