package com.lawyou.dashboard.model.dto.Response;

import com.lawyou.dashboard.model.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignupResponse {
    private Long userId;
    private String email;
    private String firstName;
    private String lastName;
    private UserRole role;
    private String message;
    private Boolean isVerified; // For lawyers
}
