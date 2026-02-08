@echo off
REM Run script for Car Rental System

set BIN_DIR=bin
set JDBC_JAR=mysql-connector-java-8.0.33.jar

echo Starting Car Rental System...
echo.

java -cp "%BIN_DIR%;%JDBC_JAR%" Main

pause
