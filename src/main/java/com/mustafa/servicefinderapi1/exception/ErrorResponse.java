package com.mustafa.servicefinderapi1.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class ErrorResponse {

    private String timestamp;
    private int status;
    private String message;
}