package com.mustafa.servicefinderapi1.providerapplication.service;

import com.mustafa.servicefinderapi1.provider.entity.Provider;
import com.mustafa.servicefinderapi1.provider.repository.ProviderRepository;
import com.mustafa.servicefinderapi1.providerapplication.dto.CreateProviderApplicationRequest;
import com.mustafa.servicefinderapi1.providerapplication.dto.ProviderApplicationResponse;
import com.mustafa.servicefinderapi1.providerapplication.entity.ApplicationStatus;
import com.mustafa.servicefinderapi1.providerapplication.entity.ProviderApplication;
import com.mustafa.servicefinderapi1.providerapplication.repository.ProviderApplicationRepository;
import com.mustafa.servicefinderapi1.service.entity.ServiceEntity;
import com.mustafa.servicefinderapi1.service.repository.ServiceRepository;
import com.mustafa.servicefinderapi1.user.entity.User;
import com.mustafa.servicefinderapi1.user.repository.UserRepository;
import com.mustafa.servicefinderapi1.user.entity.Role;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProviderApplicationServiceImpl
        implements ProviderApplicationService {

    private final ProviderApplicationRepository
            providerApplicationRepository;

    private final ServiceRepository
            serviceRepository;

    private final UserRepository
            userRepository;

    private final ProviderRepository
            providerRepository;

    @Override
    public ProviderApplicationResponse createApplication(
            CreateProviderApplicationRequest request
    ) {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username =
                authentication.getName();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        ServiceEntity service =
                serviceRepository.findById(
                                request.getServiceId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Service not found"
                                ));

        ProviderApplication application =
                ProviderApplication.builder()
                        .phone(request.getPhone())
                        .city(request.getCity())
                        .latitude(
                                request.getLatitude()
                        )
                        .longitude(
                                request.getLongitude()
                        )
                        .description(
                                request.getDescription()
                        )
                        .status(
                                ApplicationStatus.PENDING
                        )
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .user(user)
                        .service(service)
                        .build();

        ProviderApplication savedApplication =
                providerApplicationRepository
                        .save(application);

        return mapToResponse(
                savedApplication
        );
    }

    @Override
    public ProviderApplicationResponse
    getMyApplication() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username =
                authentication.getName();

        ProviderApplication application =
                providerApplicationRepository
                        .findByUserUsername(
                                username
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Application not found"
                                ));

        return mapToResponse(
                application
        );
    }

    @Override
    public List<ProviderApplicationResponse>
    getAllApplications() {

        return providerApplicationRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProviderApplicationResponse
    approveApplication(
            Long applicationId
    ) {

        ProviderApplication application =
                providerApplicationRepository
                        .findById(applicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Application not found"
                                ));

        application.setStatus(
                ApplicationStatus.APPROVED
        );

        providerApplicationRepository
                .save(application);

        Provider provider =
                Provider.builder()
                        .name(
                                application
                                        .getUser()
                                        .getUsername()
                        )
                        .phone(
                                application.getPhone()
                        )
                        .description(
                                application.getDescription()
                        )
                        .city(
                                application.getCity()
                        )
                        .latitude(
                                application.getLatitude()
                        )
                        .longitude(
                                application.getLongitude()
                        )
                        .service(
                                application.getService()
                        )
                        .user(
                                application.getUser()
                        )
                        .build();

        providerRepository.save(
                provider
        );

        application.getUser().setRole(
                Role.PROVIDER
        );

        userRepository.save(
                application.getUser()
        );

        return mapToResponse(
                application
        );
    }

    @Override
    public ProviderApplicationResponse
    rejectApplication(
            Long applicationId
    ) {

        ProviderApplication application =
                providerApplicationRepository
                        .findById(applicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Application not found"
                                ));

        application.setStatus(
                ApplicationStatus.REJECTED
        );

        providerApplicationRepository
                .save(application);

        return mapToResponse(
                application
        );
    }

    private ProviderApplicationResponse
    mapToResponse(
            ProviderApplication application
    ) {

        return ProviderApplicationResponse
                .builder()
                .id(application.getId())
                .phone(application.getPhone())
                .city(application.getCity())
                .latitude(
                        application.getLatitude()
                )
                .longitude(
                        application.getLongitude()
                )
                .description(
                        application.getDescription()
                )
                .status(
                        application.getStatus().name()
                )
                .serviceId(
                        application.getService().getId()
                )
                .serviceName(
                        application.getService().getTitle()
                )
                .userId(
                        application.getUser().getId()
                )
                .username(
                        application.getUser().getUsername()
                )
                .build();
    }


}
