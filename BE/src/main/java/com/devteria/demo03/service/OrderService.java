package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.CreateOrderRequest;
import com.devteria.demo03.entity.Orderdetails;
import com.devteria.demo03.entity.Orders;
import com.devteria.demo03.entity.Products;
import com.devteria.demo03.entity.Users;
import com.devteria.demo03.responsitory.OrderDetailReponsitory;
import com.devteria.demo03.responsitory.OrderReponsitory;
import com.devteria.demo03.responsitory.ProductReponsitory;
import com.devteria.demo03.responsitory.UserReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class OrderService {

    @Autowired
    private OrderReponsitory orderRepository;

    @Autowired
    private OrderDetailReponsitory orderDetailRepository;

    @Autowired
    private ProductReponsitory productRepository;

    @Autowired
    private UserReponsitory userRepository;

    public Orders createOrder(CreateOrderRequest request, String username) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Orders order = new Orders();
        order.setUser(user);
        order.setOrderdate(LocalDateTime.now());
        order.setShippingaddress(request.getShippingaddress());
        order.setPaymentmethod(request.getPaymentmethod());
        order.setStatus("pending");

        List<Orderdetails> details = new ArrayList<>();
        long totalAmount = 0;

        for (CreateOrderRequest.OrderItem itemReq : request.getItems()) {
            Products product = productRepository.findById(itemReq.getProductid())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            long price = product.getPrice();

            Orderdetails detail = new Orderdetails();
            detail.setProduct(product);
            detail.setQuantity(itemReq.getQuantity());
            detail.setPrice(price);
            detail.setOrder(order);

            totalAmount += price * itemReq.getQuantity();
            details.add(detail);
        }

        order.setTotalamount(totalAmount);

        // Lưu order trước để có ID
        order = orderRepository.save(order);

        // Gán order vào từng order detail rồi lưu
        for (Orderdetails detail : details) {
            detail.setOrder(order);
        }

        orderDetailRepository.saveAll(details);
        order.setDetails(details); // Gán ngược nếu bạn cần trả ra

        return order;
    }

    public List<Orders> getOrdersByUser(String username) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByUser(user);
    }

    public Orders cancelOrder( Long orderId, String username) {
        // Tìm user theo username
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Tìm đơn hàng theo ID và user (đảm bảo user chỉ hủy đơn của mình)
        Orders order = orderRepository.findByIdAndUser(orderId, user)
                .orElseThrow(() -> new RuntimeException("Order not found or not belong to user"));

        if (!order.getStatus().equalsIgnoreCase("pending")) {
            throw new RuntimeException("Only pending orders can be cancelled");
        }

        order.setStatus("cancelled");
        return orderRepository.save(order);
    }

    public List<Orders> getAllOrders() { return orderRepository.findAll(); }

    public Orders changeStatus(Long id, String expected, String next) {
        Orders order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        if (!expected.equalsIgnoreCase(order.getStatus())) throw new IllegalStateException("Invalid order status");
        order.setStatus(next);
        return orderRepository.save(order);
    }

}
