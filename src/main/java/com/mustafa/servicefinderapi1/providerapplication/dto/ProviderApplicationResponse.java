package com.mustafa.servicefinderapi1.providerapplication.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderApplicationResponse {

    private Long id;

    private String phone;

    private String city;

    private Double latitude;

    private Double longitude;

    private String description;

    private String status;

    private Long serviceId;

    private String serviceName;

    private Long userId;

    private String username;
}