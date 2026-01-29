package com.lawyou.dashboard.model.dto.Response;

import lombok.*;

import java.util.List;
import java.util.Map;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AuthResponse {
    private Map<String, String> authMetaData;
    private List<String> rolesList;
    private List<String> permissionList;
    private String userName;
    
    // Enhanced user details
    private Long userId;
    private String email;
    private String phoneNumber;
    private String city;
    private Boolean isProfileComplete;
}
