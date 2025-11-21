-- Fix invigilations table: Remove old 'time' column and ensure start_time and end_time exist
-- Run this script in your MySQL database using: mysql -u root -p examduty_db < fix_invigilations_table.sql
-- Or run these commands in MySQL Workbench or command line

USE examduty_db;

-- Step 1: Check if start_time column exists, if not add it
SET @dbname = DATABASE();
SET @tablename = 'invigilations';
SET @columnname = 'start_time';
SET @preparedStatement = (SELECT IF(
  (
    SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
    WHERE
      (table_name = @tablename)
      AND (table_schema = @dbname)
      AND (column_name = @columnname)
  ) > 0,
  'SELECT 1',
  CONCAT('ALTER TABLE ', @tablename, ' ADD COLUMN ', @columnname, ' TIME NULL')
));
PREPARE alterIfNotExists FROM @preparedStatement;
EXECUTE alterIfNotExists;
DEALLOCATE PREPARE alterIfNotExists;

-- Step 2: Check if end_time column exists, if not add it
SET @columnname = 'end_time';
SET @preparedStatement = (SELECT IF(
  (
    SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
    WHERE
      (table_name = @tablename)
      AND (table_schema = @dbname)
      AND (column_name = @columnname)
  ) > 0,
  'SELECT 1',
  CONCAT('ALTER TABLE ', @tablename, ' ADD COLUMN ', @columnname, ' TIME NULL')
));
PREPARE alterIfNotExists FROM @preparedStatement;
EXECUTE alterIfNotExists;
DEALLOCATE PREPARE alterIfNotExists;

-- Step 3: Copy existing time value to start_time (if time column exists)
UPDATE invigilations 
SET start_time = time 
WHERE time IS NOT NULL AND start_time IS NULL;

-- Step 4: Set default end_time (start_time + 2 hours) for existing records
UPDATE invigilations 
SET end_time = ADDTIME(start_time, '02:00:00')
WHERE end_time IS NULL AND start_time IS NOT NULL;

-- Step 5: Make columns NOT NULL after data migration
ALTER TABLE invigilations 
MODIFY COLUMN start_time TIME NOT NULL;

ALTER TABLE invigilations 
MODIFY COLUMN end_time TIME NOT NULL;

-- Step 6: Drop the old time column if it exists
SET @columnname = 'time';
SET @preparedStatement = (SELECT IF(
  (
    SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
    WHERE
      (table_name = @tablename)
      AND (table_schema = @dbname)
      AND (column_name = @columnname)
  ) > 0,
  CONCAT('ALTER TABLE ', @tablename, ' DROP COLUMN ', @columnname),
  'SELECT 1'
));
PREPARE alterIfExists FROM @preparedStatement;
EXECUTE alterIfExists;
DEALLOCATE PREPARE alterIfExists;
