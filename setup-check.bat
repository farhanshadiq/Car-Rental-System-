@echo off
REM Car Rental System - Windows Setup Helper
REM This script checks dependencies and provides setup assistance

echo ============================================
echo  Car Rental System - Setup Assistant
echo ============================================
echo.

REM Check Java
echo Checking Java Installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java is NOT installed or not in PATH
    echo.
    echo Please download and install Java from:
    echo https://www.oracle.com/java/technologies/downloads/
    echo.
    echo After installation, add Java to your system PATH
    pause
    exit /b 1
) else (
    echo [OK] Java is installed
    java -version
    echo.
)

REM Check MySQL
echo Checking MySQL Installation...
mysql --version >nul 2>&1
if errorlevel 1 (
    echo [WARNING] MySQL client not found in PATH
    echo Please ensure MySQL Server is installed and running
    echo Download from: https://www.mysql.com/downloads/
    echo.
) else (
    echo [OK] MySQL client found
    mysql --version
    echo.
)

REM Check MySQL JDBC Driver
echo Checking MySQL JDBC Driver...
if exist "mysql-connector-java-8.0.33.jar" (
    echo [OK] MySQL JDBC Driver found
) else (
    echo [WARNING] MySQL JDBC Driver NOT found
    echo Expected file: mysql-connector-java-8.0.33.jar
    echo.
    echo Download from: https://dev.mysql.com/downloads/connector/j/
    echo Place JAR file in: %CD%
    echo.
)

echo.
echo ============================================
echo  Next Steps:
echo ============================================
echo.
echo 1. Ensure MySQL Server is running
echo    - Windows: services.msc (look for MySQL80 or similar)
echo    - Or run: net start MySQL80
echo.
echo 2. Setup Database:
echo    - Open Command Prompt
echo    - Run: mysql -u root -p < database_setup.sql
echo    - Enter your MySQL root password
echo.
echo 3. Update Database Config (if needed):
echo    - Edit: config\database.properties
echo    - Set correct username and password
echo.
echo 4. Compile Code:
echo    - Run: compile.bat
echo.
echo 5. Run Application:
echo    - Run: run.bat
echo.
echo ============================================
echo.
pause
