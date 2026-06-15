package com.mustafa.servicefinderapi1.provider.service;

import com.mustafa.servicefinderapi1.provider.dto.CreateProviderRequest;
import com.mustafa.servicefinderapi1.provider.dto.ProviderResponse;
import com.mustafa.servicefinderapi1.provider.repository.ProviderRepository;
import com.mustafa.servicefinderapi1.service.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.mustafa.servicefinderapi1.provider.entity.Provider;
import com.mustafa.servicefinderapi1.service.entity.ServiceEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.mustafa.servicefinderapi1.user.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import com.mustafa.servicefinderapi1.provider.dto.ProviderImageResponse;
import com.mustafa.servicefinderapi1.provider.entity.ProviderImage;
import com.mustafa.servicefinderapi1.provider.repository.ProviderImageRepository;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepository providerRepository;
    private final ServiceRepository serviceRepository;
    private final ProviderImageRepository providerImageRepository;

    @Override
    public ProviderResponse createProvider(
            CreateProviderRequest request
    ) {

        ServiceEntity service = serviceRepository.findById(
                        request.getServiceId()
                )
                .orElseThrow(() ->
                        new RuntimeException("Service not found"));

        Provider provider = Provider.builder()
                .name(request.getName())
                .phone(request.getPhone())
                .description(request.getDescription())
                .city(request.getCity())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .service(service)
                .build();

        Provider savedProvider =
                providerRepository.save(provider);

        return ProviderResponse.builder()
                .id(savedProvider.getId())
                .name(savedProvider.getName())
                .phone(savedProvider.getPhone())
                .description(savedProvider.getDescription())
                .city(savedProvider.getCity())
                .latitude(savedProvider.getLatitude())
                .coverImage(savedProvider.getCoverImage())
                .longitude(savedProvider.getLongitude())
                .serviceId(savedProvider.getService().getId())
                .serviceName(savedProvider.getService().getTitle())
                .build();
    }

    @Override
    public Page<ProviderResponse> getAllProviders(
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Provider> providers =
                providerRepository.findAll(pageable);

        return providers.map(provider ->
                ProviderResponse.builder()
                        .id(provider.getId())
                        .name(provider.getName())
                        .phone(provider.getPhone())
                        .description(provider.getDescription())
                        .city(provider.getCity())
                        .latitude(provider.getLatitude())
                        .coverImage(provider.getCoverImage())
                        .longitude(provider.getLongitude())
                        .serviceId(provider.getService().getId())
                        .serviceName(provider.getService().getTitle())
                        .build()
        );
    }

    @Override
    public ProviderResponse getProviderById(Long id) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        return ProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .phone(provider.getPhone())
                .description(provider.getDescription())
                .city(provider.getCity())
                .latitude(provider.getLatitude())
                .coverImage(provider.getCoverImage())
                .longitude(provider.getLongitude())
                .serviceId(provider.getService().getId())
                .serviceName(provider.getService().getTitle())
                .build();
    }

    @Override
    public ProviderResponse updateProvider(
            Long id,
            CreateProviderRequest request
    ) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        ServiceEntity service = serviceRepository.findById(
                        request.getServiceId()
                )
                .orElseThrow(() ->
                        new RuntimeException("Service not found"));

        provider.setName(request.getName());
        provider.setPhone(request.getPhone());
        provider.setDescription(request.getDescription());
        provider.setCity(request.getCity());
        provider.setLatitude(
                request.getLatitude()
        );

        provider.setLongitude(
                request.getLongitude()
        );
        provider.setService(service);

        Provider updatedProvider =
                providerRepository.save(provider);

        return ProviderResponse.builder()
                .id(updatedProvider.getId())
                .name(updatedProvider.getName())
                .phone(updatedProvider.getPhone())
                .description(updatedProvider.getDescription())
                .city(updatedProvider.getCity())
                .latitude(updatedProvider.getLatitude())
                .coverImage(updatedProvider.getCoverImage())
                .longitude(updatedProvider.getLongitude())
                .serviceId(updatedProvider.getService().getId())
                .serviceName(updatedProvider.getService().getTitle())
                .build();
    }

    @Override
    public ProviderResponse updateMyProvider(
            CreateProviderRequest request
    ) {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username =
                authentication.getName();

        Provider provider =
                providerRepository
                        .findByUserUsername(
                                username
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Provider not found"
                                ));

        ServiceEntity service =
                serviceRepository.findById(
                                request.getServiceId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Service not found"
                                ));

        provider.setName(
                request.getName()
        );

        provider.setPhone(
                request.getPhone()
        );

        provider.setDescription(
                request.getDescription()
        );

        provider.setCity(
                request.getCity()
        );

        provider.setLatitude(
                request.getLatitude()
        );

        provider.setLongitude(
                request.getLongitude()
        );

        provider.setService(
                service
        );

        Provider updatedProvider =
                providerRepository.save(
                        provider
                );

        return ProviderResponse.builder()
                .id(updatedProvider.getId())
                .name(updatedProvider.getName())
                .phone(updatedProvider.getPhone())
                .description(updatedProvider.getDescription())
                .city(updatedProvider.getCity())
                .latitude(updatedProvider.getLatitude())
                .longitude(updatedProvider.getLongitude())
                .coverImage(updatedProvider.getCoverImage())
                .serviceId(updatedProvider.getService().getId())
                .serviceName(updatedProvider.getService().getTitle())
                .build();
    }

    @Override
    public void deleteProvider(Long id) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        providerRepository.delete(provider);
    }

    @Override
    public List<ProviderResponse> getProvidersByCity(String city) {

        return providerRepository.findByCity(city)
                .stream()
                .map(provider -> ProviderResponse.builder()
                        .id(provider.getId())
                        .name(provider.getName())
                        .phone(provider.getPhone())
                        .description(provider.getDescription())
                        .city(provider.getCity())
                        .latitude(provider.getLatitude())
                        .coverImage(provider.getCoverImage())
                        .longitude(provider.getLongitude())
                        .serviceId(provider.getService().getId())
                        .serviceName(provider.getService().getTitle())
                        .build())
                .toList();
    }

    @Override
    public List<ProviderResponse> getProvidersByServiceId(Long serviceId) {

        return providerRepository.findByServiceId(serviceId)
                .stream()
                .map(provider -> ProviderResponse.builder()
                        .id(provider.getId())
                        .name(provider.getName())
                        .phone(provider.getPhone())
                        .description(provider.getDescription())
                        .city(provider.getCity())
                        .latitude(provider.getLatitude())
                        .coverImage(provider.getCoverImage())
                        .longitude(provider.getLongitude())
                        .serviceId(provider.getService().getId())
                        .serviceName(provider.getService().getTitle())
                        .build())
                .toList();
    }

    @Override
    public ProviderResponse getMyProvider() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username =
                authentication.getName();

        Provider provider =
                providerRepository
                        .findByUserUsername(
                                username
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Provider not found"
                                ));

        return ProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .phone(provider.getPhone())
                .description(provider.getDescription())
                .city(provider.getCity())
                .latitude(provider.getLatitude())
                .coverImage(provider.getCoverImage())
                .longitude(provider.getLongitude())
                .serviceId(provider.getService().getId())
                .serviceName(provider.getService().getTitle())
                .build();
    }

    @Override
    public ProviderResponse uploadCoverImage(
            Long providerId,
            MultipartFile image
    ) {

        Provider provider = providerRepository.findById(providerId)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        try {

            String fileName =
                    UUID.randomUUID() +
                            "_" +
                            image.getOriginalFilename();

            String uploadDir =
                    System.getProperty("user.dir")
                            + "/uploads/providers/";

            System.out.println(uploadDir);

            File directory =
                    new File(uploadDir);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            File destination =
                    new File(directory, fileName);

            image.transferTo(destination);

            provider.setCoverImage(
                    "/uploads/providers/" + fileName
            );

            Provider updatedProvider =
                    providerRepository.save(provider);

            return ProviderResponse.builder()
                    .id(updatedProvider.getId())
                    .name(updatedProvider.getName())
                    .phone(updatedProvider.getPhone())
                    .description(updatedProvider.getDescription())
                    .city(updatedProvider.getCity())
                    .latitude(updatedProvider.getLatitude())
                    .longitude(updatedProvider.getLongitude())
                    .coverImage(updatedProvider.getCoverImage())
                    .serviceId(updatedProvider.getService().getId())
                    .serviceName(updatedProvider.getService().getTitle())
                    .build();

        } catch (IOException e) {

            e.printStackTrace();

            throw new RuntimeException(
                    e.getMessage()
            );
        }
    }
    @Override
    public ProviderImageResponse uploadGalleryImage(
            Long providerId,
            MultipartFile image
    ) {

        Provider provider =
                providerRepository.findById(providerId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Provider not found"
                                ));

        try {

            String fileName =
                    UUID.randomUUID() +
                            "_" +
                            image.getOriginalFilename();

            String uploadDir =
                    System.getProperty("user.dir")
                            + "/uploads/providers/gallery/";

            File directory =
                    new File(uploadDir);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            File destination =
                    new File(directory, fileName);

            image.transferTo(destination);

            ProviderImage providerImage =
                    ProviderImage.builder()
                            .imageUrl(
                                    "/uploads/providers/gallery/"
                                            + fileName
                            )
                            .provider(provider)
                            .build();

            ProviderImage savedImage =
                    providerImageRepository.save(
                            providerImage
                    );

            return ProviderImageResponse.builder()
                    .id(savedImage.getId())
                    .imageUrl(savedImage.getImageUrl())
                    .build();

        } catch (IOException e) {

            throw new RuntimeException(
                    e.getMessage()
            );
        }
    }

    @Override
    public List<ProviderImageResponse> getProviderImages(
            Long providerId
    ) {

        return providerImageRepository
                .findByProviderId(providerId)
                .stream()
                .map(image ->
                        ProviderImageResponse.builder()
                                .id(image.getId())
                                .imageUrl(
                                        image.getImageUrl()
                                )
                                .build()
                )
                .toList();
    }


}