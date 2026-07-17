package com.smarteshop.service;

import com.smarteshop.dto.ProductRequestDTO;
import com.smarteshop.entity.Product;

public interface ProductService {
    Product createProduct(ProductRequestDTO requestDTO);
}
