package com.mustafa.servicefinderapi1.providerapplication.service;

import com.mustafa.servicefinderapi1.providerapplication.dto.CreateProviderApplicationRequest;
import com.mustafa.servicefinderapi1.providerapplication.dto.ProviderApplicationResponse;

import java.util.List;

public interface ProviderApplicationService {

    ProviderApplicationResponse createApplication(
            CreateProviderApplicationRequest request
    );

    ProviderApplicationResponse getMyApplication();

    List<ProviderApplicationResponse> getAllApplications();

    ProviderApplicationResponse approveApplication(
            Long applicationId
    );

    ProviderApplicationResponse rejectApplication(
            Long applicationId
    );
}