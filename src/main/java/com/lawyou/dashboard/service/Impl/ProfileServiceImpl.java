package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.dto.Request.CompleteProfileRequest;
import com.lawyou.dashboard.model.dto.Response.ProfileResponse;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import com.lawyou.dashboard.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final LawyouUserRepository lawyouUserRepository;

    @Override
    public ProfileResponse getProfile(String email) {
        User user = lawyouUserRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseException("User not found"));
        
        return mapToProfileResponse(user);
    }

    @Override
    public ProfileResponse getProfileById(Long userId) {
        User user = lawyouUserRepository.findById(userId)
                .orElseThrow(() -> new ResponseException("User not found"));
        
        return mapToProfileResponse(user);
    }

    @Override
    @Transactional
    public ProfileResponse completeProfile(String email, CompleteProfileRequest request) {
        User user = lawyouUserRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseException("User not found"));
        
        // Update location details
        if (request.getCity() != null) {
            user.setCity(request.getCity());
        }
        if (request.getState() != null) {
            user.setState(request.getState());
        }
        if (request.getCountry() != null) {
            user.setCountry(request.getCountry());
        }
        if (request.getAddress() != null) {
            user.setAddress(request.getAddress());
        }
        if (request.getZipCode() != null) {
            user.setZipCode(request.getZipCode());
        }
        
        // Role-specific updates
        switch (user.getRole()) {
            case LAWYER:
                // Lawyers can add additional specializations
                if (request.getAdditionalSpecializations() != null) {
                    String currentSpec = user.getSpecialization();
                    user.setSpecialization(currentSpec + ", " + request.getAdditionalSpecializations());
                }
                break;
                
            case EMPLOYEE:
                if (request.getDepartment() != null) {
                    user.setDepartment(request.getDepartment());
                }
                if (request.getDesignation() != null) {
                    user.setDesignation(request.getDesignation());
                }
                break;
                
            default:
                // CLIENT and STUDENT don't need special handling
                break;
        }
        
        User updatedUser = lawyouUserRepository.save(user);
        log.info("Profile completed for user: {}", email);
        
        return mapToProfileResponse(updatedUser);
    }

    @Override
    @Transactional
    public ProfileResponse updateProfile(String email, CompleteProfileRequest request) {
        // Same as completeProfile - allows partial updates
        return completeProfile(email, request);
    }

    private ProfileResponse mapToProfileResponse(User user) {
        boolean isProfileComplete = isProfileComplete(user);
        
        return ProfileResponse.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .city(user.getCity())
                .state(user.getState())
                .country(user.getCountry())
                .address(user.getAddress())
                .zipCode(user.getZipCode())
                .barNumber(user.getBarNumber())
                .specialization(user.getSpecialization())
                .isVerified(user.getIsVerified())
                .rating(user.getRating())
                .totalCases(user.getTotalCases())
                .university(user.getUniversity())
                .course(user.getCourse())
                .employeeId(user.getEmployeeId())
                .department(user.getDepartment())
                .designation(user.getDesignation())
                .isActive(user.getIsActive())
                .isProfileComplete(isProfileComplete)
                .build();
    }

    private boolean isProfileComplete(User user) {
        // Basic fields check
        if (user.getCity() == null || user.getState() == null || user.getCountry() == null) {
            return false;
        }
        
        // Role-specific checks
        switch (user.getRole()) {
            case LAWYER:
                return user.getBarNumber() != null && user.getSpecialization() != null;
            case STUDENT:
                return user.getUniversity() != null && user.getCourse() != null;
            case EMPLOYEE:
                return user.getDepartment() != null && user.getDesignation() != null;
            case CLIENT:
                return true; // Clients only need location
            default:
                return false;
        }
    }
}
