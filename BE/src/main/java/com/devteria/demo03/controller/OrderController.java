package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.CreateOrderRequest;
import com.devteria.demo03.entity.Orders;
import com.devteria.demo03.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest request,
                                         @AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getSubject(); // hoặc jwt.getClaim("sub")
        Orders order = orderService.createOrder(request, username);
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<?> getOrders(@AuthenticationPrincipal Jwt jwt){
        String username = jwt.getSubject();
        List<Orders> orders = orderService.getOrdersByUser(username);
        return ResponseEntity.ok(orders);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelOrder(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        Orders cancelledOrder = orderService.cancelOrder(id, username);
        return ResponseEntity.ok(cancelledOrder);
    }
    @GetMapping("/AllOrder")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Orders> getAllOrders() { return orderService.getAllOrders(); }

    @PutMapping("/{id}/accept")
    @PreAuthorize("hasRole('ADMIN')")
    public Orders acceptOrder(@PathVariable Long id) { return orderService.changeStatus(id, "pending", "processing"); }

    @PutMapping("/{id}/complete")
    @PreAuthorize("hasRole('ADMIN')")
    public Orders completeOrder(@PathVariable Long id) { return orderService.changeStatus(id, "processing", "shipped"); }
}

