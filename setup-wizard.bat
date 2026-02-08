@echo off
REM Car Rental System - Complete Setup Wizard
REM Automated setup for Windows

setlocal enabledelayedexpansion

echo.
echo =============================================
echo  Car Rental System - Complete Setup Wizard
echo =============================================
echo.

REM Step 1: Check Java
echo [STEP 1/5] Checking Java Installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo.
    echo [ERROR] Java is NOT installed!
    echo.
    echo Please install Java 8 or higher from:
    echo https://www.oracle.com/java/technologies/downloads/
    echo.
    echo After installation, restart this script.
    echo.
    pause
    exit /b 1
)
echo [OK] Java is installed
echo.

REM Step 2: Check/Download JDBC Driver
echo [STEP 2/5] Checking MySQL JDBC Driver...
if not exist "mysql-connector-java-8.0.33.jar" (
    echo.
    echo [WARNING] MySQL JDBC Driver not found
    echo.
    set /p download="Download now? (Y/N): "
    if /i "!download!"=="Y" (
        call download-jdbc.bat
    ) else (
        echo.
        echo Please download MySQL JDBC Driver from:
        echo https://dev.mysql.com/downloads/connector/j/
        echo.
        echo Place in: %CD%
        echo.
        pause
        exit /b 1
    )
)
echo [OK] MySQL JDBC Driver found
echo.

REM Step 3: Database Setup
echo [STEP 3/5] Database Setup...
echo.
echo Ensure MySQL Server is running!
echo.
echo Option 1: Use MySQL Command Line
echo   1. Open Command Prompt as Administrator
echo   2. Run: mysql -u root -p
echo   3. Enter your MySQL root password
echo   4. Copy and paste contents of database_setup.sql
echo.
echo Option 2: Direct execution (if MySQL in PATH)
set /p setupdb="Setup database now? (Y/N): "
if /i "!setupdb!"=="Y" (
    echo.
    set /p dbpass="Enter MySQL root password (or press Enter for no password): "
    if "!dbpass!"=="" (
        mysql -u root < database_setup.sql
    ) else (
        mysql -u root -p!dbpass! < database_setup.sql
    )
    echo [OK] Database setup completed
) else (
    echo [SKIPPED] Please run: mysql -u root -p < database_setup.sql
)
echo.

REM Step 4: Compile
echo [STEP 4/5] Compiling Source Code...
if not exist "bin" mkdir bin
call compile.bat
echo [OK] Compilation completed
echo.

REM Step 5: Ready to Run
echo [STEP 5/5] Setup Complete!
echo.
echo =============================================
echo  Setup Successfully Completed!
echo =============================================
echo.
echo To start the application, run:
echo   run.bat
echo.
echo Or press Enter now to start automatically...
pause

cls
call run.bat
