package com.mustafa.servicefinderapi1.review.repository;

import com.mustafa.servicefinderapi1.review.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    Optional<Review> findByUserIdAndProviderId(
            Long userId,
            Long providerId
    );

    List<Review> findByProviderId(Long providerId);

    @Query("""
       SELECT AVG(r.rating)
       FROM Review r
       WHERE r.provider.id = :providerId
       """)
    Double getAverageRating(Long providerId);
}