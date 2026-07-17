package com.smarteshop.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smarteshop.dto.ProductRequestDTO;
import com.smarteshop.entity.Product;
import com.smarteshop.service.ProductService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
// Tắt tạm Spring Security Filter để tập trung test luồng logic của Controller (Tránh lỗi 401/403)
@AutoConfigureMockMvc(addFilters = false) 
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ProductService productService; // Bắt buộc Mock Service

    @Test
    @DisplayName("Create Product - Happy Path: DTO hợp lệ trả về HTTP 201 Created")
    void createProduct_ValidDto_ReturnsCreatedStatus() throws Exception {
        // 1. Arrange (Chuẩn bị)
        ProductRequestDTO validDto = new ProductRequestDTO();
        validDto.setName("iPhone 15");
        validDto.setPrice(new BigDecimal("999.99"));
        validDto.setStockQuantity(50);

        Product mockProduct = new Product();
        mockProduct.setProductId(100);
        mockProduct.setName("iPhone 15");
        mockProduct.setPrice(new BigDecimal("999.99"));

        when(productService.createProduct(any(ProductRequestDTO.class))).thenReturn(mockProduct);

        // 2. Act (Thực thi) & 3. Assert (Kiểm chứng)
        mockMvc.perform(post("/api/v1/admin/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validDto)))
                .andExpect(status().isCreated()) // HTTP 201
                .andExpect(jsonPath("$.productId").value(100))
                .andExpect(jsonPath("$.name").value("iPhone 15"));
    }

    @Test
    @DisplayName("Create Product - Edge Case: Tên sản phẩm trống trả về HTTP 400 Bad Request")
    void createProduct_MissingName_ReturnsBadRequest() throws Exception {
        // 1. Arrange (Chuẩn bị)
        ProductRequestDTO invalidDto = new ProductRequestDTO();
        invalidDto.setName(""); // @NotBlank sẽ bắt lỗi này
        invalidDto.setPrice(new BigDecimal("999.99"));
        invalidDto.setStockQuantity(50);

        // 2. Act (Thực thi) & 3. Assert (Kiểm chứng)
        mockMvc.perform(post("/api/v1/admin/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest()); // HTTP 400
    }

    @Test
    @DisplayName("Create Product - Edge Case: Giá sản phẩm âm trả về HTTP 400 Bad Request")
    void createProduct_NegativePrice_ReturnsBadRequest() throws Exception {
        // 1. Arrange (Chuẩn bị)
        ProductRequestDTO invalidDto = new ProductRequestDTO();
        invalidDto.setName("Samsung S24");
        invalidDto.setPrice(new BigDecimal("-100.00")); // @Positive sẽ bắt lỗi này
        invalidDto.setStockQuantity(50);

        // 2. Act (Thực thi) & 3. Assert (Kiểm chứng)
        mockMvc.perform(post("/api/v1/admin/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest()); // HTTP 400
    }
}
