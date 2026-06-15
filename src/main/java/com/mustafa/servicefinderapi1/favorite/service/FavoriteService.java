package com.mustafa.servicefinderapi1.favorite.service;

import com.mustafa.servicefinderapi1.favorite.dto.FavoriteResponse;

import java.util.List;

public interface FavoriteService {

    void addFavorite(Long providerId);

    void removeFavorite(Long providerId);

    List<FavoriteResponse> getMyFavorites();

    boolean isFavorite(Long providerId);
}