package com.mustafa.servicefinderapi1.provider.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderImageResponse {

    private Long id;

    private String imageUrl;
}