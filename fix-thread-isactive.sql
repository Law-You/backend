-- Fix thread_details table: Add is_active column with default value

-- Option 1: If column doesn't exist yet
ALTER TABLE thread_details 
ADD COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE;

-- Option 2: If column exists but needs default value
-- ALTER TABLE thread_details 
-- MODIFY COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE;

-- Option 3: Update existing records to set is_active = TRUE
-- UPDATE thread_details SET is_active = TRUE WHERE is_active IS NULL;

-- Verify the change
-- SELECT * FROM thread_details;
