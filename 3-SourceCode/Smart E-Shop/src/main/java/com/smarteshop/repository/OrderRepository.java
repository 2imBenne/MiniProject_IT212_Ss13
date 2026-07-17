package com.smarteshop.repository;

import com.smarteshop.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    
    // Sử dụng EntityGraph để lấy Order kèm User và các OrderItems, Product trong 1 câu query (Giải quyết N+1)
    @EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})
    Optional<Order> findWithDetailsByOrderId(Integer orderId);
    
    @EntityGraph(attributePaths = {"orderItems"})
    List<Order> findWithItemsByUser_UserId(Integer userId);
}
