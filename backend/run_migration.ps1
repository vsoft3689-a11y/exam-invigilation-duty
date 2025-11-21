# PowerShell script to fix invigilations table
# Run this script from the backend directory: .\run_migration.ps1

$database = "examduty_db"
$username = "root"
$password = "root123"

Write-Host "Running database migration to fix invigilations table..." -ForegroundColor Green

# SQL commands
$sql = @"
USE examduty_db;

-- Add start_time column if it doesn't exist
ALTER TABLE invigilations ADD COLUMN IF NOT EXISTS start_time TIME NULL;

-- Add end_time column if it doesn't exist
ALTER TABLE invigilations ADD COLUMN IF NOT EXISTS end_time TIME NULL;

-- Copy existing time value to start_time (if any records exist)
UPDATE invigilations SET start_time = time WHERE time IS NOT NULL AND start_time IS NULL;

-- Set end_time to start_time + 2 hours for existing records
UPDATE invigilations SET end_time = ADDTIME(start_time, '02:00:00') WHERE end_time IS NULL AND start_time IS NOT NULL;

-- Make columns NOT NULL
ALTER TABLE invigilations MODIFY COLUMN start_time TIME NOT NULL;
ALTER TABLE invigilations MODIFY COLUMN end_time TIME NOT NULL;

-- Drop the old time column
ALTER TABLE invigilations DROP COLUMN IF EXISTS time;
"@

# Try to run with mysql command
try {
    $sql | mysql -u $username -p$password $database 2>&1
    Write-Host "Migration completed successfully!" -ForegroundColor Green
} catch {
    Write-Host "Error running migration. Please run the SQL manually." -ForegroundColor Red
    Write-Host "SQL commands:" -ForegroundColor Yellow
    Write-Host $sql
}

