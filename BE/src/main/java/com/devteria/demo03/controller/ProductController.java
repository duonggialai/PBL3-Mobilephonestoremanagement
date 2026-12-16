package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.ProductCreateRequest;
import com.devteria.demo03.dto.request.ProductUpdateRequest;
import com.devteria.demo03.entity.Products;
import com.devteria.demo03.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping
    public List<Products> getProducts(){
        return productService.getProducts();
    }
    @GetMapping("/{productsId}")
    public Products getProduct(@PathVariable Long productsId){
        return productService.getProduct(productsId);
    }

    @PostMapping
    public Products createProduct(@RequestBody ProductCreateRequest request){
        return productService.createProduct(request);
    }

    @PutMapping("/{productID}")
    public Products EditProduct(@PathVariable Long productID, @RequestBody ProductUpdateRequest request){
        return productService.EditProduct(productID,request);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(new ApiResponse<>(1000, "Deleted successfully", null));
    }

}
