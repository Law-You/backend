package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.CompleteProfileRequest;
import com.lawyou.dashboard.model.dto.Response.ProfileResponse;

public interface ProfileService {
    ProfileResponse getProfile(String email);
    ProfileResponse getProfileById(Long userId);
    ProfileResponse completeProfile(String email, CompleteProfileRequest request);
    ProfileResponse updateProfile(String email, CompleteProfileRequest request);
}
