package com.mustafa.servicefinderapi1.service.service;

import com.mustafa.servicefinderapi1.service.dto.CreateServiceRequest;
import com.mustafa.servicefinderapi1.service.dto.ServiceResponse;
import com.mustafa.servicefinderapi1.service.entity.ServiceEntity;
import com.mustafa.servicefinderapi1.service.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;

    @Override
    public ServiceResponse createService(CreateServiceRequest request) {

        ServiceEntity service = ServiceEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .build();

        ServiceEntity savedService =
                serviceRepository.save(service);

        return ServiceResponse.builder()
                .id(savedService.getId())
                .title(savedService.getTitle())
                .description(savedService.getDescription())
                .build();
    }

    @Override
    public List<ServiceResponse> getAllServices() {

        return serviceRepository.findAll()
                .stream()
                .map(service -> ServiceResponse.builder()
                        .id(service.getId())
                        .title(service.getTitle())
                        .description(service.getDescription())
                        .build())
                .toList();
    }

    @Override
    public ServiceResponse getServiceById(Long id) {

        ServiceEntity service = serviceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Service not found"));

        return ServiceResponse.builder()
                .id(service.getId())
                .title(service.getTitle())
                .description(service.getDescription())
                .build();
    }

    @Override
    public ServiceResponse updateService(
            Long id,
            CreateServiceRequest request
    ) {

        ServiceEntity service = serviceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Service not found"));

        service.setTitle(request.getTitle());
        service.setDescription(request.getDescription());

        ServiceEntity updatedService =
                serviceRepository.save(service);

        return ServiceResponse.builder()
                .id(updatedService.getId())
                .title(updatedService.getTitle())
                .description(updatedService.getDescription())
                .build();
    }

    @Override
    public void deleteService(Long id) {

        ServiceEntity service = serviceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Service not found"));

        serviceRepository.delete(service);
    }
}