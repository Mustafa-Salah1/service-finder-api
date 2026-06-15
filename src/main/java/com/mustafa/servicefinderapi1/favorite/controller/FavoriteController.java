package com.mustafa.servicefinderapi1.favorite.controller;

import com.mustafa.servicefinderapi1.favorite.dto.FavoriteResponse;
import com.mustafa.servicefinderapi1.favorite.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping("/{providerId}")
    public void addFavorite(
            @PathVariable Long providerId
    ) {
        favoriteService.addFavorite(providerId);
    }

    @DeleteMapping("/{providerId}")
    public void removeFavorite(
            @PathVariable Long providerId
    ) {
        favoriteService.removeFavorite(providerId);
    }

    @GetMapping("/my")
    public List<FavoriteResponse> getMyFavorites() {
        return favoriteService.getMyFavorites();
    }

    @GetMapping("/check/{providerId}")
    public boolean isFavorite(
            @PathVariable Long providerId
    ) {
        return favoriteService.isFavorite(providerId);
    }
}