#!/bin/bash

# Car Rental System - Download MySQL JDBC Driver
# This script downloads the MySQL JDBC driver if not present

echo "============================================"
echo "  Downloading MySQL JDBC Driver"
echo "============================================"
echo ""

if [ -f "mysql-connector-java-8.0.33.jar" ]; then
    echo "[OK] MySQL JDBC Driver already exists"
    ls -lh mysql-connector-java-8.0.33.jar
    exit 0
fi

echo "Downloading MySQL Connector/J..."
echo ""

# Try using curl
if command -v curl &> /dev/null; then
    echo "Using curl to download..."
    curl -L -o mysql-connector-java-8.0.33.jar \
        'https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar'
    
    if [ -f "mysql-connector-java-8.0.33.jar" ]; then
        echo "[SUCCESS] Download completed!"
        ls -lh mysql-connector-java-8.0.33.jar
    else
        echo "[ERROR] Download failed"
        exit 1
    fi
# Try using wget
elif command -v wget &> /dev/null; then
    echo "Using wget to download..."
    wget -O mysql-connector-java-8.0.33.jar \
        'https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar'
    
    if [ -f "mysql-connector-java-8.0.33.jar" ]; then
        echo "[SUCCESS] Download completed!"
        ls -lh mysql-connector-java-8.0.33.jar
    else
        echo "[ERROR] Download failed"
        exit 1
    fi
else
    echo "[ERROR] Neither curl nor wget found"
    echo ""
    echo "Please download manually from:"
    echo "https://dev.mysql.com/downloads/connector/j/"
    echo ""
    echo "Place the file in: $(pwd)"
    exit 1
fi

echo ""
echo "Download complete!"
echo ""
