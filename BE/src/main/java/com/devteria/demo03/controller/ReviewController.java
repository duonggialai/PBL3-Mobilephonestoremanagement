package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.CreateReviewRequest;
import com.devteria.demo03.entity.Reviews;
import com.devteria.demo03.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<?> createReview(@RequestBody CreateReviewRequest request,
                                          Authentication authentication) {
        String username = authentication.getName();
        Reviews review = reviewService.createReview(request, username);
        return ResponseEntity.ok(ApiResponse.builder()
                .result(200)
                .message("Review added successfully")
                .result(review)
                .build());
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<?> getReviewsByProduct(@PathVariable Long productId) {
        List<Reviews> reviews = reviewService.getReviewsByProduct(productId);
        return ResponseEntity.ok(ApiResponse.builder()
                .result(200)
                .message("Reviews fetched successfully")
                .result(reviews)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateReview(@PathVariable("id") Long reviewId,
                                          @RequestBody CreateReviewRequest request,
                                          Authentication authentication) {
        String username = authentication.getName();
        Reviews updatedReview = reviewService.updateReview(reviewId, request, username);

        return ResponseEntity.ok(ApiResponse.builder()
                .result(200)
                .message("Review updated successfully")
                .result(updatedReview)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReview(@PathVariable("id") Long reviewId,
                                          Authentication authentication) {
        String username = authentication.getName();
        reviewService.deleteReview(reviewId, username);

        return ResponseEntity.ok(ApiResponse.builder()
                .result(200)
                .message("Review deleted successfully")
                .result(null)
                .build());
    }


}

