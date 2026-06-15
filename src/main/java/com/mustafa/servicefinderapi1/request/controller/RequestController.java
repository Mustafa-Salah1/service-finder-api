package com.mustafa.servicefinderapi1.request.controller;

import com.mustafa.servicefinderapi1.request.dto.CreateRequestRequest;
import com.mustafa.servicefinderapi1.request.dto.RequestResponse;
import com.mustafa.servicefinderapi1.request.service.RequestService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class RequestController {

    private final RequestService requestService;

    @PostMapping
    public RequestResponse createRequest(
            Authentication authentication,
            @Valid @RequestBody CreateRequestRequest request
    ) {

        return requestService.createRequest(
                authentication.getName(),
                request
        );
    }

    @GetMapping("/my")
    public List<RequestResponse> getMyRequests(
            Authentication authentication
    ) {

        return requestService.getMyRequests(
                authentication.getName()
        );
    }

    @GetMapping("/provider/{providerId}")
    public List<RequestResponse> getProviderRequests(
            @PathVariable Long providerId
    ) {

        return requestService.getProviderRequests(
                providerId
        );
    }

    @PutMapping("/{requestId}/accept")
    public RequestResponse acceptRequest(
            @PathVariable Long requestId
    ) {

        return requestService.acceptRequest(
                requestId
        );
    }

    @PutMapping("/{requestId}/reject")
    public RequestResponse rejectRequest(
            @PathVariable Long requestId
    ) {

        return requestService.rejectRequest(
                requestId
        );
    }
}