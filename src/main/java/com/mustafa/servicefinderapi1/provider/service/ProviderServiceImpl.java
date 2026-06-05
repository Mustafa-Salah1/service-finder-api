package com.mustafa.servicefinderapi1.provider.service;

import com.mustafa.servicefinderapi1.provider.dto.CreateProviderRequest;
import com.mustafa.servicefinderapi1.provider.dto.ProviderResponse;
import com.mustafa.servicefinderapi1.provider.repository.ProviderRepository;
import com.mustafa.servicefinderapi1.service.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.mustafa.servicefinderapi1.provider.entity.Provider;
import com.mustafa.servicefinderapi1.service.entity.ServiceEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepository providerRepository;
    private final ServiceRepository serviceRepository;

    @Override
    public ProviderResponse createProvider(
            CreateProviderRequest request
    ) {

        ServiceEntity service = serviceRepository.findById(
                        request.getServiceId()
                )
                .orElseThrow(() ->
                        new RuntimeException("Service not found"));

        Provider provider = Provider.builder()
                .name(request.getName())
                .phone(request.getPhone())
                .description(request.getDescription())
                .city(request.getCity())
                .service(service)
                .build();

        Provider savedProvider =
                providerRepository.save(provider);

        return ProviderResponse.builder()
                .id(savedProvider.getId())
                .name(savedProvider.getName())
                .phone(savedProvider.getPhone())
                .description(savedProvider.getDescription())
                .city(savedProvider.getCity())
                .serviceId(savedProvider.getService().getId())
                .serviceName(savedProvider.getService().getName())
                .build();
    }

    @Override
    public Page<ProviderResponse> getAllProviders(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Provider> providers =
                providerRepository.findAll(pageable);

        return providers.map(provider ->
                ProviderResponse.builder()
                        .id(provider.getId())
                        .name(provider.getName())
                        .phone(provider.getPhone())
                        .description(provider.getDescription())
                        .city(provider.getCity())
                        .serviceId(provider.getService().getId())
                        .serviceName(provider.getService().getName())
                        .build()
        );
    }

    @Override
    public ProviderResponse getProviderById(Long id) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        return ProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .phone(provider.getPhone())
                .description(provider.getDescription())
                .city(provider.getCity())
                .serviceId(provider.getService().getId())
                .serviceName(provider.getService().getName())
                .build();
    }

    @Override
    public ProviderResponse updateProvider(
            Long id,
            CreateProviderRequest request
    ) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        ServiceEntity service = serviceRepository.findById(
                        request.getServiceId()
                )
                .orElseThrow(() ->
                        new RuntimeException("Service not found"));

        provider.setName(request.getName());
        provider.setPhone(request.getPhone());
        provider.setDescription(request.getDescription());
        provider.setCity(request.getCity());
        provider.setService(service);

        Provider updatedProvider =
                providerRepository.save(provider);

        return ProviderResponse.builder()
                .id(updatedProvider.getId())
                .name(updatedProvider.getName())
                .phone(updatedProvider.getPhone())
                .description(updatedProvider.getDescription())
                .city(updatedProvider.getCity())
                .serviceId(updatedProvider.getService().getId())
                .serviceName(updatedProvider.getService().getName())
                .build();
    }

    @Override
    public void deleteProvider(Long id) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        providerRepository.delete(provider);
    }

    @Override
    public List<ProviderResponse> getProvidersByCity(String city) {

        return providerRepository.findByCity(city)
                .stream()
                .map(provider -> ProviderResponse.builder()
                        .id(provider.getId())
                        .name(provider.getName())
                        .phone(provider.getPhone())
                        .description(provider.getDescription())
                        .city(provider.getCity())
                        .serviceId(provider.getService().getId())
                        .serviceName(provider.getService().getName())
                        .build())
                .toList();
    }

    @Override
    public List<ProviderResponse> getProvidersByServiceId(Long serviceId) {

        return providerRepository.findByServiceId(serviceId)
                .stream()
                .map(provider -> ProviderResponse.builder()
                        .id(provider.getId())
                        .name(provider.getName())
                        .phone(provider.getPhone())
                        .description(provider.getDescription())
                        .city(provider.getCity())
                        .serviceId(provider.getService().getId())
                        .serviceName(provider.getService().getName())
                        .build())
                .toList();
    }
}