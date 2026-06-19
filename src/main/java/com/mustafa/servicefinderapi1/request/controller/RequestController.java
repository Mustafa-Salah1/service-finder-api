package com.mustafa.servicefinderapi1.request.controller;

import com.mustafa.servicefinderapi1.request.dto.CreateRequestRequest;
import com.mustafa.servicefinderapi1.request.dto.RequestResponse;
import com.mustafa.servicefinderapi1.request.service.RequestService;
import com.mustafa.servicefinderapi1.request.dto.ProviderAvailabilityResponse;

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

    @PutMapping("/{requestId}/start")
    public RequestResponse startRequest(
            @PathVariable Long requestId
    ) {

        return requestService.startRequest(
                requestId
        );
    }

    @PutMapping("/{requestId}/complete")
    public RequestResponse completeRequest(
            @PathVariable Long requestId
    ) {

        return requestService.completeRequest(
                requestId
        );
    }

    @GetMapping("/provider/{providerId}/availability")
    public ProviderAvailabilityResponse getProviderAvailability(
            @PathVariable Long providerId
    ) {

        return requestService.getProviderAvailability(
                providerId
        );
    }
}