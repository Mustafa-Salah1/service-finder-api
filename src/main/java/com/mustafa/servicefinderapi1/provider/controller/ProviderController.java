package com.mustafa.servicefinderapi1.provider.controller;

import com.mustafa.servicefinderapi1.provider.dto.CreateProviderRequest;
import com.mustafa.servicefinderapi1.provider.dto.ProviderResponse;
import com.mustafa.servicefinderapi1.provider.service.ProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
public class ProviderController {

    private final ProviderService providerService;

    @PostMapping
    public ProviderResponse createProvider(
          @Valid  @RequestBody CreateProviderRequest request
    ) {
        return providerService.createProvider(request);
    }

    @GetMapping
    public Page<ProviderResponse> getAllProviders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return providerService.getAllProviders(
                page,
                size
        );
    }

    @GetMapping("/{id}")
    public ProviderResponse getProviderById(
            @PathVariable Long id
    ) {
        return providerService.getProviderById(id);
    }

    @PutMapping("/{id}")
    public ProviderResponse updateProvider(
            @PathVariable Long id,
           @Valid @RequestBody CreateProviderRequest request
    ) {
        return providerService.updateProvider(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteProvider(
            @PathVariable Long id
    ) {
        providerService.deleteProvider(id);
    }

    @GetMapping("/city/{city}")
    public List<ProviderResponse> getProvidersByCity(
            @PathVariable String city
    ) {
        return providerService.getProvidersByCity(city);
    }
    @GetMapping("/service/{serviceId}")
    public List<ProviderResponse> getProvidersByServiceId(
            @PathVariable Long serviceId
    ) {
        return providerService.getProvidersByServiceId(serviceId);
    }
}