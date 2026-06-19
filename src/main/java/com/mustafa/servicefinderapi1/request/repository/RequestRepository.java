package com.mustafa.servicefinderapi1.request.repository;

import com.mustafa.servicefinderapi1.request.entity.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestRepository
        extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByUserId(Long userId);

    List<ServiceRequest> findByProviderId(Long providerId);

    List<ServiceRequest> findByProviderIdAndRequestDate(
            Long providerId,
            java.time.LocalDate requestDate
    );
}