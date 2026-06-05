package com.mustafa.servicefinderapi1.review.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponse {

    private Long id;

    private Integer rating;

    private String comment;

    private Long providerId;

    private String providerName;

    private Long userId;

    private String username;
}