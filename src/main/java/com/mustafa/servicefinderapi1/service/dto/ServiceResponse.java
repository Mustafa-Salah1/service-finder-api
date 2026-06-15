package com.mustafa.servicefinderapi1.service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceResponse {

    private Long id;

    private String title;

    private String description;
}