@echo off
REM Compilation script for Car Rental System

echo Compiling Car Rental System...
echo.

REM Set paths
set SRC_DIR=src
set BIN_DIR=bin
set JDBC_JAR=mysql-connector-java-8.0.33.jar

REM Create bin directory if it doesn't exist
if not exist %BIN_DIR% mkdir %BIN_DIR%

REM Compile database package
echo Compiling database package...
javac -d %BIN_DIR% %SRC_DIR%\database\DatabaseConnection.java

REM Compile models package
echo Compiling models package...
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\models\User.java
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\models\Car.java
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\models\Rental.java

REM Compile services package
echo Compiling services package...
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\services\UserService.java
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\services\CarService.java
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\services\RentalService.java

REM Compile GUI package
echo Compiling GUI package...
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\gui\LoginFrame.java
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\gui\RegisterFrame.java
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\gui\CustomerDashboard.java
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\gui\AdminDashboard.java

REM Compile main class
echo Compiling Main class...
javac -d %BIN_DIR% -cp "%BIN_DIR%;%JDBC_JAR%" %SRC_DIR%\Main.java

echo.
echo Compilation completed!
echo To run the application, use: run.bat
pause
