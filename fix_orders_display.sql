-- Fix orders display and add menu columns
USE java;

-- Add description and image_url columns to menus table
ALTER TABLE menus ADD COLUMN IF NOT EXISTS description TEXT;
ALTER TABLE menus ADD COLUMN IF NOT EXISTS image_url VARCHAR(500);

-- Update existing orders to have proper customer information
-- This will help with display issues
UPDATE orders SET 
    customer_name = COALESCE(customer_name, 'Khách hàng'),
    customer_phone = COALESCE(customer_phone, 'Chưa có'),
    customer_address = COALESCE(customer_address, 'Chưa có'),
    customer_city = COALESCE(customer_city, 'Chưa có'),
    customer_district = COALESCE(customer_district, 'Chưa có'),
    payment_method = COALESCE(payment_method, 'Chưa có'),
    order_notes = COALESCE(order_notes, 'Không có ghi chú')
WHERE customer_name IS NULL OR customer_phone IS NULL;

-- Insert sample menu data with description and image
INSERT IGNORE INTO menus (name, description, url, icon, image_url, position, is_active, parent_id) VALUES
('Trang chủ', 'Trang chủ của website', '/', 'fas fa-home', 'https://via.placeholder.com/100x50', 1, TRUE, NULL),
('Sản phẩm', 'Danh sách sản phẩm', '/products', 'fas fa-box', 'https://via.placeholder.com/100x50', 2, TRUE, NULL),
('Giỏ hàng', 'Giỏ hàng của bạn', '/cart', 'fas fa-shopping-cart', 'https://via.placeholder.com/100x50', 3, TRUE, NULL),
('Giới thiệu', 'Thông tin về chúng tôi', '/about', 'fas fa-info-circle', 'https://via.placeholder.com/100x50', 4, TRUE, NULL),
('Liên hệ', 'Thông tin liên hệ', '/contact', 'fas fa-phone', 'https://via.placeholder.com/100x50', 5, TRUE, NULL),
('Đăng nhập', 'Đăng nhập tài khoản', '/login', 'fas fa-sign-in-alt', 'https://via.placeholder.com/100x50', 6, TRUE, NULL),
('Đăng ký', 'Tạo tài khoản mới', '/register', 'fas fa-user-plus', 'https://via.placeholder.com/100x50', 7, TRUE, NULL);







