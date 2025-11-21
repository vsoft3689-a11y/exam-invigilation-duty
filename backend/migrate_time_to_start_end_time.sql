-- Migration script to update invigilations table
-- Run this script to replace 'time' column with 'start_time' and 'end_time'

-- Step 1: Add new columns if they don't exist
ALTER TABLE invigilations 
ADD COLUMN IF NOT EXISTS start_time TIME NULL AFTER session;

ALTER TABLE invigilations 
ADD COLUMN IF NOT EXISTS end_time TIME NULL AFTER start_time;

-- Step 2: Copy existing time value to start_time (if time column exists)
UPDATE invigilations 
SET start_time = time 
WHERE time IS NOT NULL AND start_time IS NULL;

-- Step 3: Set default end_time (start_time + 2 hours) for existing records
UPDATE invigilations 
SET end_time = DATE_ADD(start_time, INTERVAL 2 HOUR)
WHERE end_time IS NULL AND start_time IS NOT NULL;

-- Step 4: Make columns NOT NULL after data migration
ALTER TABLE invigilations 
MODIFY COLUMN start_time TIME NOT NULL;

ALTER TABLE invigilations 
MODIFY COLUMN end_time TIME NOT NULL;

-- Step 5: Drop the old time column
ALTER TABLE invigilations 
DROP COLUMN IF EXISTS time;

