package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.CreateLawyerRequest;
import com.lawyou.dashboard.model.dto.Response.LawyerProfileResponse;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.UserRole;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LawyerService {

    @Autowired
    private LawyouUserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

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

    public LawyerProfileResponse createLawyer(CreateLawyerRequest request) {
        // Validate email doesn't exist
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Create user entity
        User lawyer = new User();
        lawyer.setEmail(request.getEmail());
        lawyer.setPassword(passwordEncoder.encode(request.getPassword()));
        lawyer.setFirstName(request.getFirstName());
        lawyer.setLastName(request.getLastName());
        lawyer.setPhoneNumber(request.getPhoneNumber());
        lawyer.setRole(UserRole.LAWYER);
        lawyer.setCity(request.getCity());
        lawyer.setState(request.getState());
        lawyer.setCountry(request.getCountry());
        lawyer.setAddress(request.getAddress());
        lawyer.setZipCode(request.getZipCode());
        
        // Lawyer specific fields
        lawyer.setBarNumber(request.getBarNumber());
        lawyer.setSpecialization(request.getSpecialization());
        lawyer.setIsVerified(request.getIsVerified() != null ? request.getIsVerified() : false);
        lawyer.setRating(request.getRating() != null ? request.getRating() : 0.0);
        lawyer.setTotalCases(request.getTotalCases() != null ? request.getTotalCases() : 0);
        lawyer.setIsActive(true);

        User savedLawyer = userRepository.save(lawyer);
        return convertToLawyerProfile(savedLawyer);
    }

    public List<LawyerProfileResponse> addDummyLawyers() {
        List<LawyerProfileResponse> addedLawyers = new ArrayList<>();

        List<CreateLawyerRequest> dummyLawyers = List.of(
                CreateLawyerRequest.builder()
                        .email("sarah.patel@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Sarah")
                        .lastName("Patel")
                        .phoneNumber("+919876543210")
                        .city("Mumbai")
                        .state("Maharashtra")
                        .country("India")
                        .address("Nariman Point, Fort")
                        .zipCode("400021")
                        .barNumber("MH/12345/2015")
                        .specialization("Corporate Law, Mergers & Acquisitions")
                        .isVerified(true)
                        .rating(4.8)
                        .totalCases(150)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("rajesh.kumar@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Rajesh")
                        .lastName("Kumar")
                        .phoneNumber("+919876543211")
                        .city("Delhi")
                        .state("Delhi")
                        .country("India")
                        .address("Connaught Place")
                        .zipCode("110001")
                        .barNumber("DL/23456/2012")
                        .specialization("Criminal Law, Civil Rights")
                        .isVerified(true)
                        .rating(4.6)
                        .totalCases(200)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("priya.sharma@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Priya")
                        .lastName("Sharma")
                        .phoneNumber("+919876543212")
                        .city("Bangalore")
                        .state("Karnataka")
                        .country("India")
                        .address("MG Road, Central Business District")
                        .zipCode("560001")
                        .barNumber("KA/34567/2016")
                        .specialization("Intellectual Property, Technology Law")
                        .isVerified(true)
                        .rating(4.9)
                        .totalCases(120)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("anil.verma@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Anil")
                        .lastName("Verma")
                        .phoneNumber("+919876543213")
                        .city("Mumbai")
                        .state("Maharashtra")
                        .country("India")
                        .address("Bandra West")
                        .zipCode("400050")
                        .barNumber("MH/45678/2010")
                        .specialization("Family Law, Divorce")
                        .isVerified(true)
                        .rating(4.5)
                        .totalCases(300)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("meera.reddy@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Meera")
                        .lastName("Reddy")
                        .phoneNumber("+919876543214")
                        .city("Hyderabad")
                        .state("Telangana")
                        .country("India")
                        .address("Banjara Hills")
                        .zipCode("500034")
                        .barNumber("TS/56789/2018")
                        .specialization("Real Estate Law, Property Disputes")
                        .isVerified(true)
                        .rating(4.7)
                        .totalCases(90)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("vikram.singh@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Vikram")
                        .lastName("Singh")
                        .phoneNumber("+919876543215")
                        .city("Pune")
                        .state("Maharashtra")
                        .country("India")
                        .address("Koregaon Park")
                        .zipCode("411001")
                        .barNumber("MH/67890/2014")
                        .specialization("Employment Law, Labor Disputes")
                        .isVerified(true)
                        .rating(4.4)
                        .totalCases(175)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("kavita.menon@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Kavita")
                        .lastName("Menon")
                        .phoneNumber("+919876543216")
                        .city("Chennai")
                        .state("Tamil Nadu")
                        .country("India")
                        .address("T Nagar")
                        .zipCode("600017")
                        .barNumber("TN/78901/2013")
                        .specialization("Tax Law, GST Compliance")
                        .isVerified(true)
                        .rating(4.8)
                        .totalCases(140)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("amit.joshi@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Amit")
                        .lastName("Joshi")
                        .phoneNumber("+919876543217")
                        .city("Bangalore")
                        .state("Karnataka")
                        .country("India")
                        .address("Indiranagar")
                        .zipCode("560038")
                        .barNumber("KA/89012/2017")
                        .specialization("Consumer Protection, Contract Law")
                        .isVerified(false)
                        .rating(4.2)
                        .totalCases(60)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("neha.kapoor@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Neha")
                        .lastName("Kapoor")
                        .phoneNumber("+919876543218")
                        .city("Delhi")
                        .state("Delhi")
                        .country("India")
                        .address("Saket")
                        .zipCode("110017")
                        .barNumber("DL/90123/2019")
                        .specialization("Immigration Law, Visa Consultation")
                        .isVerified(true)
                        .rating(4.6)
                        .totalCases(85)
                        .build(),

                CreateLawyerRequest.builder()
                        .email("suresh.nair@lawyou.com")
                        .password("Lawyer@123")
                        .firstName("Suresh")
                        .lastName("Nair")
                        .phoneNumber("+919876543219")
                        .city("Mumbai")
                        .state("Maharashtra")
                        .country("India")
                        .address("Andheri East")
                        .zipCode("400069")
                        .barNumber("MH/01234/2011")
                        .specialization("Banking Law, Financial Disputes")
                        .isVerified(true)
                        .rating(4.7)
                        .totalCases(220)
                        .build()
        );

        for (CreateLawyerRequest lawyerRequest : dummyLawyers) {
            try {
                if (!userRepository.existsByEmail(lawyerRequest.getEmail())) {
                    LawyerProfileResponse lawyer = createLawyer(lawyerRequest);
                    addedLawyers.add(lawyer);
                }
            } catch (Exception e) {
                // Skip if already exists or error
                System.out.println("Skipped: " + lawyerRequest.getEmail() + " - " + e.getMessage());
            }
        }

        return addedLawyers;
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

