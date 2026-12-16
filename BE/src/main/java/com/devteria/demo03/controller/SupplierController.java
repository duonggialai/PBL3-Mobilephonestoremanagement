package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.SupplierRequest;
import com.devteria.demo03.entity.Suppliers;
import com.devteria.demo03.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/suppliers")
@RequiredArgsConstructor
public class SupplierController {
    private final SupplierService supplierService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody SupplierRequest request) {
        Suppliers s = supplierService.create(request);
        return ResponseEntity.ok(new ApiResponse(200, "Supplier created", s));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(new ApiResponse(200, "List suppliers", supplierService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse(200, "Supplier found", supplierService.getById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SupplierRequest request) {
        return ResponseEntity.ok(new ApiResponse(200, "Supplier updated", supplierService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        supplierService.delete(id);
        return ResponseEntity.ok(new ApiResponse(200, "Supplier deleted", null));
    }
}

