package com.mustafa.servicefinderapi1.request.service;

import com.mustafa.servicefinderapi1.request.dto.CreateRequestRequest;
import com.mustafa.servicefinderapi1.request.dto.RequestResponse;
import com.mustafa.servicefinderapi1.request.dto.ProviderAvailabilityResponse;

import java.util.List;

public interface RequestService {

    RequestResponse createRequest(
            String username,
            CreateRequestRequest request
    );

    List<RequestResponse> getMyRequests(
            String username
    );

    List<RequestResponse> getProviderRequests(
            Long providerId
    );

    RequestResponse acceptRequest(Long requestId);

    RequestResponse rejectRequest(Long requestId);

    RequestResponse startRequest(
            Long requestId
    );

    RequestResponse completeRequest(
            Long requestId
    );

    ProviderAvailabilityResponse getProviderAvailability(
            Long providerId
    );
}