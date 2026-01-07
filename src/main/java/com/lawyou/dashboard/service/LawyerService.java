package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Response.LawyerProfileResponse;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.UserRole;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LawyerService {

    @Autowired
    private LawyouUserRepository userRepository;

    public List<LawyerProfileResponse> getAllLawyers() {
        List<User> lawyers = userRepository.findByRoleAndIsActiveTrue(UserRole.LAWYER);
        return lawyers.stream()
                .map(this::convertToLawyerProfile)
                .collect(Collectors.toList());
    }

    public List<LawyerProfileResponse> getVerifiedLawyers() {
        List<User> lawyers = userRepository.findByRoleAndIsVerifiedTrueAndIsActiveTrue(UserRole.LAWYER);
        return lawyers.stream()
                .map(this::convertToLawyerProfile)
                .collect(Collectors.toList());
    }

    public List<LawyerProfileResponse> getLawyersByCity(String city) {
        List<User> lawyers = userRepository.findByRoleAndCityAndIsActiveTrue(UserRole.LAWYER, city);
        return lawyers.stream()
                .map(this::convertToLawyerProfile)
                .collect(Collectors.toList());
    }

    public List<LawyerProfileResponse> getLawyersByCityAndState(String city, String state) {
        List<User> lawyers = userRepository.findByRoleAndCityAndStateAndIsActiveTrue(UserRole.LAWYER, city, state);
        return lawyers.stream()
                .map(this::convertToLawyerProfile)
                .collect(Collectors.toList());
    }

    public List<LawyerProfileResponse> getLawyersBySpecialization(String specialization) {
        List<User> lawyers = userRepository.findByRoleAndSpecializationContainingIgnoreCaseAndIsActiveTrue(
                UserRole.LAWYER, specialization);
        return lawyers.stream()
                .map(this::convertToLawyerProfile)
                .collect(Collectors.toList());
    }

    public List<LawyerProfileResponse> searchLawyers(String city, String state, String specialization, Boolean isVerified) {
        List<User> lawyers = userRepository.searchLawyers(UserRole.LAWYER, city, state, specialization, isVerified);
        return lawyers.stream()
                .map(this::convertToLawyerProfile)
                .collect(Collectors.toList());
    }

    public LawyerProfileResponse getLawyerById(Long lawyerId) {
        User lawyer = userRepository.findById(lawyerId)
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));

        if (lawyer.getRole() != UserRole.LAWYER) {
            throw new RuntimeException("User is not a lawyer");
        }

        return convertToLawyerProfile(lawyer);
    }

    private LawyerProfileResponse convertToLawyerProfile(User lawyer) {
        String location = String.format("%s, %s, %s", lawyer.getCity(), lawyer.getState(), lawyer.getCountry());
        String fullName = lawyer.getFirstName() + " " + lawyer.getLastName();

        return LawyerProfileResponse.builder()
                .id(lawyer.getId())
                .email(lawyer.getEmail())
                .firstName(lawyer.getFirstName())
                .lastName(lawyer.getLastName())
                .phoneNumber(lawyer.getPhoneNumber())
                .city(lawyer.getCity())
                .state(lawyer.getState())
                .country(lawyer.getCountry())
                .address(lawyer.getAddress())
                .barNumber(lawyer.getBarNumber())
                .specialization(lawyer.getSpecialization())
                .isVerified(lawyer.getIsVerified())
                .rating(lawyer.getRating())
                .totalCases(lawyer.getTotalCases())
                .isActive(lawyer.getIsActive())
                .fullName(fullName)
                .location(location)
                .build();
    }
}

