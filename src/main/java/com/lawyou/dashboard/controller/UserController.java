package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.UserRequestDto;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.ChangePasswordResponse;
import com.lawyou.dashboard.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @PostMapping("/add")
    public BaseResponse<UserRequestDto> createUser(HttpServletRequest request, UserRequestDto userRequestDto) {
        return new BaseResponse<>("SUCCESS", 200, "SUCCESS", userService.createNewUser(userRequestDto));
    }

    @PostMapping("/change/password")
    public BaseResponse<ChangePasswordResponse> changePassword(HttpServletRequest request, UserRequestDto userRequestDto) {
        return new BaseResponse<>("SUCCESS", 200, "SUCCESS", userService.changePassword(userRequestDto));
    }
}
