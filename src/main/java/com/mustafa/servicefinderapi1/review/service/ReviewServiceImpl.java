package com.mustafa.servicefinderapi1.review.service;

import com.mustafa.servicefinderapi1.provider.repository.ProviderRepository;
import com.mustafa.servicefinderapi1.review.dto.CreateReviewRequest;
import com.mustafa.servicefinderapi1.review.dto.ReviewResponse;
import com.mustafa.servicefinderapi1.review.repository.ReviewRepository;
import com.mustafa.servicefinderapi1.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.mustafa.servicefinderapi1.provider.entity.Provider;
import com.mustafa.servicefinderapi1.review.entity.Review;
import com.mustafa.servicefinderapi1.user.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProviderRepository providerRepository;
    private final UserRepository userRepository;

    @Override
    public ReviewResponse createOrUpdateReview(
            CreateReviewRequest request
    ) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Provider provider = providerRepository.findById(
                        request.getProviderId()
                )
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        Optional<Review> existingReview =
                reviewRepository.findByUserIdAndProviderId(
                        user.getId(),
                        provider.getId()
                );

        Review review;

        if (existingReview.isPresent()) {

            review = existingReview.get();

            review.setRating(request.getRating());
            review.setComment(request.getComment());

        } else {

            review = Review.builder()
                    .rating(request.getRating())
                    .comment(request.getComment())
                    .provider(provider)
                    .user(user)
                    .build();
        }

        Review savedReview =
                reviewRepository.save(review);

        return ReviewResponse.builder()
                .id(savedReview.getId())
                .rating(savedReview.getRating())
                .comment(savedReview.getComment())
                .providerId(provider.getId())
                .providerName(provider.getName())
                .userId(user.getId())
                .username(user.getUsername())
                .build();
    }

    @Override
    public List<ReviewResponse> getReviewsByProvider(
            Long providerId
    ) {

        List<Review> reviews =
                reviewRepository.findByProviderId(providerId);

        return reviews.stream()
                .map(review -> ReviewResponse.builder()
                        .id(review.getId())
                        .rating(review.getRating())
                        .comment(review.getComment())
                        .providerId(review.getProvider().getId())
                        .providerName(review.getProvider().getName())
                        .userId(review.getUser().getId())
                        .username(review.getUser().getUsername())
                        .build())
                .toList();
    }

    @Override
    public Double getAverageRating(Long providerId) {

        Double average =
                reviewRepository.getAverageRating(providerId);

        return average != null ? average : 0.0;
    }

    @Override
    public void deleteReview(Long reviewId) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() ->
                        new RuntimeException("Review not found"));

        reviewRepository.delete(review);
    }
}