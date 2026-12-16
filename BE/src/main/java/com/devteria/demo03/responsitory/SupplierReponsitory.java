package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Suppliers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierReponsitory extends JpaRepository<Suppliers, Long> {
    boolean existsBySuppliername(String suppliername);
}
