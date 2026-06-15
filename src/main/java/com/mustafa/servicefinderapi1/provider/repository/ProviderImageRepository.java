package com.mustafa.servicefinderapi1.provider.repository;

import com.mustafa.servicefinderapi1.provider.entity.ProviderImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProviderImageRepository
        extends JpaRepository<ProviderImage, Long> {

    List<ProviderImage> findByProviderId(
            Long providerId
    );
}