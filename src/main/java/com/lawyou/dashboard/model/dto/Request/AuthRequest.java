package com.lawyou.dashboard.model.dto.Request;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
