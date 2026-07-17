package com.smarteshop.service.impl;

import com.smarteshop.dto.ProductRequestDTO;
import com.smarteshop.entity.Product;
import com.smarteshop.repository.ProductRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository; // Bắt buộc Mock DB Call theo tiêu chuẩn

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    @DisplayName("Create Product - Happy Path: Lưu thành công và trả về Product")
    void createProduct_ValidRequest_ReturnsSavedProduct() {
        // 1. Arrange (Chuẩn bị dữ liệu)
        ProductRequestDTO requestDTO = new ProductRequestDTO();
        requestDTO.setName("Laptop Gaming");
        requestDTO.setDescription("Laptop siêu mạnh");
        requestDTO.setPrice(new BigDecimal("1500.00"));
        requestDTO.setStockQuantity(10);

        Product savedProduct = new Product();
        savedProduct.setProductId(1);
        savedProduct.setName("Laptop Gaming");
        savedProduct.setDescription("Laptop siêu mạnh");
        savedProduct.setPrice(new BigDecimal("1500.00"));
        savedProduct.setStockQuantity(10);

        // Giả lập hành vi của Repository, không gọi xuống DB thật
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // 2. Act (Thực thi)
        Product result = productService.createProduct(requestDTO);

        // 3. Assert (Kiểm chứng kết quả)
        assertNotNull(result, "Sản phẩm trả về không được null");
        assertEquals(1, result.getProductId(), "ID sản phẩm không khớp");
        assertEquals("Laptop Gaming", result.getName(), "Tên sản phẩm không khớp");
        
        // Đảm bảo hàm save của Repository được gọi đúng 1 lần duy nhất
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("Create Product - Exception Path: Ném lỗi khi truyền DTO là null")
    void createProduct_NullRequest_ThrowsException() {
        // 1. Arrange (Chuẩn bị dữ liệu)
        ProductRequestDTO requestDTO = null;

        // 2. Act & 3. Assert (Thực thi & Kiểm chứng exception văng ra)
        assertThrows(NullPointerException.class, () -> {
            productService.createProduct(requestDTO);
        }, "Phải văng lỗi NullPointerException khi requestDTO là null do truy cập thuộc tính của null object");
        
        // Đảm bảo DB không bao giờ bị gọi nếu có lỗi xảy ra trước đó
        verify(productRepository, never()).save(any());
    }
}
