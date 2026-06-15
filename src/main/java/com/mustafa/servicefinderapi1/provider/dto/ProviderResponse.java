package com.mustafa.servicefinderapi1.provider.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderResponse {

    private Long id;

    private String name;

    private String phone;

    private String description;

    private String city;

    private Double latitude;

    private Double longitude;

    private String coverImage;

    private Long serviceId;

    private String serviceName;
}