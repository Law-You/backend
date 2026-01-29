package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.config.securityConfig.util.JwtUtil;
import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.dto.Request.*;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;
import com.lawyou.dashboard.model.dto.Response.SignupResponse;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.UserRole;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import com.lawyou.dashboard.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final LawyouUserRepository lawyouUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse validateLogin(AuthRequest authRequest) {
        String email = authRequest.getEmail();

        Authentication auth;
        try {
            auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, authRequest.getPassword())
            );
        } catch (Exception e) {
            throw new ResponseException("Invalid email or password");
        }

        org.springframework.security.core.userdetails.User userDetails = 
            (org.springframework.security.core.userdetails.User) auth.getPrincipal();

        List<String> roleNames = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        User user = lawyouUserRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseException("User not found"));

        if (!user.getIsActive()) {
            throw new ResponseException("Account is deactivated");
        }

        // Permissions can be added later based on role
        List<String> userPermissionsList = null;

        String jwtToken = jwtUtil.generateToken(authRequest.getEmail(), roleNames);

        // Check if profile is complete
        boolean isProfileComplete = checkProfileComplete(user);

        return AuthResponse.builder()
                .authMetaData(Map.of("jwtToken", jwtToken))
                .rolesList(List.of(user.getRole().name()))
                .permissionList(userPermissionsList)
                .userName(user.getFirstName() + " " + user.getLastName())
                .userId(user.getId())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .city(user.getCity())
                .isProfileComplete(isProfileComplete)
                .build();
    }

    private boolean checkProfileComplete(User user) {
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

    @Override
    public SignupResponse signup(SignupRequest signupRequest) {
        // Validate email doesn't exist
        if (lawyouUserRepository.existsByEmail(signupRequest.getEmail())) {
            throw new ResponseException("Email already registered");
        }

        // Validate and convert role
        UserRole userRole;
        try {
            userRole = UserRole.valueOf(signupRequest.getRole().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseException("Invalid role. Must be one of: CLIENT, LAWYER, STUDENT, EMPLOYEE, ADMIN");
        }

        // Create user
        User user = new User();
        user.setFirstName(signupRequest.getFirstName());
        user.setLastName(signupRequest.getLastName());
        user.setEmail(signupRequest.getEmail().toLowerCase());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setPhoneNumber(signupRequest.getPhoneNumber());
        user.setRole(userRole);
        user.setCity(signupRequest.getCity());
        user.setState(signupRequest.getState());
        user.setCountry(signupRequest.getCountry());
        user.setAddress(signupRequest.getAddress());
        user.setZipCode(signupRequest.getZipCode());
        user.setIsActive(true);

        // Role-specific fields
        if (userRole == UserRole.LAWYER) {
            if (signupRequest.getBarNumber() == null || signupRequest.getSpecialization() == null) {
                throw new ResponseException("Bar number and specialization are required for lawyers");
            }
            user.setBarNumber(signupRequest.getBarNumber());
            user.setSpecialization(signupRequest.getSpecialization());
            user.setIsVerified(false); // Lawyers need verification
            user.setRating(0.0);
            user.setTotalCases(0);
        } else if (userRole == UserRole.STUDENT) {
            if (signupRequest.getUniversity() == null || signupRequest.getCourse() == null) {
                throw new ResponseException("University and course are required for students");
            }
            user.setUniversity(signupRequest.getUniversity());
            user.setCourse(signupRequest.getCourse());
        } else if (userRole == UserRole.EMPLOYEE) {
            user.setEmployeeId("EMP" + System.currentTimeMillis());
            user.setDepartment(signupRequest.getDepartment());
            user.setDesignation(signupRequest.getDesignation());
        }

        User savedUser = lawyouUserRepository.save(user);

        return SignupResponse.builder()
                .userId(savedUser.getId())
                .email(savedUser.getEmail())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .role(savedUser.getRole())
                .message("Account created successfully")
                .isVerified(savedUser.getIsVerified())
                .build();
    }

    @Override
    public SignupResponse signupClient(ClientSignupRequest request) {
        // Validate email doesn't exist
        if (lawyouUserRepository.existsByEmail(request.getEmail())) {
            throw new ResponseException("Email already registered");
        }

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(UserRole.CLIENT);
        user.setIsActive(true);

        User savedUser = lawyouUserRepository.save(user);

        return SignupResponse.builder()
                .userId(savedUser.getId())
                .email(savedUser.getEmail())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .role(savedUser.getRole())
                .message("Client account created successfully")
                .build();
    }

    @Override
    public SignupResponse signupLawyer(LawyerSignupRequest request) {
        // Validate email doesn't exist
        if (lawyouUserRepository.existsByEmail(request.getEmail())) {
            throw new ResponseException("Email already registered");
        }

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(UserRole.LAWYER);
        
        // Lawyer specific - just bare minimum
        user.setBarNumber(request.getBarNumber());
        user.setSpecialization(request.getSpecialization());
        user.setIsVerified(false); // Needs admin verification
        user.setRating(0.0);
        user.setTotalCases(0);
        user.setIsActive(true);

        User savedUser = lawyouUserRepository.save(user);

        return SignupResponse.builder()
                .userId(savedUser.getId())
                .email(savedUser.getEmail())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .role(savedUser.getRole())
                .message("Lawyer account created successfully. Complete your profile to get verified.")
                .isVerified(false)
                .build();
    }

    @Override
    public SignupResponse signupStudent(StudentSignupRequest request) {
        // Validate email doesn't exist
        if (lawyouUserRepository.existsByEmail(request.getEmail())) {
            throw new ResponseException("Email already registered");
        }

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(UserRole.STUDENT);
        
        // Student specific
        user.setUniversity(request.getUniversity());
        user.setCourse(request.getCourse());
        user.setIsActive(true);

        User savedUser = lawyouUserRepository.save(user);

        return SignupResponse.builder()
                .userId(savedUser.getId())
                .email(savedUser.getEmail())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .role(savedUser.getRole())
                .message("Student account created successfully")
                .build();
    }
}
