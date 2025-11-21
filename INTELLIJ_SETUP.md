# IntelliJ IDEA Setup Instructions

## How to Enable the Main Class Run Button in IntelliJ IDEA

If the run button is disabled for `ExamDutyApplication.java`, follow these steps:

### Method 1: Import as Maven Project (Recommended)

1. **Open the Project:**
   - In IntelliJ IDEA, go to `File` → `Open`
   - Navigate to `C:\Users\yella\Desktop\examduty\backend`
   - Select the `backend` folder and click `OK`

2. **Import Maven Project:**
   - IntelliJ should automatically detect it's a Maven project
   - If prompted, click `Import Maven Project` or `Trust Project`
   - Wait for Maven to download dependencies and index the project

3. **Set Project SDK:**
   - Go to `File` → `Project Structure` (or press `Ctrl+Alt+Shift+S`)
   - Click on `Project` in the left sidebar
   - Under `Project SDK`, select Java 17 (or install it if not available)
   - Under `Project language level`, select `17 - Sealed types, always-strict floating-point semantics`
   - Click `OK`

4. **Reimport Maven Project:**
   - Right-click on `pom.xml` in the project tree
   - Select `Maven` → `Reload Project`
   - Wait for the import to complete

5. **Verify Main Class:**
   - Open `ExamDutyApplication.java`
   - You should see a green triangle (run button) next to the `main` method
   - If not, right-click in the class and select `Run 'ExamDutyApplication.main()'`

### Method 2: Manual Run Configuration

1. **Create Run Configuration:**
   - Go to `Run` → `Edit Configurations...`
   - Click the `+` button and select `Spring Boot`
   - Set the following:
     - **Name:** `ExamDutyApplication`
     - **Main class:** `com.examduty.ExamDutyApplication`
     - **Module:** `exam-duty-backend`
     - **Working directory:** `$MODULE_DIR$`
   - Click `OK`

2. **Run the Application:**
   - Select the configuration from the run dropdown
   - Click the green run button

### Method 3: Enable Annotation Processing

1. **Enable Annotation Processing:**
   - Go to `File` → `Settings` (or `Ctrl+Alt+S`)
   - Navigate to `Build, Execution, Deployment` → `Compiler` → `Annotation Processors`
   - Check `Enable annotation processing`
   - Click `OK`

2. **Invalidate Caches:**
   - Go to `File` → `Invalidate Caches...`
   - Check all options and click `Invalidate and Restart`
   - Wait for IntelliJ to restart and reindex

### Method 4: Right-Click Run

1. **Direct Run:**
   - Open `ExamDutyApplication.java`
   - Right-click anywhere in the class
   - Select `Run 'ExamDutyApplication.main()'`
   - This will create a run configuration automatically

### Troubleshooting

**If the run button is still disabled:**

1. **Check Project Structure:**
   - `File` → `Project Structure` → `Modules`
   - Ensure the module is recognized
   - Check that `src/main/java` is marked as `Sources` (blue folder)
   - Check that `src/main/resources` is marked as `Resources` (yellow folder)

2. **Check Java Version:**
   - Make sure Java 17 is installed
   - `File` → `Project Structure` → `Project` → Set SDK to Java 17

3. **Rebuild Project:**
   - `Build` → `Rebuild Project`
   - Wait for the rebuild to complete

4. **Check Maven Settings:**
   - `File` → `Settings` → `Build, Execution, Deployment` → `Build Tools` → `Maven`
   - Ensure Maven is properly configured
   - Click `Apply` and `OK`

5. **Manual Maven Import:**
   - Open Maven tool window (usually on the right side)
   - Click the refresh icon to reload Maven projects
   - Expand `exam-duty-backend` → `Plugins` → `spring-boot`
   - You should see `spring-boot:run` option

## Quick Fix Summary

1. Right-click on `pom.xml` → `Maven` → `Reload Project`
2. `File` → `Invalidate Caches` → `Invalidate and Restart`
3. Right-click in `ExamDutyApplication.java` → `Run 'ExamDutyApplication.main()'`

This should enable the run button and allow you to run the Spring Boot application.

