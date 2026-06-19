package com.mustafa.servicefinderapi1.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateFcmTokenRequest {

    @NotBlank
    private String fcmToken;
}