package com.mustafa.servicefinderapi1.providerapplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProviderApplicationRequest {

    @NotBlank
    private String phone;

    @NotBlank
    private String city;

    @Size(max = 500)
    private String description;

    @NotNull
    private Long serviceId;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;
}