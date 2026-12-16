package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.CreateShippingRequest;
import com.devteria.demo03.entity.Orders;
import com.devteria.demo03.entity.Shipping;
import com.devteria.demo03.responsitory.OrderReponsitory;
import com.devteria.demo03.responsitory.ShippingReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShippingService {

    @Autowired
    private ShippingReponsitory shippingRepository;

    @Autowired
    private OrderReponsitory orderRepository;

    public Shipping createShipping(CreateShippingRequest request) {
        Orders order = orderRepository.findById(request.getOrderid())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Shipping shipping = new Shipping();
        shipping.setOrder(order);
        shipping.setEstimateddeliverydate(request.getEstimateddeliverydate());
        shipping.setShippingstatus(request.getShippingStatus());
        shipping.setTrackingnumber(request.getTrackingNumber());

        return shippingRepository.save(shipping);
    }

    public List<Shipping> getAll() {
        return shippingRepository.findAll();
    }

    public Shipping updateShipping(Long id, CreateShippingRequest request) {
        Shipping shipping = shippingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipping not found"));

        if (request.getShippingStatus() != null)
            shipping.setEstimateddeliverydate(request.getEstimateddeliverydate());

        if (request.getShippingStatus() != null)
            shipping.setShippingstatus(request.getShippingStatus());

        if (request.getTrackingNumber() != null)
            shipping.setTrackingnumber(request.getTrackingNumber());

        return shippingRepository.save(shipping);
    }

    public void deleteShipping(Long id) {
        if (!shippingRepository.existsById(id)) {
            throw new RuntimeException("Shipping not found");
        }
        shippingRepository.deleteById(id);
    }
}
