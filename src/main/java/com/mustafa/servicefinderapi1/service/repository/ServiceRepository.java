package com.mustafa.servicefinderapi1.service.repository;

import com.mustafa.servicefinderapi1.service.entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository
        extends JpaRepository<ServiceEntity, Long> {
}