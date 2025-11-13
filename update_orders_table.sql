-- Script to add new columns to orders table
ALTER TABLE orders 
ADD COLUMN customer_name VARCHAR(255),
ADD COLUMN customer_phone VARCHAR(20),
ADD COLUMN customer_address TEXT,
ADD COLUMN customer_city VARCHAR(100),
ADD COLUMN customer_district VARCHAR(100),
ADD COLUMN order_notes TEXT,
ADD COLUMN payment_method VARCHAR(50);







