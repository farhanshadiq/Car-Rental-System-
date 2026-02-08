#!/bin/bash

# Car Rental System - Complete Setup Wizard
# Automated setup for Linux/Mac

echo ""
echo "============================================="
echo "  Car Rental System - Complete Setup Wizard"
echo "============================================="
echo ""

# Step 1: Check Java
echo "[STEP 1/5] Checking Java Installation..."
if ! command -v java &> /dev/null; then
    echo ""
    echo "[ERROR] Java is NOT installed!"
    echo ""
    echo "Please install Java 8 or higher from:"
    echo "https://www.oracle.com/java/technologies/downloads/"
    echo ""
    exit 1
fi
echo "[OK] Java is installed"
java -version
echo ""

# Step 2: Check/Download JDBC Driver
echo "[STEP 2/5] Checking MySQL JDBC Driver..."
if [ ! -f "mysql-connector-java-8.0.33.jar" ]; then
    echo ""
    echo "[WARNING] MySQL JDBC Driver not found"
    echo ""
    read -p "Download now? (y/n): " download
    if [[ $download == "y" || $download == "Y" ]]; then
        chmod +x download-jdbc.sh
        ./download-jdbc.sh
    else
        echo ""
        echo "Please download MySQL JDBC Driver from:"
        echo "https://dev.mysql.com/downloads/connector/j/"
        echo ""
        echo "Place in: $(pwd)"
        echo ""
        exit 1
    fi
fi
echo "[OK] MySQL JDBC Driver found"
echo ""

# Step 3: Database Setup
echo "[STEP 3/5] Database Setup..."
echo ""
echo "Ensure MySQL Server is running!"
echo ""
read -p "Setup database now? (y/n): " setupdb
if [[ $setupdb == "y" || $setupdb == "Y" ]]; then
    echo ""
    read -s -p "Enter MySQL root password (or press Enter for no password): " dbpass
    echo ""
    
    if [ -z "$dbpass" ]; then
        mysql -u root < database_setup.sql
    else
        mysql -u root -p"$dbpass" < database_setup.sql
    fi
    
    if [ $? -eq 0 ]; then
        echo "[OK] Database setup completed"
    else
        echo "[ERROR] Database setup failed"
    fi
else
    echo "[SKIPPED] Please run: mysql -u root -p < database_setup.sql"
fi
echo ""

# Step 4: Compile
echo "[STEP 4/5] Compiling Source Code..."
mkdir -p bin
chmod +x compile.sh
./compile.sh

if [ $? -eq 0 ]; then
    echo "[OK] Compilation completed"
else
    echo "[ERROR] Compilation failed"
    exit 1
fi
echo ""

# Step 5: Ready to Run
echo "[STEP 5/5] Setup Complete!"
echo ""
echo "============================================="
echo "  Setup Successfully Completed!"
echo "============================================="
echo ""
echo "To start the application, run:"
echo "  ./run.sh"
echo ""
read -p "Start application now? (y/n): " start
if [[ $start == "y" || $start == "Y" ]]; then
    clear
    chmod +x run.sh
    ./run.sh
fi
