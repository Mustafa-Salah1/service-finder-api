package com.mustafa.servicefinderapi1.provider.controller;

import com.mustafa.servicefinderapi1.provider.dto.CreateProviderRequest;
import com.mustafa.servicefinderapi1.provider.dto.ProviderResponse;
import com.mustafa.servicefinderapi1.provider.service.ProviderService;
import org.springframework.web.multipart.MultipartFile;
import com.mustafa.servicefinderapi1.provider.dto.ProviderImageResponse;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
public class ProviderController {


    private final ProviderService providerService;

    @PostMapping
    public ProviderResponse createProvider(
            @Valid
            @RequestBody
            CreateProviderRequest request
    ) {

        return providerService.createProvider(
                request
        );
    }

    @GetMapping
    public Page<ProviderResponse> getAllProviders(
            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size
    ) {

        return providerService.getAllProviders(
                page,
                size
        );
    }

    @GetMapping("/me")
    public ProviderResponse getMyProvider() {

        return providerService.getMyProvider();
    }

    @GetMapping("/{id}")
    public ProviderResponse getProviderById(
            @PathVariable Long id
    ) {

        return providerService.getProviderById(
                id
        );
    }

    @PutMapping("/{id}")
    public ProviderResponse updateProvider(
            @PathVariable Long id,

            @Valid
            @RequestBody
            CreateProviderRequest request
    ) {

        return providerService.updateProvider(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    public void deleteProvider(
            @PathVariable Long id
    ) {

        providerService.deleteProvider(id);
    }

    @GetMapping("/city/{city}")
    public List<ProviderResponse>
    getProvidersByCity(
            @PathVariable String city
    ) {

        return providerService
                .getProvidersByCity(city);
    }

    @GetMapping("/service/{serviceId}")
    public List<ProviderResponse>
    getProvidersByServiceId(
            @PathVariable Long serviceId
    ) {

        return providerService
                .getProvidersByServiceId(
                        serviceId
                );
    }

    @PostMapping("/{providerId}/cover-image")
    public ProviderResponse uploadCoverImage(
            @PathVariable Long providerId,

            @RequestParam("image")
            MultipartFile image
    ) {

        return providerService.uploadCoverImage(
                providerId,
                image
        );
    }

    @PostMapping("/{providerId}/gallery")
    public ProviderImageResponse uploadGalleryImage(
            @PathVariable Long providerId,

            @RequestParam("image")
            MultipartFile image
    ) {

        return providerService.uploadGalleryImage(
                providerId,
                image
        );
    }

    @GetMapping("/{providerId}/gallery")
    public List<ProviderImageResponse> getProviderImages(
            @PathVariable Long providerId
    ) {

        return providerService.getProviderImages(
                providerId
        );
    }

    @PutMapping("/me")
    public ProviderResponse updateMyProvider(
            @Valid
            @RequestBody
            CreateProviderRequest request
    ) {

        return providerService.updateMyProvider(
                request
        );
    }

}
