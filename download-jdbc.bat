@echo off
REM Car Rental System - Download MySQL JDBC Driver
REM This script downloads the MySQL JDBC driver if not present

echo ============================================
echo  Downloading MySQL JDBC Driver
echo ============================================
echo.

if exist "mysql-connector-java-8.0.33.jar" (
    echo [OK] MySQL JDBC Driver already exists
    dir mysql-connector-java-8.0.33.jar
    goto end
)

echo Downloading MySQL Connector/J...
echo.

REM Download using PowerShell
powershell -Command "& {
    $url = 'https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar'
    $output = 'mysql-connector-java-8.0.33.jar'
    
    try {
        Write-Host 'Downloading from: ' $url
        $ProgressPreference = 'SilentlyContinue'
        Invoke-WebRequest -Uri $url -OutFile $output
        
        if (Test-Path $output) {
            Write-Host '[SUCCESS] Download completed!'
            Write-Host 'File: ' $output
            Get-Item $output | Select-Object Name, Length
        } else {
            Write-Host '[ERROR] Download failed'
            exit 1
        }
    } catch {
        Write-Host '[ERROR] ' $_
        Write-Host ''
        Write-Host 'Alternative: Download manually from:'
        Write-Host 'https://dev.mysql.com/downloads/connector/j/'
        exit 1
    }
}"

:end
echo.
echo Download complete!
echo.
pause
