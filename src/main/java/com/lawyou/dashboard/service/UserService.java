package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.UserRequestDto;
import com.lawyou.dashboard.model.dto.Response.ChangePasswordResponse;

public interface UserService {
    UserRequestDto createNewUser(UserRequestDto userRequestDto);

    ChangePasswordResponse changePassword(UserRequestDto userRequestDto);
}
