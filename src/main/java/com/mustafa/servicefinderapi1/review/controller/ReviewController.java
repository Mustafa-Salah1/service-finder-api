package com.mustafa.servicefinderapi1.review.controller;

import com.mustafa.servicefinderapi1.review.dto.CreateReviewRequest;
import com.mustafa.servicefinderapi1.review.dto.ReviewResponse;
import com.mustafa.servicefinderapi1.review.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ReviewResponse createOrUpdateReview(
            @Valid @RequestBody CreateReviewRequest request
    ) {
        return reviewService.createOrUpdateReview(request);
    }

    @GetMapping("/provider/{providerId}")
    public List<ReviewResponse> getReviewsByProvider(
            @PathVariable Long providerId
    ) {
        return reviewService.getReviewsByProvider(
                providerId
        );
    }

    @GetMapping("/provider/{providerId}/average")
    public Double getAverageRating(
            @PathVariable Long providerId
    ) {
        return reviewService.getAverageRating(
                providerId
        );
    }

    @DeleteMapping("/{reviewId}")
    public void deleteReview(
            @PathVariable Long reviewId
    ) {
        reviewService.deleteReview(reviewId);
    }
}