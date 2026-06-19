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
import com.mustafa.servicefinderapi1.config.FirebaseNotificationService;
import com.mustafa.servicefinderapi1.notification.service.NotificationService;
import com.mustafa.servicefinderapi1.request.dto.ProviderAvailabilityResponse;
import java.time.Duration;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class RequestServiceImpl implements RequestService {

    private final RequestRepository requestRepository;
    private final UserRepository userRepository;
    private final ProviderRepository providerRepository;
    private final FirebaseNotificationService firebaseNotificationService;
    private final NotificationService notificationService;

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

        List<ServiceRequest> existingRequests =
                requestRepository.findByProviderIdAndRequestDate(
                        provider.getId(),
                        request.getRequestDate()
                );

        LocalTime newStart =
                request.getRequestTime();

        LocalTime newEnd =
                newStart.plusMinutes(
                        request.getEstimatedDurationMinutes()
                );

        for (ServiceRequest existing : existingRequests) {

            if (existing.getStatus() != RequestStatus.ACCEPTED &&
                    existing.getStatus() != RequestStatus.IN_PROGRESS) {
                continue;
            }

            LocalTime existingStart =
                    existing.getRequestTime();

            LocalTime existingEnd =
                    existingStart.plusMinutes(
                            existing.getEstimatedDurationMinutes()
                    );

            boolean overlap =
                    newStart.isBefore(existingEnd)
                            && newEnd.isAfter(existingStart);

            if (overlap) {
                throw new RuntimeException(
                        "Provider is busy during this time"
                );
            }
        }

        ServiceRequest serviceRequest =
                ServiceRequest.builder()
                        .user(user)
                        .provider(provider)
                        .requestDate(
                                request.getRequestDate()
                        )
                        .requestTime(
                                request.getRequestTime()
                        )
                        .estimatedDurationMinutes(
                                request.getEstimatedDurationMinutes()
                        )
                        .notes(
                                request.getNotes()
                        )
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

        String providerToken =
                provider.getUser().getFcmToken();

        if (providerToken != null &&
                !providerToken.isBlank()) {

            firebaseNotificationService.sendNotification(
                    providerToken,
                    "New Service Request",
                    user.getUsername()
                            + " sent you a new request."
            );
        }

        notificationService.saveNotification(
                provider.getUser(),
                "New Service Request",
                user.getUsername()
                        + " sent you a new request."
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

        String userToken =
                request.getUser().getFcmToken();

        if (userToken != null &&
                !userToken.isBlank()) {

            firebaseNotificationService.sendNotification(
                    userToken,
                    "Request Accepted",
                    "Your request has been accepted."
            );
        }

        notificationService.saveNotification(
                request.getUser(),
                "Request Accepted",
                "Your request has been accepted."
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

        String userToken =
                request.getUser().getFcmToken();

        if (userToken != null &&
                !userToken.isBlank()) {

            firebaseNotificationService.sendNotification(
                    userToken,
                    "Request Rejected",
                    "Your request has been rejected."
            );
        }

        notificationService.saveNotification(
                request.getUser(),
                "Request Rejected",
                "Your request has been rejected."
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
                .requestTime(
                        request.getRequestTime()
                )
                .estimatedDurationMinutes(
                        request.getEstimatedDurationMinutes()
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

    @Override
    public RequestResponse startRequest(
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
                RequestStatus.IN_PROGRESS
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
    public RequestResponse completeRequest(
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
                RequestStatus.COMPLETED
        );

        ServiceRequest updatedRequest =
                requestRepository.save(
                        request
                );

        String userToken =
                request.getUser().getFcmToken();

        if (userToken != null &&
                !userToken.isBlank()) {

            firebaseNotificationService.sendNotification(
                    userToken,
                    "Service Completed",
                    "Your service has been completed."
            );
        }

        notificationService.saveNotification(
                request.getUser(),
                "Service Completed",
                "Your service has been completed."
        );

        return mapToResponse(
                updatedRequest
        );
    }

    @Override
    public ProviderAvailabilityResponse getProviderAvailability(
            Long providerId
    ) {

        List<ServiceRequest> requests =
                requestRepository.findByProviderId(
                        providerId
                );

        LocalDateTime now =
                LocalDateTime.now();

        for (ServiceRequest request : requests) {

            if (request.getStatus() != RequestStatus.IN_PROGRESS) {
                continue;
            }

            LocalDateTime startTime =
                    request.getStartDateTime();

            LocalDateTime endTime =
                    request.getEndDateTime();

            if (now.isAfter(startTime)
                    && now.isBefore(endTime)) {

                long remainingMinutes =
                        Duration.between(
                                now,
                                endTime
                        ).toMinutes();

                return ProviderAvailabilityResponse
                        .builder()
                        .busy(true)
                        .customerName(
                                request.getUser()
                                        .getUsername()
                        )
                        .requestId(
                                request.getId()
                        )
                        .remainingMinutes(
                                remainingMinutes
                        )
                        .build();
            }
        }

        return ProviderAvailabilityResponse
                .builder()
                .busy(false)
                .remainingMinutes(0)
                .build();
    }

}