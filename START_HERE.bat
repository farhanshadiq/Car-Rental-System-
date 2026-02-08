@echo off
REM Car Rental System - Master Setup Guide
REM Complete Start-to-Finish Guide

cls
echo.
echo =========================================================
echo        CAR RENTAL SYSTEM - MASTER SETUP GUIDE
echo =========================================================
echo.
echo This guide will help you set up and run the application
echo on Windows in 5 easy steps.
echo.
echo =========================================================
echo                  SYSTEM REQUIREMENTS
echo =========================================================
echo.
echo Required:
echo   - Java 8 or higher
echo   - MySQL 5.7 or higher
echo   - PHP mysql-connector-java-8.0.33.jar
echo.
echo Check Requirements:
echo   - Run: java -version
echo   - Run: mysql --version
echo   - Download: https://dev.mysql.com/downloads/connector/j/
echo.
echo =========================================================
echo                     STEP-BY-STEP SETUP
echo =========================================================
echo.
echo STEP 1: Verify Java Installation
echo ________________________________________
echo.
java -version
echo.
if errorlevel 1 (
    echo [ERROR] Java not found!
    echo Please install Java from:
    echo https://www.oracle.com/java/technologies/downloads/
    echo.
    pause
    exit /b 1
)
echo [OK] Java is installed
echo.
echo.

echo STEP 2: Start MySQL Server
echo ________________________________________
echo.
echo MySQL must be running before setup!
echo.
echo To start MySQL (choose one):
echo   Option A: Services (Windows)
echo     1. Press: Win + R
echo     2. Type: services.msc
echo     3. Find: MySQL80 (or similar)
echo     4. Right-click: Restart
echo.
echo   Option B: Command Prompt (Admin)
echo     1. Open Command Prompt as Administrator
echo     2. Run: net start MySQL80
echo.
echo   Option C: MySQL Shell
echo     1. Open Command Prompt
echo     2. Run: mysql -u root
echo     (If this works, MySQL is running)
echo.
pause
echo.

echo STEP 3: Download MySQL JDBC Driver
echo ________________________________________
echo.
if not exist "mysql-connector-java-8.0.33.jar" (
    echo MySQL JDBC Driver not found!
    echo.
    echo Option A: Automatic Download
    echo   Run: download-jdbc.bat
    echo.
    echo Option B: Manual Download
    echo   1. Visit: https://dev.mysql.com/downloads/connector/j/
    echo   2. Download: mysql-connector-java-8.0.33.jar
    echo   3. Place in: %CD%
    echo.
    echo Would you like to download now?
    set /p download="(Y/N): "
    if /i "!download!"=="Y" (
        call download-jdbc.bat
    ) else (
        echo Please complete Step 3 before continuing
        pause
    )
) else (
    echo [OK] MySQL JDBC Driver found
    dir /B mysql-connector-java-8.0.33.jar
)
echo.
echo.

echo STEP 4: Setup Database
echo ________________________________________
echo.
echo Creating database and tables...
echo.
set /p dbpass="Enter MySQL root password (or press Enter for blank): "

if "!dbpass!"=="" (
    mysql -u root < database_setup.sql
) else (
    mysql -u root -p!dbpass! < database_setup.sql
)

if errorlevel 1 (
    echo.
    echo [ERROR] Database setup failed!
    echo.
    echo Possible issues:
    echo   - MySQL not running
    echo   - Wrong password
    echo   - MySQL not in system PATH
    echo.
    echo Try running manually:
    echo   1. Open Command Prompt
    echo   2. Run: mysql -u root -p
    echo   3. Copy contents of database_setup.sql
    echo   4. Paste into MySQL
    echo.
    pause
    exit /b 1
) else (
    echo [OK] Database setup completed
)
echo.
echo.

echo STEP 5: Compile and Run
echo ________________________________________
echo.
echo Compiling source code...
echo This may take a few moments...
echo.

if not exist "bin" mkdir bin

call compile.bat

if errorlevel 1 (
    echo.
    echo [ERROR] Compilation failed!
    echo.
    echo Check error messages above and try again.
    echo.
    pause
    exit /b 1
) else (
    echo [OK] Compilation completed successfully
)
echo.
echo.

cls
echo.
echo =========================================================
echo              SETUP COMPLETE AND VERIFIED!
echo =========================================================
echo.
echo Starting Car Rental System...
echo.
pause
echo.

call run.bat
