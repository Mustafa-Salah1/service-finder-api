package com.mustafa.servicefinderapi1.request.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderAvailabilityResponse {

    private boolean busy;

    private String customerName;

    private Long requestId;

    private long remainingMinutes;
}