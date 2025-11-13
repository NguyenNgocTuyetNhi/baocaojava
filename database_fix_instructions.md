# Hướng dẫn sửa lỗi database

## Vấn đề hiện tại:
- Bảng `banners` và `menus` chưa tồn tại
- Bảng `orders` thiếu các cột mới cho thông tin khách hàng

## Cách sửa:

### 1. Truy cập MySQL database
Mở MySQL Workbench hoặc command line và kết nối đến database `java`

### 2. Chạy các lệnh SQL sau:

```sql
USE java;

-- Tạo bảng banners
CREATE TABLE IF NOT EXISTS banners (
    banner_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    image_url VARCHAR(500),
    link_url VARCHAR(500),
    position INT DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Tạo bảng menus
CREATE TABLE IF NOT EXISTS menus (
    menu_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    url VARCHAR(500),
    icon VARCHAR(100),
    position INT DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    parent_id BIGINT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Thêm cột mới vào bảng orders
ALTER TABLE orders ADD COLUMN customer_name VARCHAR(255);
ALTER TABLE orders ADD COLUMN customer_phone VARCHAR(20);
ALTER TABLE orders ADD COLUMN customer_address TEXT;
ALTER TABLE orders ADD COLUMN customer_city VARCHAR(100);
ALTER TABLE orders ADD COLUMN customer_district VARCHAR(100);
ALTER TABLE orders ADD COLUMN order_notes TEXT;
ALTER TABLE orders ADD COLUMN payment_method VARCHAR(50);

-- Thêm dữ liệu mẫu
INSERT INTO banners (title, description, image_url, link_url, position, is_active) VALUES
('Banner 1', 'Mô tả banner 1', 'https://via.placeholder.com/800x300', '/products', 1, TRUE),
('Banner 2', 'Mô tả banner 2', 'https://via.placeholder.com/800x300', '/products', 2, TRUE),
('Banner 3', 'Mô tả banner 3', 'https://via.placeholder.com/800x300', '/products', 3, FALSE);

INSERT INTO menus (name, url, icon, position, is_active, parent_id) VALUES
('Trang chủ', '/', 'fas fa-home', 1, TRUE, NULL),
('Sản phẩm', '/products', 'fas fa-box', 2, TRUE, NULL),
('Giỏ hàng', '/cart', 'fas fa-shopping-cart', 3, TRUE, NULL),
('Giới thiệu', '/about', 'fas fa-info-circle', 4, TRUE, NULL),
('Liên hệ', '/contact', 'fas fa-phone', 5, TRUE, NULL),
('Đăng nhập', '/login', 'fas fa-sign-in-alt', 6, TRUE, NULL),
('Đăng ký', '/register', 'fas fa-user-plus', 7, TRUE, NULL);
```

### 3. Sau khi chạy SQL, restart ứng dụng Spring Boot

### 4. Kiểm tra lại admin panel
Truy cập `localhost:8080/admin.html` và thử các chức năng:
- Quản lý Banner
- Quản lý Menu  
- Quản lý Người dùng

## Lưu ý:
- Nếu có lỗi "column already exists" khi thêm cột vào bảng orders, bỏ qua lỗi đó
- Đảm bảo database `java` đã tồn tại trước khi chạy các lệnh trên







