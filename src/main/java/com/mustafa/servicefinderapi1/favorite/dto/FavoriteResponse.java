package com.mustafa.servicefinderapi1.favorite.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FavoriteResponse {

    private Long id;

    private Long providerId;

    private String providerName;

    private String serviceName;

    private String city;

    private String coverImage;
}