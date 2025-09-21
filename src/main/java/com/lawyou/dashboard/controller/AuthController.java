package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.AuthRequest;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public BaseResponse<AuthResponse> login(HttpServletRequest request, @RequestBody AuthRequest authRequest) {
        return new BaseResponse<>("SUCCESS", 200, "SUCCESS", authService.validateLogin(authRequest));
    }


} 