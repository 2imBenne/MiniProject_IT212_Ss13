package com.smarteshop.repository;

import com.smarteshop.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    // Sử dụng EntityGraph để lấy User kèm theo Role trong 1 câu query (Giải quyết N+1)
    @EntityGraph(attributePaths = {"role"})
    Optional<User> findWithRoleByEmail(String email);
    
    @EntityGraph(attributePaths = {"role"})
    Optional<User> findWithRoleByUserId(Integer userId);
}
