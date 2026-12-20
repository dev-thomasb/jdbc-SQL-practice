-- Create and select the practice database
CREATE DATABASE IF NOT EXISTS inventory;
USE inventory;

-- Recreate the table so the script can be rerun
DROP TABLE IF EXISTS items;
CREATE TABLE items (
                       id INT PRIMARY KEY AUTO_INCREMENT,
                       name VARCHAR(100) NOT NULL,
                       price DECIMAL(10, 2) NOT NULL,
                       quantity INT NOT NULL DEFAULT 0
);

-- Sample data
INSERT INTO items (name, price, quantity) VALUES
                                              ('Pencil', 0.50, 200),
                                              ('Notebook', 2.99, 75),
                                              ('Stapler', 8.49, 20),
                                              ('Desk Lamp', 24.99, 10),
                                              ('Backpack', 34.00, 15),
                                              ('Highlighter', 1.25, 60),
                                              ('Whiteboard Marker', 3.49, 40),
                                              ('Calculator', 12.75, 8);