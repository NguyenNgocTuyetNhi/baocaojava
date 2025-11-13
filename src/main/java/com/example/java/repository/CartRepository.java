package com.example.java.repository;

import com.example.java.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    
    List<Cart> findByUserId(Long userId);
    
    @Query("SELECT c FROM Cart c WHERE c.totalPrice > 0")
    List<Cart> findNonEmptyCarts();
}
