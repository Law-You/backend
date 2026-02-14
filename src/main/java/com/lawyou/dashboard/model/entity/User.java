package com.lawyou.dashboard.model.entity;

import com.lawyou.dashboard.model.enums.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "lawyou_users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    // Location fields (nullable for flexibility)
    private String city;
    private String state;
    private String country;
    private String address;
    private String zipCode;

    // Lawyer specific fields
    private String barNumber;
    private String specialization;
    private Integer yearsOfExperience;
    private Boolean isVerified = false;
    private Double rating;
    private Integer totalCases;

    // Student specific fields
    private String university;
    private String course;
    private String yearOfStudy;
    private String expectedGraduation;
    
    // Common profile fields
    private String bio;
    private String profilePicture;
    private String linkedinUrl;
    
    // Sub-role for granular permissions (optional)
    private String subRole;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

