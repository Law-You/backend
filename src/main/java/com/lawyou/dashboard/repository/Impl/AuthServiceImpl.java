package com.lawyou.dashboard.repository.Impl;

import com.lawyou.dashboard.model.dto.Request.AuthRequest;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;
import com.lawyou.dashboard.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

//    private final AuthenticationM

    @Override
    public AuthResponse validateLogin(AuthRequest authRequest) {
        return null;
    }
}
