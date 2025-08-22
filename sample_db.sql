-- Create database
CREATE DATABASE IF NOT EXISTS sample_db;
USE sample_db;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- Insert default login user
INSERT INTO users (username, password)
VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE username=username;

-- Create dedicated MySQL user
CREATE USER IF NOT EXISTS 'javauser'@'localhost' IDENTIFIED BY 'java123';
GRANT ALL PRIVILEGES ON sample_db.* TO 'javauser'@'localhost';
FLUSH PRIVILEGES;
