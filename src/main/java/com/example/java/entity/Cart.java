package com.example.java.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "carts")
public class Cart {
    @Id
    @Column(name = "cart_id")
    private Long cartId;
    
    @Column(name = "user_id")
    private Long userId;
    
    @Column(name = "total_price")
    private Double totalPrice;
    
    // Constructors
    public Cart() {}
    
    public Cart(Long userId, Double totalPrice) {
        this.userId = userId;
        this.totalPrice = totalPrice;
    }
    
    // Getters and Setters
    public Long getCartId() {
        return cartId;
    }
    
    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public Double getTotalPrice() {
        return totalPrice;
    }
    
    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
