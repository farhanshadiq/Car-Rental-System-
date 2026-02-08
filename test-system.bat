@echo off
REM Car Rental System - Testing Suite
REM Comprehensive testing script

cls
echo.
echo =============================================
echo  Car Rental System - Testing Suite
echo =============================================
echo.

REM Check if database exists
echo Verifying database setup...
mysql -u root -e "USE car_rental_db; SELECT COUNT(*) FROM users;" >nul 2>&1

if errorlevel 1 (
    echo [ERROR] Database not found or MySQL not running
    echo.
    echo Please run: mysql -u root -p less database_setup.sql
    echo.
    pause
    exit /b 1
)

echo [OK] Database is set up
echo.

REM Count users
echo Verifying sample data...
for /f "delims=" %%A in ('mysql -u root -N -e "USE car_rental_db; SELECT COUNT(*) FROM users;"') do set user_count=%%A
echo Users in database: %user_count%

for /f "delims=" %%A in ('mysql -u root -N -e "USE car_rental_db; SELECT COUNT(*) FROM cars;"') do set car_count=%%A
echo Cars in database: %car_count%

for /f "delims=" %%A in ('mysql -u root -N -e "USE car_rental_db; SELECT COUNT(*) FROM rentals;"') do set rental_count=%%A
echo Rentals in database: %rental_count%
echo.

REM Check compiled classes
echo Verifying compiled classes...
if exist "bin\Main.class" (
    echo [OK] Main class compiled
) else (
    echo [ERROR] Main class not found
    echo Please run: compile.bat
    pause
    exit /b 1
)

if exist "bin\gui\LoginFrame.class" (
    echo [OK] GUI classes compiled
) else (
    echo [ERROR] GUI classes not found
    pause
    exit /b 1
)

if exist "bin\services\UserService.class" (
    echo [OK] Service classes compiled
) else (
    echo [ERROR] Service classes not found
    pause
    exit /b 1
)

echo.
echo =============================================
echo  All Tests Passed!
echo =============================================
echo.
echo System is ready for use.
echo.
echo Next steps:
echo   - Run: run.bat
echo   - Login with: admin / admin123
echo   - Or: testuser / password123
echo.
pause
