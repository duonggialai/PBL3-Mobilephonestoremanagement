package com.devteria.demo03.controller;

import com.devteria.demo03.entity.Orderdetails;
import com.devteria.demo03.responsitory.OrderDetailReponsitory;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import com.devteria.demo03.responsitory.OrderReponsitory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;

@RestController
    @RequestMapping("/orderdetails")
@RequiredArgsConstructor
public class OrderDetailController {

    private final OrderDetailReponsitory orderDetailRepository;
    private final OrderReponsitory orderRepository;

    @GetMapping("/{orderId}")
    public ResponseEntity<List<Orderdetails>> getOrderDetails(@PathVariable Long orderId, Authentication authentication) {
        var order = orderRepository.findById(orderId).orElseThrow(() -> new IllegalArgumentException("Order not found"));
        if (!order.getUser().getUsername().equals(authentication.getName()) &&
                authentication.getAuthorities().stream().noneMatch(a -> a.getAuthority().equals("ROLE_ADMIN")))
            throw new AccessDeniedException("Not your order");
        List<Orderdetails> details = orderDetailRepository.findByOrderId(orderId);
        return ResponseEntity.ok(details);
    }
}
