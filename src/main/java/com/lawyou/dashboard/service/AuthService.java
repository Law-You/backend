package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.*;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;
import com.lawyou.dashboard.model.dto.Response.SignupResponse;

public interface AuthService {
    AuthResponse validateLogin(AuthRequest authRequest);
    SignupResponse signup(SignupRequest signupRequest);
    SignupResponse signupClient(ClientSignupRequest request);
    SignupResponse signupLawyer(LawyerSignupRequest request);
    SignupResponse signupStudent(StudentSignupRequest request);
}
