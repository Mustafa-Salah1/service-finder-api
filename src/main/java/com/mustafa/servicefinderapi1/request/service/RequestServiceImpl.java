package com.mustafa.servicefinderapi1.request.service;

import com.mustafa.servicefinderapi1.provider.entity.Provider;
import com.mustafa.servicefinderapi1.provider.repository.ProviderRepository;
import com.mustafa.servicefinderapi1.request.dto.CreateRequestRequest;
import com.mustafa.servicefinderapi1.request.dto.RequestResponse;
import com.mustafa.servicefinderapi1.request.entity.RequestStatus;
import com.mustafa.servicefinderapi1.request.entity.ServiceRequest;
import com.mustafa.servicefinderapi1.request.repository.RequestRepository;
import com.mustafa.servicefinderapi1.user.entity.User;
import com.mustafa.servicefinderapi1.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RequestServiceImpl implements RequestService {

    private final RequestRepository requestRepository;
    private final UserRepository userRepository;
    private final ProviderRepository providerRepository;

    @Override
    public RequestResponse createRequest(
            String username,
            CreateRequestRequest request
    ) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Provider provider = providerRepository
                .findById(request.getProviderId())
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        ServiceRequest serviceRequest =
                ServiceRequest.builder()
                        .user(user)
                        .provider(provider)
                        .requestDate(
                                request.getRequestDate()
                        )
                        .notes(request.getNotes())
                        .status(
                                RequestStatus.PENDING
                        )
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .build();

        ServiceRequest savedRequest =
                requestRepository.save(
                        serviceRequest
                );

        return mapToResponse(savedRequest);
    }

    @Override
    public List<RequestResponse> getMyRequests(
            String username
    ) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return requestRepository
                .findByUserId(user.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<RequestResponse> getProviderRequests(
            Long providerId
    ) {

        return requestRepository
                .findByProviderId(providerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public RequestResponse acceptRequest(
            Long requestId
    ) {

        ServiceRequest request =
                requestRepository.findById(
                                requestId
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Request not found"
                                ));

        request.setStatus(
                RequestStatus.ACCEPTED
        );

        ServiceRequest updatedRequest =
                requestRepository.save(
                        request
                );

        return mapToResponse(
                updatedRequest
        );
    }

    @Override
    public RequestResponse rejectRequest(
            Long requestId
    ) {

        ServiceRequest request =
                requestRepository.findById(
                                requestId
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Request not found"
                                ));

        request.setStatus(
                RequestStatus.REJECTED
        );

        ServiceRequest updatedRequest =
                requestRepository.save(
                        request
                );

        return mapToResponse(
                updatedRequest
        );
    }

    private RequestResponse mapToResponse(
            ServiceRequest request
    ) {

        return RequestResponse.builder()
                .id(request.getId())
                .userId(
                        request.getUser().getId()
                )
                .username(
                        request.getUser().getUsername()
                )
                .providerId(
                        request.getProvider().getId()
                )
                .providerName(
                        request.getProvider().getName()
                )
                .requestDate(
                        request.getRequestDate()
                )
                .notes(
                        request.getNotes()
                )
                .status(
                        request.getStatus()
                )
                .createdAt(
                        request.getCreatedAt()
                )
                .build();
    }
}