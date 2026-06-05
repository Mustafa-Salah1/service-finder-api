package com.mustafa.servicefinderapi1.user.controller;

import com.mustafa.servicefinderapi1.user.dto.UserProfileResponse;
import com.mustafa.servicefinderapi1.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserProfileResponse getCurrentUser() {
        return userService.getCurrentUser();
    }

    @GetMapping("/authorities")
    public Object authorities(Authentication authentication) {
        return authentication.getAuthorities();
    }
}