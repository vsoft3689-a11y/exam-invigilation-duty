# Manual Database Migration Steps

The database still has the old `time` column which needs to be replaced with `start_time` and `end_time`.

## Quick Fix - Run These SQL Commands

### Option 1: Using MySQL Command Line

1. Open Command Prompt or PowerShell
2. Navigate to your MySQL bin directory (if MySQL is not in PATH):
   ```
   cd "C:\Program Files\MySQL\MySQL Server 8.0\bin"
   ```
3. Run MySQL client:
   ```
   mysql -u root -p
   ```
4. Enter your password when prompted: `root123`
5. Run these commands one by one:

```sql
USE examduty_db;

ALTER TABLE invigilations ADD COLUMN start_time TIME NULL;
ALTER TABLE invigilations ADD COLUMN end_time TIME NULL;
UPDATE invigilations SET start_time = time WHERE time IS NOT NULL AND start_time IS NULL;
UPDATE invigilations SET end_time = ADDTIME(start_time, '02:00:00') WHERE end_time IS NULL AND start_time IS NOT NULL;
ALTER TABLE invigilations MODIFY COLUMN start_time TIME NOT NULL;
ALTER TABLE invigilations MODIFY COLUMN end_time TIME NOT NULL;
ALTER TABLE invigilations DROP COLUMN time;
```

### Option 2: Using MySQL Workbench

1. Open MySQL Workbench
2. Connect to your database (root@localhost:3306)
3. Create a new SQL tab
4. Select the `examduty_db` database
5. Copy and paste all the SQL commands from Option 1
6. Click Execute (⚡ button) or press Ctrl+Shift+Enter

### Option 3: Using Command Line (One Line)

```bash
mysql -u root -proot123 examduty_db < fix_invigilations_table_simple.sql
```

Or if that doesn't work:

```bash
mysql -u root -proot123 examduty_db -e "ALTER TABLE invigilations ADD COLUMN start_time TIME NULL; ALTER TABLE invigilations ADD COLUMN end_time TIME NULL; UPDATE invigilations SET start_time = time WHERE time IS NOT NULL AND start_time IS NULL; UPDATE invigilations SET end_time = ADDTIME(start_time, '02:00:00') WHERE end_time IS NULL AND start_time IS NOT NULL; ALTER TABLE invigilations MODIFY COLUMN start_time TIME NOT NULL; ALTER TABLE invigilations MODIFY COLUMN end_time TIME NOT NULL; ALTER TABLE invigilations DROP COLUMN time;"
```

## Verify the Migration

After running the migration, verify it worked:

```sql
DESCRIBE invigilations;
```

You should see:
- `start_time` column (TIME, NOT NULL)
- `end_time` column (TIME, NOT NULL)
- NO `time` column

## After Migration

1. Restart your Spring Boot application
2. The error should be resolved
3. You can now use the dashboard with Start Time and End Time fields

