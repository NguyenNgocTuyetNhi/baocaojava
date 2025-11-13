package com.example.java.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
  @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "product_id")
private Long productId;

    @Column(name = "product_name", nullable = false)
    private String productName;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "price")
    private Double price;
    
    @Column(name = "special_price", nullable = false)
    private Double specialPrice;
    
    @Column(name = "discount", nullable = false)
    private Double discount;
    
    @Column(name = "quantity")
    private Integer quantity;
    
    @Column(name = "image")
    private String image;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @JsonIgnore
    private Category category;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    @JsonIgnore
    private Brand brand;
    
    
    // Constructors
    public Product() {}
    
    public Product(String productName, String description, Double price, Double specialPrice, Double discount) {
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.specialPrice = specialPrice;
        this.discount = discount;
    }
    
    // Getters and Setters
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Double getPrice() {
        return price;
    }
    
    public void setPrice(Double price) {
        this.price = price;
    }
    
    public Double getSpecialPrice() {
        return specialPrice;
    }
    
    public void setSpecialPrice(Double specialPrice) {
        this.specialPrice = specialPrice;
    }
    
    public Double getDiscount() {
        return discount;
    }
    
    public void setDiscount(Double discount) {
        this.discount = discount;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public String getImage() {
        return image;
    }
    
    public void setImage(String image) {
        this.image = image;
    }
    
    public Long getCategoryId() {
        return category != null ? category.getId() : null;
    }
    
    public void setCategoryId(Long categoryId) {
        if (categoryId != null) {
            this.category = new Category();
            this.category.setId(categoryId);
        }
    }
    
    public Long getBrandId() {
        return brand != null ? brand.getId() : null;
    }
    
    public void setBrandId(Long brandId) {
        if (brandId != null) {
            this.brand = new Brand();
            this.brand.setId(brandId);
        }
    }
    
    public Category getCategory() {
        return category;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public Brand getBrand() {
        return brand;
    }
    
    public void setBrand(Brand brand) {
        this.brand = brand;
    }
    
}
