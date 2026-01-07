package com.lawyou.dashboard.model.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LawyerProfileResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String city;
    private String state;
    private String country;
    private String address;
    private String barNumber;
    private String specialization;
    private Boolean isVerified;
    private Double rating;
    private Integer totalCases;
    private Boolean isActive;
    private String fullName;
    private String location; // city, state, country formatted
}

