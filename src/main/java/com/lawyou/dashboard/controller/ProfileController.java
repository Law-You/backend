package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.CompleteProfileRequest;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.ProfileResponse;
import com.lawyou.dashboard.service.ProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/profile")
@CrossOrigin(origins = "*")
public class ProfileController {

    private final ProfileService profileService;

    /**
     * Get current user's profile
     * GET /api/v1/profile
     */
    @GetMapping
    public ResponseEntity<BaseResponse<ProfileResponse>> getProfile(Authentication authentication) {
        try {
            String email = authentication.getName();
            ProfileResponse profile = profileService.getProfile(email);
            return ResponseEntity.ok(
                new BaseResponse<>("SUCCESS", 200, "Profile retrieved successfully", profile)
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Complete user profile with additional details
     * POST /api/v1/profile/complete
     */
    @PostMapping("/complete")
    public ResponseEntity<BaseResponse<ProfileResponse>> completeProfile(
            Authentication authentication,
            @Valid @RequestBody CompleteProfileRequest request) {
        try {
            String email = authentication.getName();
            ProfileResponse profile = profileService.completeProfile(email, request);
            return ResponseEntity.ok(
                new BaseResponse<>("SUCCESS", 200, "Profile updated successfully", profile)
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Update specific profile fields
     * PATCH /api/v1/profile
     */
    @PatchMapping
    public ResponseEntity<BaseResponse<ProfileResponse>> updateProfile(
            Authentication authentication,
            @Valid @RequestBody CompleteProfileRequest request) {
        try {
            String email = authentication.getName();
            ProfileResponse profile = profileService.updateProfile(email, request);
            return ResponseEntity.ok(
                new BaseResponse<>("SUCCESS", 200, "Profile updated successfully", profile)
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Get profile by user ID (public endpoint for viewing lawyer/student profiles)
     * GET /api/v1/profile/{userId}
     */
    @GetMapping("/{userId}")
    public ResponseEntity<BaseResponse<ProfileResponse>> getProfileById(@PathVariable Long userId) {
        try {
            ProfileResponse profile = profileService.getProfileById(userId);
            return ResponseEntity.ok(
                new BaseResponse<>("SUCCESS", 200, "Profile retrieved successfully", profile)
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }
}
