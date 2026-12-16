package com.devteria.demo03.service;

import com.devteria.demo03.entity.Orderdetails;
import com.devteria.demo03.responsitory.OrderDetailReponsitory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDetailService {
    private OrderDetailReponsitory orderDetailReponsitory;
    public List<Orderdetails> getDetailsByOrderId(Long orderId) {
        return orderDetailReponsitory.findByOrderId(orderId);
    }
}

