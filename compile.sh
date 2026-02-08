#!/bin/bash

# Compilation script for Car Rental System (Linux/Mac)

echo "Compiling Car Rental System..."
echo ""

# Set paths
SRC_DIR="src"
BIN_DIR="bin"
JDBC_JAR="mysql-connector-java-8.0.33.jar"

# Create bin directory if it doesn't exist
mkdir -p "$BIN_DIR"

# Compile database package
echo "Compiling database package..."
javac -d "$BIN_DIR" "$SRC_DIR/database/DatabaseConnection.java"

# Compile models package
echo "Compiling models package..."
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/models/User.java"
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/models/Car.java"
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/models/Rental.java"

# Compile services package
echo "Compiling services package..."
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/services/UserService.java"
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/services/CarService.java"
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/services/RentalService.java"

# Compile GUI package
echo "Compiling GUI package..."
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/gui/LoginFrame.java"
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/gui/RegisterFrame.java"
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/gui/CustomerDashboard.java"
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/gui/AdminDashboard.java"

# Compile main class
echo "Compiling Main class..."
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JDBC_JAR" "$SRC_DIR/Main.java"

echo ""
echo "Compilation completed!"
echo "To run the application, use: ./run.sh"
