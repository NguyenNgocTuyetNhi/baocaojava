package com.example.java.repository;

import com.example.java.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    List<Order> findByEmail(String email);
    
    List<Order> findByOrderStatus(Order.OrderStatus orderStatus);
    
    @Query("SELECT o FROM Order o WHERE o.email = :email AND o.orderStatus = :status")
    List<Order> findByEmailAndStatus(@Param("email") String email, @Param("status") Order.OrderStatus status);
    
    @Query("SELECT o FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate")
    List<Order> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT o FROM Order o WHERE o.totalAmount >= :minAmount")
    List<Order> findByMinAmount(@Param("minAmount") Double minAmount);
    
    @Query("SELECT o FROM Order o WHERE o.email = :email ORDER BY o.orderDate DESC")
    List<Order> findByEmailOrderByOrderDateDesc(@Param("email") String email);
    // Lấy tất cả đơn hàng kèm chi tiết sản phẩm
@Query("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderItems oi LEFT JOIN FETCH oi.product")
List<Order> findAllWithDetails();

// Lấy đơn hàng theo trạng thái (ví dụ: PENDING, DELIVERED)
@Query("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderItems oi LEFT JOIN FETCH oi.product WHERE o.orderStatus = :status")
List<Order> findByStatusWithDetails(@Param("status") Order.OrderStatus status);
@Query("SELECT DISTINCT o FROM Order o " +
           "LEFT JOIN FETCH o.orderItems oi " +
           "LEFT JOIN FETCH o.user u " +
           "ORDER BY o.orderId DESC")
    List<Order> findAllFull();
}
