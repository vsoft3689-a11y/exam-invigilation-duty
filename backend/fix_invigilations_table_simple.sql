-- Simple SQL script to fix invigilations table
-- Copy and paste these commands one by one in MySQL Workbench or MySQL command line

USE examduty_db;

-- Add start_time column if it doesn't exist
ALTER TABLE invigilations ADD COLUMN start_time TIME NULL;

-- Add end_time column if it doesn't exist
ALTER TABLE invigilations ADD COLUMN end_time TIME NULL;

-- Copy existing time value to start_time (if any records exist)
UPDATE invigilations SET start_time = time WHERE time IS NOT NULL AND start_time IS NULL;

-- Set end_time to start_time + 2 hours for existing records
UPDATE invigilations SET end_time = ADDTIME(start_time, '02:00:00') WHERE end_time IS NULL AND start_time IS NOT NULL;

-- Make columns NOT NULL
ALTER TABLE invigilations MODIFY COLUMN start_time TIME NOT NULL;
ALTER TABLE invigilations MODIFY COLUMN end_time TIME NOT NULL;

-- Drop the old time column
ALTER TABLE invigilations DROP COLUMN time;

