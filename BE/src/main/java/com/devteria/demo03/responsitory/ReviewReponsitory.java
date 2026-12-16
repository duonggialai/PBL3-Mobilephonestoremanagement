package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Products;
import com.devteria.demo03.entity.Reviews;
import com.devteria.demo03.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewReponsitory extends JpaRepository<Reviews, Long> {
    List<Reviews> findByProductId(Long productId);
    Optional<Reviews> findByUserAndProduct(Users user, Products product);

}
