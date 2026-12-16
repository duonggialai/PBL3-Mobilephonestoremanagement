package com.devteria.demo03.service;

import com.devteria.demo03.entity.Productimages;
import com.devteria.demo03.entity.Products;
import com.devteria.demo03.responsitory.ProductImageReponsitory;
import com.devteria.demo03.responsitory.ProductReponsitory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductImageService {
    private final ProductImageReponsitory productImageRepository;
    private final ProductReponsitory productsRepository;

    public Productimages addImage(Long productId, String imageUrl, boolean isMain) {
        Products product = productsRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        Productimages image = Productimages.builder()
                .imageurl(imageUrl)
                .ismain(isMain)
                .product(product)
                .build();
        return productImageRepository.save(image);
    }

    public List<Productimages> getImagesByProduct(Long productId) {
        return productImageRepository.findByProductId(productId);
    }

    public Productimages updateImage(Long id, String imageUrl, boolean isMain) {
        Productimages image = productImageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        image.setImageurl(imageUrl);
        image.setIsmain(isMain);
        return productImageRepository.save(image);
    }

    public void deleteImage(Long id) {
        productImageRepository.deleteById(id);
    }
}