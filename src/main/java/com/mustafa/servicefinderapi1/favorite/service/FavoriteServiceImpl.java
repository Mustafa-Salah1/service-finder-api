package com.mustafa.servicefinderapi1.favorite.service;

import com.mustafa.servicefinderapi1.favorite.dto.FavoriteResponse;
import com.mustafa.servicefinderapi1.favorite.entity.Favorite;
import com.mustafa.servicefinderapi1.favorite.repository.FavoriteRepository;
import com.mustafa.servicefinderapi1.provider.entity.Provider;
import com.mustafa.servicefinderapi1.provider.repository.ProviderRepository;
import com.mustafa.servicefinderapi1.user.entity.User;
import com.mustafa.servicefinderapi1.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final ProviderRepository providerRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    @Override
    public void addFavorite(Long providerId) {

        User user = getCurrentUser();

        Provider provider = providerRepository.findById(providerId)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        boolean exists = favoriteRepository
                .findByUserIdAndProviderId(
                        user.getId(),
                        providerId
                )
                .isPresent();

        if (exists) {
            return;
        }

        Favorite favorite = Favorite.builder()
                .user(user)
                .provider(provider)
                .build();

        favoriteRepository.save(favorite);
    }

    @Override
    public void removeFavorite(Long providerId) {

        User user = getCurrentUser();

        Favorite favorite = favoriteRepository
                .findByUserIdAndProviderId(
                        user.getId(),
                        providerId
                )
                .orElseThrow(() ->
                        new RuntimeException("Favorite not found"));

        favoriteRepository.delete(favorite);
    }

    @Override
    public List<FavoriteResponse> getMyFavorites() {

        User user = getCurrentUser();

        return favoriteRepository
                .findByUserId(user.getId())
                .stream()
                .map(favorite ->
                        FavoriteResponse.builder()
                                .id(favorite.getId())
                                .providerId(
                                        favorite.getProvider().getId()
                                )
                                .providerName(
                                        favorite.getProvider().getName()
                                )
                                .serviceName(
                                        favorite.getProvider()
                                                .getService()
                                                .getTitle()
                                )
                                .city(
                                        favorite.getProvider().getCity()
                                )
                                .coverImage(
                                        favorite.getProvider()
                                                .getCoverImage()
                                )
                                .build()
                )
                .toList();
    }

    @Override
    public boolean isFavorite(Long providerId) {

        User user = getCurrentUser();

        return favoriteRepository
                .findByUserIdAndProviderId(
                        user.getId(),
                        providerId
                )
                .isPresent();
    }
}