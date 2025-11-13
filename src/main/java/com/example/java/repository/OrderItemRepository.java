package com.example.java.repository;

import com.example.java.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    List<OrderItem> findByOrder_OrderId(Long orderId);
    
    @Query("SELECT oi FROM OrderItem oi WHERE oi.order.orderId = :orderId")
    List<OrderItem> findByOrderId(@Param("orderId") Long orderId);
    
    @Query("SELECT oi FROM OrderItem oi WHERE oi.product.productId = :productId")
    List<OrderItem> findByProductId(@Param("productId") Long productId);
      @Query("SELECT oi FROM OrderItem oi JOIN FETCH oi.product p")
    List<OrderItem> findAllWithProducts();

    // 🟢 Lọc theo email người mua (qua bảng Order)
    @Query("SELECT oi FROM OrderItem oi JOIN FETCH oi.product p JOIN oi.order o WHERE o.email = :email")
    List<OrderItem> findByCustomerEmail(String email);
}









