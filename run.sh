#!/bin/bash

# Run script for Car Rental System (Linux/Mac)

BIN_DIR="bin"
JDBC_JAR="mysql-connector-java-8.0.33.jar"

echo "Starting Car Rental System..."
echo ""

java -cp "$BIN_DIR:$JDBC_JAR" Main
