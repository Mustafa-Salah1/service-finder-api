package com.mustafa.servicefinderapi1.provider.service;

import com.mustafa.servicefinderapi1.provider.dto.CreateProviderRequest;
import com.mustafa.servicefinderapi1.provider.dto.ProviderResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import com.mustafa.servicefinderapi1.provider.dto.ProviderImageResponse;

import java.util.List;

public interface ProviderService {

    ProviderResponse createProvider(
            CreateProviderRequest request
    );

    Page<ProviderResponse> getAllProviders(
            int page,
            int size
    );

    ProviderResponse getProviderById(
            Long id
    );

    ProviderResponse updateProvider(
            Long id,
            CreateProviderRequest request
    );

    void deleteProvider(
            Long id
    );

    List<ProviderResponse> getProvidersByCity(
            String city
    );

    List<ProviderResponse> getProvidersByServiceId(
            Long serviceId
    );

    ProviderResponse getMyProvider();

    ProviderResponse uploadCoverImage(
            Long providerId,
            MultipartFile image
    );

    ProviderImageResponse uploadGalleryImage(
            Long providerId,
            MultipartFile image
    );

    List<ProviderImageResponse> getProviderImages(
            Long providerId
    );

    ProviderResponse updateMyProvider(
            CreateProviderRequest request
    );

}