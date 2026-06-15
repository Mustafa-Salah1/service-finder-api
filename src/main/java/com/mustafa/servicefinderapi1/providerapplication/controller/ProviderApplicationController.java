package com.mustafa.servicefinderapi1.providerapplication.controller;

import com.mustafa.servicefinderapi1.providerapplication.dto.CreateProviderApplicationRequest;
import com.mustafa.servicefinderapi1.providerapplication.dto.ProviderApplicationResponse;
import com.mustafa.servicefinderapi1.providerapplication.service.ProviderApplicationService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/provider-applications")
@RequiredArgsConstructor
public class ProviderApplicationController {

    private final ProviderApplicationService
            providerApplicationService;

    @PostMapping
    public ProviderApplicationResponse
    createApplication(
            @Valid
            @RequestBody
            CreateProviderApplicationRequest request
    ) {

        return providerApplicationService
                .createApplication(
                        request
                );
    }

    @GetMapping("/my")
    public ProviderApplicationResponse
    getMyApplication() {

        return providerApplicationService
                .getMyApplication();
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<ProviderApplicationResponse>
    getAllApplications() {

        return providerApplicationService
                .getAllApplications();
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ProviderApplicationResponse
    approveApplication(
            @PathVariable Long id
    ) {

        return providerApplicationService
                .approveApplication(
                        id
                );
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ProviderApplicationResponse
    rejectApplication(
            @PathVariable Long id
    ) {

        return providerApplicationService
                .rejectApplication(
                        id
                );
    }
}

