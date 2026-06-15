package com.mustafa.servicefinderapi1.provider.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProviderRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String phone;

    @Size(max = 500)
    private String description;

    @NotBlank
    private String city;

    @NotNull
    private Long serviceId;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;
}