# Fix PowerShell Execution Policy for npm Commands

## Issue
PowerShell error: "File C:\Program Files\nodejs\npm.ps1 cannot be loaded because running scripts is disabled on this system"

## Solutions

### Solution 1: Set Execution Policy (Already Done)
Your execution policy is now set to `Bypass` which should work. If you still get errors, try the steps below.

### Solution 2: Restart PowerShell
1. Close your current PowerShell/terminal window
2. Open a new PowerShell window as Administrator (Right-click → Run as Administrator)
3. Try `npm --version` to verify it works

### Solution 3: Use Command Prompt Instead
If PowerShell still doesn't work, use Command Prompt (cmd) instead:
1. Open Command Prompt (Win + R, type `cmd`, press Enter)
2. Navigate to your project: `cd C:\Users\yella\Desktop\examduty\frontend`
3. Run npm commands: `npm install`, `npm start`, etc.

### Solution 4: Set Execution Policy for Process
Run this command in your current PowerShell session:
```powershell
Set-ExecutionPolicy -ExecutionPolicy Bypass -Scope Process -Force
```

### Solution 5: Run npm using node directly
Instead of `npm`, you can use:
```powershell
node "C:\Program Files\nodejs\node_modules\npm\bin\npm-cli.js" install
```
Or create an alias:
```powershell
Set-Alias npm "C:\Program Files\nodejs\node_modules\npm\bin\npm-cli.js"
```

### Solution 6: Use Git Bash or Windows Terminal
1. Install Git for Windows (includes Git Bash)
2. Open Git Bash terminal
3. npm commands work normally in Git Bash

### Quick Fix - Run as Administrator
1. Right-click on PowerShell
2. Select "Run as Administrator"
3. Run: `Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope LocalMachine -Force`
4. Close and reopen PowerShell

## Verify Fix
After applying any solution, verify it works:
```powershell
npm --version
node --version
```

If both commands work, you're all set!

