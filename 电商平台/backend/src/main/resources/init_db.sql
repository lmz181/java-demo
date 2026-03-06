CREATE DATABASE IF NOT EXISTS mall CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE mall;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    role VARCHAR(20) DEFAULT 'user',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock INT DEFAULT 0,
    category_id BIGINT,
    image VARCHAR(500),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO categories (name, description) VALUES 
('Electronics', 'Phones, computers and other electronic devices'),
('Clothing', 'Men, women and kids clothing'),
('Food', 'Snacks, drinks and fresh food');

INSERT INTO products (name, description, price, stock, category_id) VALUES 
('iPhone 15', 'Apple latest smartphone', 6999.00, 100, 1),
('MacBook Pro', 'Apple laptop computer', 14999.00, 50, 1),
('T-Shirt', 'Pure cotton T-shirt', 99.00, 200, 2),
('Jeans', 'Slim fit jeans', 299.00, 150, 2);

-- 插入测试用户（密码：123456）
INSERT INTO users (username, password, email, phone, role) VALUES 
('admin', '123456', 'admin@example.com', '13800138000', 'admin'),
('test', '123456', 'test@example.com', '13800138001', 'user');

SHOW TABLES;
SELECT 'Database initialized successfully' as message;
