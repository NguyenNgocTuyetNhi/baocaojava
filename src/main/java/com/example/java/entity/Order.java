package com.example.java.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderId;

    // ===== LIÊN KẾT USER (THÊM VÀO) =====
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "order_date", nullable = false)
    private LocalDateTime orderDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", nullable = false)
    private OrderStatus orderStatus = OrderStatus.PENDING;

    @Column(name = "total_amount", nullable = false)
    private Double totalAmount = 0.0;

    @Column(name = "payment_id")
    private Long paymentId;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "customer_phone")
    private String customerPhone;

    @Column(name = "customer_address")
    private String customerAddress;

    @Column(name = "customer_city")
    private String customerCity;

    @Column(name = "customer_district")
    private String customerDistrict;

    @Column(name = "order_notes")
    private String orderNotes;

    @Column(name = "payment_method")
    private String paymentMethod;

    // ===== LOAD ORDER ITEMS (ĐÃ SỬA) =====
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<OrderItem> orderItems;

    public enum OrderStatus {
        PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    }

    public Order() {
        this.orderDate = LocalDateTime.now();
        this.orderStatus = OrderStatus.PENDING;
        this.totalAmount = 0.0;
    }

    @PostLoad
    public void onLoad() {
        calculateTotalAmount();
    }

    // ===== Tổng tiền =====
    public void calculateTotalAmount() {
        if (orderItems == null || orderItems.isEmpty()) {
            this.totalAmount = 0.0;
            return;
        }

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : orderItems) {
            if (item != null) {
                total = total.add(item.getTotalItemPrice());
            }
        }
        this.totalAmount = total.doubleValue();
    }

    // ==== Getters & Setters ====
}
