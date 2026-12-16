package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Productimages;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductImageReponsitory extends JpaRepository<Productimages, Long> {
    List<Productimages> findByProductId(Long productId);
}