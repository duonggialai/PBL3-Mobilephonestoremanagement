package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Orders;
import com.devteria.demo03.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderReponsitory extends JpaRepository<Orders,Long> {
    List<Orders> findByUser(Users users);
    Optional<Orders> findByIdAndUser(Long id, Users user);

}
