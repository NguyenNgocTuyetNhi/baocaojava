-- Update menus table to add description and image_url columns
USE java;

-- Add new columns to menus table
ALTER TABLE menus ADD COLUMN description TEXT;
ALTER TABLE menus ADD COLUMN image_url VARCHAR(500);







