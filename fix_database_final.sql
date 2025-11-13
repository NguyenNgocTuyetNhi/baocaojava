-- Fix database issues - Run these commands in HeidiSQL or MySQL Workbench
USE java;

-- Drop existing tables if they exist
DROP TABLE IF EXISTS banners;
DROP TABLE IF EXISTS menus;

-- Create banners table with correct structure
CREATE TABLE banners (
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

-- Create menus table with correct structure
CREATE TABLE menus (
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

-- Insert sample banners
INSERT INTO banners (title, description, image_url, link_url, position, is_active) VALUES
('Banner 1', 'Mô tả banner 1', 'https://via.placeholder.com/800x300', '/products', 1, TRUE),
('Banner 2', 'Mô tả banner 2', 'https://via.placeholder.com/800x300', '/products', 2, TRUE),
('Banner 3', 'Mô tả banner 3', 'https://via.placeholder.com/800x300', '/products', 3, FALSE);

-- Insert sample menus
INSERT INTO menus (name, url, icon, position, is_active, parent_id) VALUES
('Trang chủ', '/', 'fas fa-home', 1, TRUE, NULL),
('Sản phẩm', '/products', 'fas fa-box', 2, TRUE, NULL),
('Giỏ hàng', '/cart', 'fas fa-shopping-cart', 3, TRUE, NULL),
('Giới thiệu', '/about', 'fas fa-info-circle', 4, TRUE, NULL),
('Liên hệ', '/contact', 'fas fa-phone', 5, TRUE, NULL),
('Đăng nhập', '/login', 'fas fa-sign-in-alt', 6, TRUE, NULL),
('Đăng ký', '/register', 'fas fa-user-plus', 7, TRUE, NULL);







