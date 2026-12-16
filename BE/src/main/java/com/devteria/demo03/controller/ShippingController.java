package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.CreateShippingRequest;
import com.devteria.demo03.entity.Shipping;
import com.devteria.demo03.service.ShippingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipping")
public class ShippingController {

    @Autowired
    private ShippingService shippingService;

    // POST: Thêm phương thức vận chuyển (admin)
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateShippingRequest request) {
        Shipping shipping = shippingService.createShipping(request);
        return ResponseEntity.ok(new ApiResponse<>(1000, "Created successfully", shipping));
    }

    // GET: Lấy danh sách phương thức vận chuyển
    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(1000, "Fetched successfully", shippingService.getAll()));
    }

    // PUT: Cập nhật phương thức vận chuyển (admin)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CreateShippingRequest request) {
        Shipping updated = shippingService.updateShipping(id, request);
        return ResponseEntity.ok(new ApiResponse<>(1000, "Updated successfully", updated));
    }

    // DELETE: Xóa phương thức vận chuyển (admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        shippingService.deleteShipping(id);
        return ResponseEntity.ok(new ApiResponse<>(1000, "Deleted successfully", null));
    }
}

