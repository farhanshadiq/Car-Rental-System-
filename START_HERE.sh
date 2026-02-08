#!/bin/bash

# Car Rental System - Master Setup Guide for Linux/Mac
# Complete Start-to-Finish Guide

clear
echo ""
echo "========================================================="
echo "        CAR RENTAL SYSTEM - MASTER SETUP GUIDE"
echo "========================================================="
echo ""
echo "This guide will help you set up and run the application"
echo "on Linux/Mac in 5 easy steps."
echo ""
echo "========================================================="
echo "                  SYSTEM REQUIREMENTS"
echo "========================================================="
echo ""
echo "Required:"
echo "   - Java 8 or higher"
echo "   - MySQL 5.7 or higher"
echo "   - mysql-connector-java-8.0.33.jar"
echo ""
echo "Check Requirements:"
echo "   - Run: java -version"
echo "   - Run: mysql --version"
echo "   - Download: https://dev.mysql.com/downloads/connector/j/"
echo ""
echo "========================================================="
echo "                     STEP-BY-STEP SETUP"
echo "========================================================="
echo ""

# STEP 1: Verify Java Installation
echo "STEP 1: Verify Java Installation"
echo "________________________________________"
echo ""

if ! command -v java &> /dev/null; then
    echo "[ERROR] Java not found!"
    echo "Please install Java from:"
    echo "https://www.oracle.com/java/technologies/downloads/"
    echo ""
    exit 1
fi

java -version
echo ""
echo "[OK] Java is installed"
echo ""
echo ""

# STEP 2: Start MySQL Server
echo "STEP 2: Start MySQL Server"
echo "________________________________________"
echo ""
echo "MySQL must be running before setup!"
echo ""
echo "To start MySQL (choose one):"
echo "   Linux:"
echo "     sudo systemctl start mysql"
echo "     or"
echo "     sudo service mysql start"
echo ""
echo "   macOS:"
echo "     brew services start mysql"
echo ""
read -p "Press Enter when MySQL is running..."
echo ""

# STEP 3: Download MySQL JDBC Driver
echo "STEP 3: Download MySQL JDBC Driver"
echo "________________________________________"
echo ""

if [ ! -f "mysql-connector-java-8.0.33.jar" ]; then
    echo "MySQL JDBC Driver not found!"
    echo ""
    echo "Option A: Automatic Download"
    echo "   Run: ./download-jdbc.sh"
    echo ""
    echo "Option B: Manual Download"
    echo "   1. Visit: https://dev.mysql.com/downloads/connector/j/"
    echo "   2. Download: mysql-connector-java-8.0.33.jar"
    echo "   3. Place in: $(pwd)"
    echo ""
    read -p "Download now? (y/n): " download
    if [[ $download == "y" || $download == "Y" ]]; then
        chmod +x download-jdbc.sh
        ./download-jdbc.sh
    else
        echo "Please complete Step 3 before continuing"
        exit 1
    fi
else
    echo "[OK] MySQL JDBC Driver found"
    ls -lh mysql-connector-java-8.0.33.jar
fi
echo ""
echo ""

# STEP 4: Setup Database
echo "STEP 4: Setup Database"
echo "________________________________________"
echo ""
echo "Creating database and tables..."
echo ""

read -s -p "Enter MySQL root password (or press Enter for blank): " dbpass
echo ""

if [ -z "$dbpass" ]; then
    mysql -u root < database_setup.sql
else
    mysql -u root -p"$dbpass" < database_setup.sql
fi

if [ $? -ne 0 ]; then
    echo ""
    echo "[ERROR] Database setup failed!"
    echo ""
    echo "Possible issues:"
    echo "   - MySQL not running"
    echo "   - Wrong password"
    echo "   - MySQL not in system PATH"
    echo ""
    echo "Try running manually:"
    echo "   1. Open Terminal"
    echo "   2. Run: mysql -u root -p"
    echo "   3. Copy contents of database_setup.sql"
    echo "   4. Paste into MySQL"
    echo ""
    exit 1
else
    echo "[OK] Database setup completed"
fi
echo ""
echo ""

# STEP 5: Compile and Run
echo "STEP 5: Compile and Run"
echo "________________________________________"
echo ""
echo "Compiling source code..."
echo "This may take a few moments..."
echo ""

mkdir -p bin
chmod +x compile.sh
./compile.sh

if [ $? -ne 0 ]; then
    echo ""
    echo "[ERROR] Compilation failed!"
    echo ""
    echo "Check error messages above and try again."
    echo ""
    exit 1
else
    echo "[OK] Compilation completed successfully"
fi
echo ""
echo ""

clear
echo ""
echo "========================================================="
echo "              SETUP COMPLETE AND VERIFIED!"
echo "========================================================="
echo ""
echo "Starting Car Rental System..."
echo ""
read -p "Press Enter to continue..."
echo ""

chmod +x run.sh
./run.sh
