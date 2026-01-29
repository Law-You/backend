package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.UserRole;
import com.lawyou.dashboard.model.dto.Request.UserRequestDto;
import com.lawyou.dashboard.model.dto.Response.ChangePasswordResponse;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import com.lawyou.dashboard.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final LawyouUserRepository lawyouUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserRequestDto createNewUser(UserRequestDto userRequestDto) {
        if (userRequestDto == null)
            throw new ResponseException("Invalid user request");

        String email = userRequestDto.getEmail();
        if (email == null || email.trim().isEmpty())
            throw new ResponseException("Invalid email");

        Optional<User> userDetails = lawyouUserRepository.findByEmail(email);
        userDetails.ifPresent(user -> {
            throw new ResponseException("User already exists");
        });

        // Create user with CLIENT role by default (can be changed based on request)
        User user = new User();
        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName(userRequestDto.getLastName());
        user.setEmail(userRequestDto.getEmail());
        user.setPhoneNumber(userRequestDto.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        user.setRole(UserRole.CLIENT); // Default role
        user.setIsActive(true);
        
        // Set employee ID if provided
        if (userRequestDto.getEmployeeId() != null) {
            user.setEmployeeId(userRequestDto.getEmployeeId());
        }

        User savedUser = lawyouUserRepository.save(user);
        userRequestDto.setId(savedUser.getId());

        return userRequestDto;
    }

    @Override
    public ChangePasswordResponse changePassword(UserRequestDto userRequestDto) {
        if (userRequestDto == null || userRequestDto.getEmail() == null)
            throw new ResponseException("Invalid request");

        User user = lawyouUserRepository.findByEmail(userRequestDto.getEmail())
                .orElseThrow(() -> new ResponseException("User not found"));

        // Verify old password if provided
        if (userRequestDto.getPassword() != null) {
            if (!passwordEncoder.matches(userRequestDto.getPassword(), user.getPassword())) {
                throw new ResponseException("Current password is incorrect");
            }
        }

        // Update to new password
        user.setPassword(passwordEncoder.encode(userRequestDto.getNewPassword()));
        lawyouUserRepository.save(user);

        return ChangePasswordResponse.builder()
                .email(user.getEmail())
                .newPassword("Password changed successfully")
                .build();
    }
}
