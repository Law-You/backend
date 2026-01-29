-- Fix Database Schema: Make location fields nullable
-- Run this script to fix the NOT NULL constraints

-- First, check if the table exists
SELECT COUNT(*) FROM information_schema.tables 
WHERE table_schema = DATABASE() AND table_name = 'lawyou_users';

-- Alter the table to make location fields nullable
ALTER TABLE lawyou_users 
MODIFY COLUMN city VARCHAR(255) NULL,
MODIFY COLUMN state VARCHAR(255) NULL,
MODIFY COLUMN country VARCHAR(255) NULL,
MODIFY COLUMN address VARCHAR(255) NULL,
MODIFY COLUMN zip_code VARCHAR(255) NULL;

-- Also make other optional fields nullable if needed
ALTER TABLE lawyou_users
MODIFY COLUMN bar_number VARCHAR(255) NULL,
MODIFY COLUMN specialization VARCHAR(255) NULL,
MODIFY COLUMN university VARCHAR(255) NULL,
MODIFY COLUMN course VARCHAR(255) NULL,
MODIFY COLUMN department VARCHAR(255) NULL,
MODIFY COLUMN designation VARCHAR(255) NULL,
MODIFY COLUMN employee_id VARCHAR(255) NULL,
MODIFY COLUMN sub_role VARCHAR(255) NULL;

-- Verify the changes
DESCRIBE lawyou_users;

-- Show sample data
SELECT id, email, first_name, role, city, state, country FROM lawyou_users LIMIT 5;
