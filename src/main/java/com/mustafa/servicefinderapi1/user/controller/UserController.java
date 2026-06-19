package com.mustafa.servicefinderapi1.user.controller;

import com.mustafa.servicefinderapi1.user.dto.UpdateProfileRequest;
import com.mustafa.servicefinderapi1.user.dto.UserProfileResponse;
import com.mustafa.servicefinderapi1.user.service.UserService;
import com.mustafa.servicefinderapi1.user.dto.ChangePasswordRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mustafa.servicefinderapi1.user.dto.UpdateFcmTokenRequest;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @GetMapping("/me")
    public UserProfileResponse getCurrentUser() {

        return userService.getCurrentUser();
    }

    @PutMapping("/profile")
    public UserProfileResponse updateProfile(
            @Valid
            @RequestBody
            UpdateProfileRequest request
    ) {

        return userService.updateProfile(
                request
        );
    }

    @PutMapping("/change-password")
    public void changePassword(
            @Valid
            @RequestBody
            ChangePasswordRequest request
    ) {

        userService.changePassword(
                request
        );

    }

    @PutMapping("/fcm-token")
    public void updateFcmToken(
            @Valid
            @RequestBody
            UpdateFcmTokenRequest request
    ) {

        userService.updateFcmToken(
                request.getFcmToken()
        );
    }

    @GetMapping("/authorities")
    public Object authorities(
            Authentication authentication
    ) {

        return authentication.getAuthorities();
    }



}
