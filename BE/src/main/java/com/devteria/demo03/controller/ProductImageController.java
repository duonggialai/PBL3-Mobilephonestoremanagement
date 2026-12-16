package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.entity.Productimages;
import com.devteria.demo03.service.ProductImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productimages")
@RequiredArgsConstructor
public class ProductImageController {
    private final ProductImageService productImageService;

    @PostMapping
    public ApiResponse<Productimages> addImage(@RequestParam Long productId,
                                               @RequestParam String imageUrl,
                                               @RequestParam(defaultValue = "false") boolean isMain) {
        return new ApiResponse<>(1000, "Image added", productImageService.addImage(productId, imageUrl, isMain));
    }

    @GetMapping("/{productId}")
    public ApiResponse<List<Productimages>> getImages(@PathVariable Long productId) {
        return new ApiResponse<>(1000, "Images fetched", productImageService.getImagesByProduct(productId));
    }

    @PutMapping("/{id}")
    public ApiResponse<Productimages> updateImage(@PathVariable Long id,
                                                  @RequestParam String imageUrl,
                                                  @RequestParam(defaultValue = "false") boolean isMain) {
        return new ApiResponse<>(1000, "Image updated", productImageService.updateImage(id, imageUrl, isMain));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> deleteImage(@PathVariable Long id) {
        productImageService.deleteImage(id);
        return new ApiResponse<>(1000, "Image deleted", null);
    }
}
