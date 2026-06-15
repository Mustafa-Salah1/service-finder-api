package com.mustafa.servicefinderapi1.provider.repository;

import com.mustafa.servicefinderapi1.provider.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProviderRepository
        extends JpaRepository<Provider, Long> {

    List<Provider> findByCity(String city);

    List<Provider> findByServiceId(Long serviceId);

    Optional<Provider> findByUserUsername(
            String username
    );
}