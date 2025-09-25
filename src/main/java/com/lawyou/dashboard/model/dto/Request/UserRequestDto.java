package com.lawyou.dashboard.model.dto.Request;

import lombok.*;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private List<Long> roles;
    private String phoneNumber;
    private Integer geoLocationId;
    private String employeeId;
    private String newPassword;
}
