package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.enums.Services;
import com.lawyou.dashboard.enums.UserType;
import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.dao.Users;
import com.lawyou.dashboard.model.dto.Request.UserRequestDto;
import com.lawyou.dashboard.model.dto.Response.ChangePasswordResponse;
import com.lawyou.dashboard.repository.RolesRepository;
import com.lawyou.dashboard.repository.UserRepository;
import com.lawyou.dashboard.service.UserService;
import com.lawyou.dashboard.utils.PropertyUtils;
import lombok.RequiredArgsConstructor;
import org.joda.time.DateTime;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;
    private final PropertyUtils propertyUtils;

    @Override
    public UserRequestDto createNewUser(UserRequestDto userRequestDto) {
        if (userRequestDto == null)
            throw new ResponseException("Invalid user request");

        String email = userRequestDto.getEmail();
        if (email == null || email.trim().isEmpty())
            throw new ResponseException("Invalid email");

        Optional<Users> userDetails = userRepository.findByEmail(email);
        userDetails.ifPresent(user -> {
            throw new ResponseException("User already exists");
        });

        List<Long> nonExistingRoles = rolesRepository.nonExistingRolesByService(userRequestDto.getRoles(), Services.LAWYOUWEB.name());

        if (CollectionUtils.isEmpty(nonExistingRoles))
            throw new ResponseException(String.format("Roles does not exist: %s", nonExistingRoles));

        Users users = Users.builder()
                .employeeId(userRequestDto.getEmployeeId())
                .geoLocationId(userRequestDto.getGeoLocationId())
                .firstName(userRequestDto.getFirstName())
                .lastName(userRequestDto.getLastName())
                .email(userRequestDto.getEmail())
                .roles(userRequestDto.getRoles())
                .phoneNumber(userRequestDto.getPhoneNumber())
                .password(passwordEncoder.encode(userRequestDto.getPassword()))
                .createdTimestamp(DateTime.now().getMillis())
                .updatedTimestamp(DateTime.now().getMillis())
                .createdBy(UserType.ADMIN.getCode())
                .updatedBy(UserType.ADMIN.getCode())
                .applicationSource(Services.LAWYOUWEB.name())
                .build();

        userRepository.save(users);
        userRequestDto.setId(users.getId());

        return userRequestDto;
    }

    @Override
    public ChangePasswordResponse changePassword(UserRequestDto userRequestDto) {
        return null;
    }
}
