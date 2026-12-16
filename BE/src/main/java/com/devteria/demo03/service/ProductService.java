package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.ProductCreateRequest;
import com.devteria.demo03.dto.request.ProductUpdateRequest;
import com.devteria.demo03.entity.Products;
import com.devteria.demo03.entity.Suppliers;
import com.devteria.demo03.responsitory.ProductReponsitory;
import com.devteria.demo03.responsitory.SupplierReponsitory;
import org.aspectj.runtime.internal.Conversions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductReponsitory productReponsitory;
    @Autowired
    private SupplierReponsitory supplierReponsitory;
    public List<Products> getProducts() {
        return productReponsitory.findAll();
    }

    public Products getProduct(Long productsId){
        return productReponsitory.findById(productsId).orElseThrow(()
                -> new RuntimeException("Products not found"));
    }
    @PreAuthorize("hasRole('ADMIN')")
    public Products createProduct(ProductCreateRequest request){
        Products products = new Products();
        products.setCreated_by(request.getCreated_by());
        products.setBluetooth(request.getBluetooth());
        products.setCpu(request.getCpu());
        products.setBattery(request.getBattery());
        products.setDescription(request.getDescription());
        products.setFront_camera(request.getFront_camera());
        products.setCreated_date(request.getCreated_date());
        products.setColor(request.getColor());
        products.setMain_image_url(request.getMain_image_url());
        products.setModified_by(request.getModified_by());
        products.setName(request.getName());
        products.setPrice(request.getPrice());
        products.setQuantity(request.getQuantity());
        products.setRam(request.getRam());
        products.setRear_camera(request.getRear_camera());
        products.setModified_date(request.getModified_date());
        products.setSim_slot(request.getSim_slot());
        products.setWeight(request.getWeight());
        products.setStatus(request.getStatus());
        products.setScreen(request.getScreen());
        products.setWarranty(request.getWarranty());
        products.setTotal_rating(request.getTotal_rating());
        products.setTotal_sold(request.getTotal_sold());
        products.setRom(request.getRom());
        products.setCategoryid(request.getCategoryid());
        Suppliers supplier = supplierReponsitory.findById(Conversions.longValue(request.getSupplierid()))
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        products.setSupplier(supplier);

        return productReponsitory.save(products);
    }
    @PreAuthorize("hasRole('ADMIN')")
    public Products EditProduct(Long productsId, ProductUpdateRequest request){
        Products products= getProduct(productsId);
        products.setCreated_by(request.getCreated_by());
        products.setBluetooth(request.getBluetooth());
        products.setCpu(request.getCpu());
        products.setBattery(request.getBattery());
        products.setDescription(request.getDescription());
        products.setFront_camera(request.getFront_camera());
        products.setCreated_date(request.getCreated_date());
        products.setColor(request.getColor());
        products.setMain_image_url(request.getMain_image_url());
        products.setModified_by(request.getModified_by());
        products.setName(request.getName());
        products.setPrice(request.getPrice());
        products.setQuantity(request.getQuantity());
        products.setRam(request.getRam());
        products.setRear_camera(request.getRear_camera());
        products.setModified_date(request.getModified_date());
        products.setSim_slot(request.getSim_slot());
        products.setWeight(request.getWeight());
        products.setStatus(request.getStatus());
        products.setScreen(request.getScreen());
        Suppliers supplier = supplierReponsitory.findById(Conversions.longValue(request.getSupplierid()))
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        products.setSupplier(supplier);
        products.setWarranty(request.getWarranty());
        products.setTotal_rating(request.getTotal_rating());
        products.setTotal_sold(request.getTotal_sold());
        products.setRom(request.getRom());
        products.setCategoryid(request.getCategoryid());
        return productReponsitory.save(products);
    }

    public void deleteProduct(Long id) {
        Products product = productReponsitory.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        productReponsitory.delete(product);
    }


}