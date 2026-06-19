package com.mustafa.servicefinderapi1.request.dto;

import com.mustafa.servicefinderapi1.request.entity.RequestStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestResponse {

    private Long id;

    private Long userId;

    private String username;

    private Long providerId;

    private String providerName;

    private LocalDate requestDate;

    private LocalTime requestTime;

    private Integer estimatedDurationMinutes;

    private String notes;

    private RequestStatus status;

    private LocalDateTime createdAt;
}