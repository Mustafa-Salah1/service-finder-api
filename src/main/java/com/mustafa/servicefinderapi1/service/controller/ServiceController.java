package com.mustafa.servicefinderapi1.service.controller;

import com.mustafa.servicefinderapi1.service.dto.CreateServiceRequest;
import com.mustafa.servicefinderapi1.service.dto.ServiceResponse;
import com.mustafa.servicefinderapi1.service.service.ServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceController {

    private final ServiceService serviceService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ServiceResponse createService(
            @RequestBody CreateServiceRequest request
    ) {
        return serviceService.createService(request);
    }

    @GetMapping
    public List<ServiceResponse> getAllServices() {
        return serviceService.getAllServices();
    }

    @GetMapping("/{id}")
    public ServiceResponse getServiceById(
            @PathVariable Long id
    ) {
        return serviceService.getServiceById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ServiceResponse updateService(
            @PathVariable Long id,
            @RequestBody CreateServiceRequest request
    ) {
        return serviceService.updateService(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void deleteService(
            @PathVariable Long id
    ) {
        serviceService.deleteService(id);
    }
}