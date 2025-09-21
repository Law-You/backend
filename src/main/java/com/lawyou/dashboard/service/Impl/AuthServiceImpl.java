package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.config.securityConfig.util.JwtUtil;
import com.lawyou.dashboard.enums.Services;
import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.dao.UserRolesDao;
import com.lawyou.dashboard.model.dao.Users;
import com.lawyou.dashboard.model.dto.Request.AuthRequest;
import com.lawyou.dashboard.model.dto.Response.AuthResponse;
import com.lawyou.dashboard.repository.RolesRepository;
import com.lawyou.dashboard.repository.UserRepository;
import com.lawyou.dashboard.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final RolesRepository rolesRepository;

    @Override
    public AuthResponse validateLogin(AuthRequest authRequest) {
        String email = authRequest.getEmail();

        Authentication auth;
        try {
            auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, authRequest.getPassword())
            );
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }

        User userDetails = (User) auth.getPrincipal();

        List<String> roleNames = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        Users users = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseException("User not found"));

//        List<UserRolesDao> userRolesDaoList = rolesRepository.findAllRolesByIdsAndService(users.getRoleIds(), Services.LAWYOUWEB.name());
//
//        List<Long> permisionList = userRolesDaoList.stream()
//                .map(UserRolesDao::getPermissions)
//                .filter(Objects::nonNull)
//                .flatMap(List::stream)
//                .collect(Collectors.toList());

        List<String> userPermissionsList = null;

        String jwtToken = jwtUtil.generateToken(authRequest.getEmail(), roleNames);

        return AuthResponse.builder()
                .authMetaData(Map.of("jwtToken", jwtToken))
                .rolesList(roleNames)
                .permissionList(userPermissionsList)
                .userName(users.getFirstName())
                .build();
    }
}
