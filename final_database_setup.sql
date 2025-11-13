-- Final database setup for Banner and Menu management
USE java;

-- Update menus table to add description and image_url columns
ALTER TABLE menus ADD COLUMN IF NOT EXISTS description TEXT;
ALTER TABLE menus ADD COLUMN IF NOT EXISTS image_url VARCHAR(500);

-- Insert sample data for banners
INSERT IGNORE INTO banners (title, description, image_url, link_url, position, is_active) VALUES
('Banner 1', 'Mô tả banner 1', 'https://via.placeholder.com/800x300', '/products', 1, TRUE),
('Banner 2', 'Mô tả banner 2', 'https://via.placeholder.com/800x300', '/products', 2, TRUE),
('Banner 3', 'Mô tả banner 3', 'https://via.placeholder.com/800x300', '/products', 3, FALSE);

-- Insert sample data for menus
INSERT IGNORE INTO menus (name, description, url, icon, image_url, position, is_active, parent_id) VALUES
('Trang chủ', 'Trang chủ của website', '/', 'fas fa-home', 'https://via.placeholder.com/100x50', 1, TRUE, NULL),
('Sản phẩm', 'Danh sách sản phẩm', '/products', 'fas fa-box', 'https://via.placeholder.com/100x50', 2, TRUE, NULL),
('Giỏ hàng', 'Giỏ hàng của bạn', '/cart', 'fas fa-shopping-cart', 'https://via.placeholder.com/100x50', 3, TRUE, NULL),
('Giới thiệu', 'Thông tin về chúng tôi', '/about', 'fas fa-info-circle', 'https://via.placeholder.com/100x50', 4, TRUE, NULL),
('Liên hệ', 'Thông tin liên hệ', '/contact', 'fas fa-phone', 'https://via.placeholder.com/100x50', 5, TRUE, NULL),
('Đăng nhập', 'Đăng nhập tài khoản', '/login', 'fas fa-sign-in-alt', 'https://via.placeholder.com/100x50', 6, TRUE, NULL),
('Đăng ký', 'Tạo tài khoản mới', '/register', 'fas fa-user-plus', 'https://via.placeholder.com/100x50', 7, TRUE, NULL);







