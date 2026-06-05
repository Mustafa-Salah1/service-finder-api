package com.mustafa.servicefinderapi1.provider.service;

import com.mustafa.servicefinderapi1.provider.dto.CreateProviderRequest;
import com.mustafa.servicefinderapi1.provider.dto.ProviderResponse;
import java.util.List;
import org.springframework.data.domain.Page;

public interface ProviderService {

    ProviderResponse createProvider(
            CreateProviderRequest request
    );

    Page<ProviderResponse> getAllProviders(
            int page,
            int size
    );
    ProviderResponse getProviderById(Long id);
    ProviderResponse updateProvider(
            Long id,
            CreateProviderRequest request
    );
    void deleteProvider(Long id);
    List<ProviderResponse> getProvidersByCity(String city);
    List<ProviderResponse> getProvidersByServiceId(Long serviceId);
}