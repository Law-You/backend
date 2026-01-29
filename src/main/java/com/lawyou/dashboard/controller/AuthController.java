package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.*;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.SignupResponse;
import com.lawyou.dashboard.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    /**
     * Login endpoint - works for all user types
     * POST /api/v1/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<BaseResponse<AuthResponse>> login(
            HttpServletRequest request, 
            @Valid @RequestBody AuthRequest authRequest) {
        try {
            AuthResponse response = authService.validateLogin(authRequest);
            return ResponseEntity.ok(
                new BaseResponse<>("SUCCESS", 200, "Login successful", response)
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new BaseResponse<>("ERROR", 401, e.getMessage(), null));
        }
    }

    /**
     * Generic signup - accepts any role
     * POST /api/v1/auth/signup
     */
    @PostMapping("/signup")
    public ResponseEntity<BaseResponse<SignupResponse>> signup(
            @Valid @RequestBody SignupRequest signupRequest) {
        try {
            SignupResponse response = authService.signup(signupRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BaseResponse<>("SUCCESS", 201, "Account created successfully", response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Client signup - simplified for clients
     * POST /api/v1/auth/signup/client
     */
    @PostMapping("/signup/client")
    public ResponseEntity<BaseResponse<SignupResponse>> signupClient(
            @Valid @RequestBody ClientSignupRequest request) {
        try {
            SignupResponse response = authService.signupClient(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BaseResponse<>("SUCCESS", 201, "Client account created successfully", response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Lawyer signup - includes bar number and specialization
     * POST /api/v1/auth/signup/lawyer
     */
    @PostMapping("/signup/lawyer")
    public ResponseEntity<BaseResponse<SignupResponse>> signupLawyer(
            @Valid @RequestBody LawyerSignupRequest request) {
        try {
            SignupResponse response = authService.signupLawyer(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BaseResponse<>("SUCCESS", 201, "Lawyer account created. Awaiting verification.", response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Student signup - includes university and course
     * POST /api/v1/auth/signup/student
     */
    @PostMapping("/signup/student")
    public ResponseEntity<BaseResponse<SignupResponse>> signupStudent(
            @Valid @RequestBody StudentSignupRequest request) {
        try {
            SignupResponse response = authService.signupStudent(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BaseResponse<>("SUCCESS", 201, "Student account created successfully", response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }
} 