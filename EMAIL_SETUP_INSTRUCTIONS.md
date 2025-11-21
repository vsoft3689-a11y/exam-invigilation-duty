# Email Setup Instructions

## Current Configuration
- **Email Host**: Gmail (smtp.gmail.com)
- **From Address**: sathvikagundapu@gmail.com
- **Port**: 587 (TLS)

## Important Notes

### 1. Gmail App Password
Your password in `application.properties` should be a **Gmail App Password** (16 characters, NO spaces).

**To get/create a Gmail App Password:**
1. Go to your Google Account: https://myaccount.google.com/
2. Click **Security** → **2-Step Verification** (must be enabled first)
3. Scroll down to **App passwords**
4. Select **Mail** and **Other (Custom name)**: "Exam Duty System"
5. Click **Generate**
6. Copy the 16-character password (it will look like: `abcd efgh ijkl mnop`)
7. **Remove all spaces** and put it in `application.properties`

**Example:**
- App Password shows: `jzfv vpkn cqgi raj`
- Use in config: `jzfvvpkncqgiraj` (no spaces)

### 2. Email From Address
The `app.email.from` must match your authenticated Gmail address:
```
app.email.from=sathvikagundapu@gmail.com
```

### 3. Troubleshooting

**If emails are still not sending:**

1. **Check Application Logs:**
   - Look for error messages in the console/terminal where Spring Boot is running
   - Check for authentication errors, connection timeouts, etc.

2. **Verify Gmail Settings:**
   - Make sure "Less secure app access" is NOT needed (use App Password instead)
   - Verify 2-Step Verification is enabled
   - Check if your account has any restrictions

3. **Test Email Connection:**
   - Verify the App Password is correct (no spaces)
   - Try accessing Gmail from another device to ensure account is active
   - Check if there are any Gmail security alerts

4. **Common Errors:**
   - **Authentication failed**: Wrong password or App Password not generated
   - **Connection timeout**: Check internet connection or firewall
   - **535-5.7.8**: Gmail authentication error - verify App Password

### 4. Testing Email Functionality

After fixing the configuration:
1. Restart the Spring Boot application
2. Try assigning an invigilation from the dashboard
3. Check the console logs for email sending status
4. Check the recipient's inbox (and spam folder)

### 5. Logs to Check

Look for these log messages:
- `Attempting to send email to faculty: ...`
- `Email sent successfully to faculty: ...`
- `Failed to send email to faculty: ...`

These will tell you if emails are being sent and if there are any errors.

