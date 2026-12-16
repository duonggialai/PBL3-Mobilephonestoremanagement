package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductReponsitory extends JpaRepository<Products,Long> {
    boolean existsBySupplierId(Long supplierId); // nếu có cột supplier_id
}
