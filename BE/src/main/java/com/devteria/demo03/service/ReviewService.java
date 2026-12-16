package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.CreateReviewRequest;
import com.devteria.demo03.entity.Products;
import com.devteria.demo03.entity.Reviews;
import com.devteria.demo03.entity.Users;
import com.devteria.demo03.responsitory.ProductReponsitory;
import com.devteria.demo03.responsitory.ReviewReponsitory;
import com.devteria.demo03.responsitory.UserReponsitory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewReponsitory reviewRepository;
    private final ProductReponsitory productRepository;
    private final UserReponsitory userRepository;

    public Reviews createReview(CreateReviewRequest request, String username) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // chuyen sang toString, xem lai cho nay
        Products product = productRepository.findById(request.getProductid())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // ✅ Kiểm tra user đã review sản phẩm này chưa
        Optional<Reviews> existingReview = reviewRepository.findByUserAndProduct(user, product);
        if (existingReview.isPresent()) {
            log.info("Da binh luan san pham nay roi ");
            throw new RuntimeException("You have already reviewed this product");
        }

        Reviews review = new Reviews();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setReviewdate(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    public List<Reviews> getReviewsByProduct(Long productId) {
        return reviewRepository.findByProductId(productId);
    }


    public Reviews updateReview(Long reviewId, CreateReviewRequest request, String username) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Reviews review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        String temp = String.valueOf(review.getUser().getId());
        if (!temp.equals(String.valueOf(user.getId()))) {
            throw new RuntimeException("You are not allowed to edit this review");
        }
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setReviewdate(LocalDateTime.now()); // cập nhật lại thời gian sửa

        return reviewRepository.save(review);
    }
    //Xoa reviews
    public void deleteReview(Long reviewId, String username) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Reviews review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        String temp = String.valueOf(review.getUser().getId());
        if (!temp.equals(String.valueOf(user.getId()))) {
            throw new RuntimeException("You are not allowed to edit this review");
        }

        reviewRepository.delete(review);
    }


}

