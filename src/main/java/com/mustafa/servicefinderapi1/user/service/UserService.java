package com.mustafa.servicefinderapi1.user.service;

import com.mustafa.servicefinderapi1.user.dto.ChangePasswordRequest;
import com.mustafa.servicefinderapi1.user.dto.UpdateProfileRequest;
import com.mustafa.servicefinderapi1.user.dto.UserProfileResponse;

public interface UserService {

    UserProfileResponse getCurrentUser();

    UserProfileResponse updateProfile(
            UpdateProfileRequest request
    );

    void changePassword(
            ChangePasswordRequest request
    );

    void updateFcmToken(String token);
}