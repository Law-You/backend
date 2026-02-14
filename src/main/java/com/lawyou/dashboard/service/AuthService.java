package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.AuthRequest;
import com.lawyou.dashboard.model.dto.Request.SignupRequest;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;
import com.lawyou.dashboard.model.dto.Response.SignupResponse;

public interface AuthService {
    AuthResponse validateLogin(AuthRequest authRequest);
    SignupResponse signup(SignupRequest signupRequest);
}
