package com.mustafa.servicefinderapi1.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateProfileRequest {


    @NotBlank
    private String username;

    @NotBlank
    @Email
    private String email;

}
