package com.lawyou.dashboard.model.dto.Response;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ChangePasswordResponse {
    private String email;
    private String newPassword;
}
