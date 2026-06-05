package com.mustafa.servicefinderapi1.service.service;

import com.mustafa.servicefinderapi1.service.dto.CreateServiceRequest;
import com.mustafa.servicefinderapi1.service.dto.ServiceResponse;
import java.util.List;



public interface ServiceService {

    ServiceResponse createService(CreateServiceRequest request);
    List<ServiceResponse> getAllServices();
    ServiceResponse getServiceById(Long id);

    ServiceResponse updateService(
            Long id,
            CreateServiceRequest request
    );

    void deleteService(Long id);
}