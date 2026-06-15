package com.mustafa.servicefinderapi1.favorite.repository;

import com.mustafa.servicefinderapi1.favorite.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository
        extends JpaRepository<Favorite, Long> {

    List<Favorite> findByUserId(Long userId);

    Optional<Favorite> findByUserIdAndProviderId(
            Long userId,
            Long providerId
    );
}