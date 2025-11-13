package com.example.java.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/setup")
@CrossOrigin(origins = "*")
public class DatabaseSetupController {

    @Autowired
    private DataSource dataSource;

    @GetMapping("/create-tables")
    public ResponseEntity<Map<String, Object>> createTables() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();
            
            // Create categories table
            String createCategoriesTable = "CREATE TABLE IF NOT EXISTS categories (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(255) NOT NULL, " +
                "description TEXT, " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                ")";
            statement.execute(createCategoriesTable);
            
            // Create brands table
            String createBrandsTable = "CREATE TABLE IF NOT EXISTS brands (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(255) NOT NULL, " +
                "description TEXT, " +
                "logo_url VARCHAR(500), " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                ")";
            statement.execute(createBrandsTable);
            
            // Create products table
            String createProductsTable = "CREATE TABLE IF NOT EXISTS products (" +
                "product_id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "product_name VARCHAR(255) NOT NULL, " +
                "description TEXT, " +
                "price DOUBLE, " +
                "special_price DOUBLE NOT NULL DEFAULT 0, " +
                "discount DOUBLE NOT NULL DEFAULT 0, " +
                "quantity INT, " +
                "image VARCHAR(500), " +
                "category_id BIGINT, " +
                "brand_id BIGINT, " +
                "FOREIGN KEY (category_id) REFERENCES categories(id), " +
                "FOREIGN KEY (brand_id) REFERENCES brands(id)" +
                ")";
            statement.execute(createProductsTable);
            
            // Create users table
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "user_id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "email VARCHAR(255) NOT NULL UNIQUE, " +
                "password VARCHAR(255), " +
                "first_name VARCHAR(255), " +
                "last_name VARCHAR(255), " +
                "mobile_number VARCHAR(20)" +
                ")";
            statement.execute(createUsersTable);
            
            // Create banners table
            String createBannersTable = "CREATE TABLE IF NOT EXISTS banners (" +
                "banner_id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(255) NOT NULL, " +
                "description TEXT, " +
                "image_url VARCHAR(500), " +
                "link_url VARCHAR(500), " +
                "position INT DEFAULT 0, " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                ")";
            statement.execute(createBannersTable);
            
            // Create menus table
            String createMenusTable = "CREATE TABLE IF NOT EXISTS menus (" +
                "menu_id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(255) NOT NULL, " +
                "url VARCHAR(500), " +
                "icon VARCHAR(100), " +
                "position INT DEFAULT 0, " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "parent_id BIGINT NULL, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                ")";
            statement.execute(createMenusTable);
            
            // Add new columns to orders table
            try {
                statement.execute("ALTER TABLE orders ADD COLUMN customer_name VARCHAR(255)");
            } catch (Exception e) {
                System.out.println("customer_name column might already exist");
            }
            
            try {
                statement.execute("ALTER TABLE orders ADD COLUMN customer_phone VARCHAR(20)");
            } catch (Exception e) {
                System.out.println("customer_phone column might already exist");
            }
            
            try {
                statement.execute("ALTER TABLE orders ADD COLUMN customer_address TEXT");
            } catch (Exception e) {
                System.out.println("customer_address column might already exist");
            }
            
            try {
                statement.execute("ALTER TABLE orders ADD COLUMN customer_city VARCHAR(100)");
            } catch (Exception e) {
                System.out.println("customer_city column might already exist");
            }
            
            try {
                statement.execute("ALTER TABLE orders ADD COLUMN customer_district VARCHAR(100)");
            } catch (Exception e) {
                System.out.println("customer_district column might already exist");
            }
            
            try {
                statement.execute("ALTER TABLE orders ADD COLUMN order_notes TEXT");
            } catch (Exception e) {
                System.out.println("order_notes column might already exist");
            }
            
            try {
                statement.execute("ALTER TABLE orders ADD COLUMN payment_method VARCHAR(50)");
            } catch (Exception e) {
                System.out.println("payment_method column might already exist");
            }
            
            // Insert sample data
            insertSampleData(statement);
            
            response.put("status", "success");
            response.put("message", "Tables created successfully");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to create tables: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    private void insertSampleData(Statement statement) throws Exception {
        // Insert sample categories
        String insertCategories = """
            INSERT IGNORE INTO categories (name, description, is_active) VALUES
            ('Áo thun', 'Áo thun nam nữ', TRUE),
            ('Quần jean', 'Quần jean nam nữ', TRUE),
            ('Áo sơ mi', 'Áo sơ mi công sở', TRUE),
            ('Váy', 'Váy nữ thời trang', TRUE),
            ('Giày', 'Giày dép nam nữ', TRUE)
            """;
        statement.execute(insertCategories);
        
        // Insert sample brands
        String insertBrands = """
            INSERT IGNORE INTO brands (name, description, logo_url, is_active) VALUES
            ('Nike', 'Thương hiệu thể thao nổi tiếng', 'https://via.placeholder.com/100x50', TRUE),
            ('Adidas', 'Thương hiệu thể thao Đức', 'https://via.placeholder.com/100x50', TRUE),
            ('Uniqlo', 'Thương hiệu thời trang Nhật', 'https://via.placeholder.com/100x50', TRUE),
            ('Zara', 'Thương hiệu thời trang Tây Ban Nha', 'https://via.placeholder.com/100x50', TRUE),
            ('H&M', 'Thương hiệu thời trang Thụy Điển', 'https://via.placeholder.com/100x50', TRUE)
            """;
        statement.execute(insertBrands);
        
        // Insert sample products
        String insertProducts = """
            INSERT IGNORE INTO products (product_name, description, price, special_price, discount, quantity, image, category_id, brand_id) VALUES
            ('Áo thun Nike Dri-FIT', 'Áo thun thể thao Nike với công nghệ Dri-FIT', 500000, 400000, 20, 50, 'https://via.placeholder.com/300x300', 1, 1),
            ('Quần jean Adidas Originals', 'Quần jean Adidas Originals chất lượng cao', 800000, 600000, 25, 30, 'https://via.placeholder.com/300x300', 2, 2),
            ('Áo sơ mi Uniqlo', 'Áo sơ mi Uniqlo phong cách công sở', 300000, 250000, 17, 40, 'https://via.placeholder.com/300x300', 3, 3),
            ('Váy Zara', 'Váy nữ Zara thời trang', 600000, 450000, 25, 25, 'https://via.placeholder.com/300x300', 4, 4),
            ('Giày H&M', 'Giày sneaker H&M', 400000, 320000, 20, 35, 'https://via.placeholder.com/300x300', 5, 5),
            ('Áo thun Adidas', 'Áo thun Adidas basic', 350000, 280000, 20, 60, 'https://via.placeholder.com/300x300', 1, 2),
            ('Quần jean Nike', 'Quần jean Nike thể thao', 700000, 560000, 20, 20, 'https://via.placeholder.com/300x300', 2, 1)
            """;
        statement.execute(insertProducts);
        
        // Insert sample banners
        String insertBanners = """
            INSERT IGNORE INTO banners (title, description, image_url, link_url, position, is_active) VALUES
            ('Banner 1', 'Mô tả banner 1', 'https://via.placeholder.com/800x300', '/products', 1, TRUE),
            ('Banner 2', 'Mô tả banner 2', 'https://via.placeholder.com/800x300', '/products', 2, TRUE),
            ('Banner 3', 'Mô tả banner 3', 'https://via.placeholder.com/800x300', '/products', 3, FALSE)
            """;
        statement.execute(insertBanners);
        
        // Insert sample menus
        String insertMenus = """
            INSERT IGNORE INTO menus (name, url, icon, position, is_active, parent_id) VALUES
            ('Trang chủ', '/', 'fas fa-home', 1, TRUE, NULL),
            ('Sản phẩm', '/products', 'fas fa-box', 2, TRUE, NULL),
            ('Giỏ hàng', '/cart', 'fas fa-shopping-cart', 3, TRUE, NULL),
            ('Giới thiệu', '/about', 'fas fa-info-circle', 4, TRUE, NULL),
            ('Liên hệ', '/contact', 'fas fa-phone', 5, TRUE, NULL),
            ('Đăng nhập', '/login', 'fas fa-sign-in-alt', 6, TRUE, NULL),
            ('Đăng ký', '/register', 'fas fa-user-plus', 7, TRUE, NULL)
            """;
        statement.execute(insertMenus);
    }
}
