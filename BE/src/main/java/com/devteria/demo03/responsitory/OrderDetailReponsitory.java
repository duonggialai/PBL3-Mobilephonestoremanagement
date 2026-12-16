package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Orderdetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderDetailReponsitory extends JpaRepository<Orderdetails,Long> {
    List<Orderdetails> findByOrderId(Long orderId);
}
