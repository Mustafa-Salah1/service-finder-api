package com.mustafa.servicefinderapi1.review.service;

import com.mustafa.servicefinderapi1.review.dto.CreateReviewRequest;
import com.mustafa.servicefinderapi1.review.dto.ReviewResponse;
import java.util.List;
public interface ReviewService {

    ReviewResponse createOrUpdateReview(
            CreateReviewRequest request
    );

    List<ReviewResponse> getReviewsByProvider(
            Long providerId
    );

    Double getAverageRating(Long providerId);
    void deleteReview(Long reviewId);
}