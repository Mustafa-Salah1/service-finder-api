package com.mustafa.servicefinderapi1.providerapplication.repository;

import com.mustafa.servicefinderapi1.providerapplication.entity.ProviderApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProviderApplicationRepository
        extends JpaRepository<ProviderApplication, Long> {

    List<ProviderApplication> findByUserId(
            Long userId
    );

    Optional<ProviderApplication> findByUserUsername(
            String username
    );
}