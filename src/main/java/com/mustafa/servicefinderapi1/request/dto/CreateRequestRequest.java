package com.mustafa.servicefinderapi1.request.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateRequestRequest {

    @NotNull
    private Long providerId;

    @NotNull
    private LocalDate requestDate;

    @NotNull
    private LocalTime requestTime;

    @NotNull
    private Integer estimatedDurationMinutes;

    @Size(max = 1000)
    private String notes;
}