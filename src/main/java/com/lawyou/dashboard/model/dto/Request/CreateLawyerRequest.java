package com.lawyou.dashboard.model.dto.Request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateLawyerRequest {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String city;
    private String state;
    private String country;
    private String address;
    private String zipCode;
    
    // Lawyer specific fields
    private String barNumber;
    private String specialization;
    private Boolean isVerified;
    private Double rating;
    private Integer totalCases;
}
