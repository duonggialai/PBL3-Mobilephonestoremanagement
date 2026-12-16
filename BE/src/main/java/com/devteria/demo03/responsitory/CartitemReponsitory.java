package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Cartitems;
import com.devteria.demo03.entity.Products;
import com.devteria.demo03.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartitemReponsitory extends JpaRepository<Cartitems, Long> {
    List<Cartitems> findByUser(Users user);
    Optional<Cartitems> findByUserAndProduct(Users user, Products product);
}
