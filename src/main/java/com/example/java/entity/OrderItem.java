package com.example.java.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_item_id")
    private Long orderItemId;

    // Nhiều OrderItem thuộc 1 Order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // Nhiều OrderItem thuộc 1 Product
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "quantity", nullable = false)
    private Integer quantity = 1;

    @Column(name = "ordered_product_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal orderedProductPrice = BigDecimal.ZERO;

    @Column(name = "discount", precision = 10, scale = 2)
    private BigDecimal discount = BigDecimal.ZERO;

    // ===== Constructors =====
    public OrderItem() {}

    public OrderItem(Order order, Product product, Integer quantity, BigDecimal orderedProductPrice, BigDecimal discount) {
        this.order = order;
        this.product = product;
        this.quantity = quantity != null ? quantity : 1;
        this.orderedProductPrice = orderedProductPrice != null ? orderedProductPrice : BigDecimal.ZERO;
        this.discount = discount != null ? discount : BigDecimal.ZERO;
    }

    // ===== Getters & Setters =====
    public Long getOrderItemId() {
        return orderItemId;
    }
    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
    }

    public Order getOrder() {
        return order;
    }
    public void setOrder(Order order) {
        this.order = order;
    }

    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity != null ? quantity : 1;
    }

    public BigDecimal getOrderedProductPrice() {
        return orderedProductPrice;
    }
    public void setOrderedProductPrice(BigDecimal orderedProductPrice) {
        this.orderedProductPrice = orderedProductPrice != null ? orderedProductPrice : BigDecimal.ZERO;
    }

    public BigDecimal getDiscount() {
        return discount;
    }
    public void setDiscount(BigDecimal discount) {
        this.discount = discount != null ? discount : BigDecimal.ZERO;
    }

    // ===== Helper Method =====
    /**
     * Tính tổng tiền của item = (giá × số lượng) - giảm giá
     */
    @Transient
    public BigDecimal getTotalItemPrice() {
        BigDecimal base = orderedProductPrice.multiply(BigDecimal.valueOf(quantity != null ? quantity : 1));
        return base.subtract(discount != null ? discount : BigDecimal.ZERO);
    }
}
