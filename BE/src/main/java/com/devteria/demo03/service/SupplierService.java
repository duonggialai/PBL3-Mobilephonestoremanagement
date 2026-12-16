package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.SupplierRequest;
import com.devteria.demo03.entity.Suppliers;
import com.devteria.demo03.responsitory.ProductReponsitory;
import com.devteria.demo03.responsitory.SupplierReponsitory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
public class SupplierService {
    private final SupplierReponsitory supplierRepository;
    private final ProductReponsitory productRepository; // Nếu có

    public Suppliers create(SupplierRequest request) {
        if (supplierRepository.existsBySuppliername(request.getSuppliername())) {
            throw new RuntimeException("Supplier already exists");
        }

        Suppliers supplier = new Suppliers();
        supplier.setSuppliername(request.getSuppliername());
        supplier.setContactemail(request.getContactemail());
        supplier.setContactphone(request.getContactphone());
        supplier.setDescription(request.getDescription());

        return supplierRepository.save(supplier);
    }

    public List<Suppliers> getAll() {
        return supplierRepository.findAll();
    }

    public Suppliers getById(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
    }

    public Suppliers update(Long id, SupplierRequest request) {
        Suppliers supplier = getById(id);
        supplier.setSuppliername(request.getSuppliername());
        supplier.setContactemail(request.getContactemail());
        supplier.setContactphone(request.getContactphone());
        supplier.setDescription(request.getDescription());

        return supplierRepository.save(supplier);
    }

    public void delete(Long id) {
        Suppliers supplier = getById(id);

        // Kiểm tra ràng buộc: có sản phẩm nào đang dùng không?
        if (productRepository.existsBySupplierId(supplier.getId())) {
            throw new RuntimeException("Cannot delete supplier that has products.");
        }

        supplierRepository.delete(supplier);
    }
}
