package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.AuthRequest;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;

public interface AuthService {
    AuthResponse validateLogin(AuthRequest authRequest);
}
