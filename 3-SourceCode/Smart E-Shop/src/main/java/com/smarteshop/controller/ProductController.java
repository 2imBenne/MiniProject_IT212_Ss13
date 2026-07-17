package com.smarteshop.controller;

import com.smarteshop.dto.ProductRequestDTO;
import com.smarteshop.entity.Product;
import com.smarteshop.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequestDTO requestDTO) {
        // Controller hoàn toàn sạch (Clean Code), không chứa bất kỳ logic tính toán hay map dữ liệu nào
        Product createdProduct = productService.createProduct(requestDTO);
        
        // Trả về HTTP 201 Created cùng với data chuẩn REST
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }
}
