-- SQL script to alter students table to allow NULL for rno column
-- Run this script in your MySQL database to fix the constraint issue

USE examduty_db;

-- Alter the rno column to allow NULL
ALTER TABLE students MODIFY COLUMN rno VARCHAR(255) NULL;

-- Verify the change
DESCRIBE students;

