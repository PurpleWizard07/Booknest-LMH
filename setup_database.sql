-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS booknest;

-- Use the booknest database
USE booknest;

-- Create the books table if it doesn't exist
CREATE TABLE IF NOT EXISTS books (
    isbn VARCHAR(20) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL
);

-- Create the members table if it doesn't exist
CREATE TABLE IF NOT EXISTS members (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    member_type VARCHAR(20) NOT NULL DEFAULT 'REGULAR'
);

-- Create the issue_records table if it doesn't exist
CREATE TABLE IF NOT EXISTS issue_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_isbn VARCHAR(20) NOT NULL,
    member_id VARCHAR(50) NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE NULL,
    fine_amount DECIMAL(10,2) DEFAULT 0,
    FOREIGN KEY (book_isbn) REFERENCES books(isbn) ON DELETE CASCADE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE,
    INDEX idx_book_isbn (book_isbn),
    INDEX idx_member_id (member_id),
    INDEX idx_due_date (due_date)
);

-- Show the table structures
DESCRIBE books;
DESCRIBE members;
DESCRIBE issue_records;
