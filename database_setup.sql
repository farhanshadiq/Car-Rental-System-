-- Create database
CREATE DATABASE IF NOT EXISTS car_rental_db;
USE car_rental_db;

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    balance DOUBLE DEFAULT 0,
    is_admin TINYINT DEFAULT 0
);

-- Cars table
CREATE TABLE IF NOT EXISTS cars (
    id INT PRIMARY KEY AUTO_INCREMENT,
    model VARCHAR(100) NOT NULL,
    rent_price DOUBLE NOT NULL,
    available TINYINT DEFAULT 1
);

-- Rentals table
CREATE TABLE IF NOT EXISTS rentals (
    rental_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    car_id INT NOT NULL,
    returned TINYINT DEFAULT 0,
    rental_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (car_id) REFERENCES cars(id)
);

-- Insert sample admin account
INSERT INTO users (username, password, balance, is_admin) 
VALUES ('admin', 'admin123', 0, 1) 
ON DUPLICATE KEY UPDATE id=id;

-- Insert sample cars
INSERT INTO cars (model, rent_price, available) VALUES
('Toyota Corolla', 50.00, 1),
('Honda Civic', 55.00, 1),
('Ford Focus', 48.00, 1),
('BMW 3 Series', 100.00, 1),
('Mercedes C-Class', 120.00, 1)
ON DUPLICATE KEY UPDATE id=id;

-- Insert sample user account (optional)
INSERT INTO users (username, password, balance, is_admin) 
VALUES ('testuser', 'password123', 500.00, 0) 
ON DUPLICATE KEY UPDATE id=id;
