-- ===================================================================
-- MySQL Database Schema for NetBeans Homepage Project
-- ===================================================================
-- This script creates a sample database with a users table
-- for testing the DatabaseConnection class
--
-- Usage:
--   1. Open MySQL Workbench or command line
--   2. Run this script to create the database and table
--   3. Update DatabaseConnection.java with the database name
-- ===================================================================

-- Create database
DROP DATABASE IF EXISTS netbeans_project;
CREATE DATABASE netbeans_project;
USE netbeans_project;

-- Create users table
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    full_name VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login TIMESTAMP NULL
);

-- Insert sample user data
-- Note: In production, passwords should be hashed using BCrypt or similar
INSERT INTO users (username, password, email, full_name) VALUES
('admin', 'admin123', 'admin@example.com', 'Administrator'),
('john_doe', 'password123', 'john@example.com', 'John Doe'),
('jane_smith', 'pass456', 'jane@example.com', 'Jane Smith');

-- Create sessions table (optional - for future session management)
CREATE TABLE sessions (
    session_id VARCHAR(100) PRIMARY KEY,
    user_id INT NOT NULL,
    login_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_activity TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    ip_address VARCHAR(45),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Display created tables
SHOW TABLES;

-- Display sample users
SELECT id, username, email, full_name, created_at FROM users;

-- ===================================================================
-- Setup Instructions:
-- ===================================================================
-- 1. Ensure MySQL server is running
-- 2. Open MySQL Workbench or command line client
-- 3. Execute this entire script
-- 4. Update DatabaseConnection.java:
--    - URL: "jdbc:mysql://localhost:3306/netbeans_project"
--    - USER: "root" (or your MySQL username)
--    - PASSWORD: "your_password"
-- 5. Test the connection by running DatabaseConnection.java
-- ===================================================================

-- ===================================================================
-- Sample Queries for Testing:
-- ===================================================================

-- Verify user login
-- SELECT * FROM users WHERE username = 'admin' AND password = 'admin123';

-- Get user by username
-- SELECT id, username, email, full_name FROM users WHERE username = 'admin';

-- Update last login time
-- UPDATE users SET last_login = NOW() WHERE username = 'admin';

-- Add new user
-- INSERT INTO users (username, password, email, full_name) 
-- VALUES ('new_user', 'newpass123', 'newuser@example.com', 'New User');

-- ===================================================================
