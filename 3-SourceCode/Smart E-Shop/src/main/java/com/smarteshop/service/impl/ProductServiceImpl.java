package com.smarteshop.service.impl;

import com.smarteshop.dto.ProductRequestDTO;
import com.smarteshop.entity.Product;
import com.smarteshop.repository.ProductRepository;
import com.smarteshop.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public Product createProduct(ProductRequestDTO requestDTO) {
        // Ánh xạ DTO sang Entity.
        // Đảm bảo không lộ chi tiết logic nghiệp vụ ra bên ngoài Controller
        Product product = new Product();
        product.setName(requestDTO.getName());
        product.setDescription(requestDTO.getDescription());
        product.setPrice(requestDTO.getPrice());
        product.setStockQuantity(requestDTO.getStockQuantity());
        
        return productRepository.save(product);
    }
}
