#!/bin/bash

# Car Rental System - Linux/Mac Setup Helper

echo "============================================"
echo "  Car Rental System - Setup Assistant"
echo "============================================"
echo ""

# Check Java
echo "Checking Java Installation..."
if command -v java &> /dev/null; then
    echo "[OK] Java is installed"
    java -version
    echo ""
else
    echo "[ERROR] Java is NOT installed"
    echo ""
    echo "Please install Java from:"
    echo "https://www.oracle.com/java/technologies/downloads/"
    echo ""
    exit 1
fi

# Check MySQL
echo "Checking MySQL Installation..."
if command -v mysql &> /dev/null; then
    echo "[OK] MySQL client found"
    mysql --version
    echo ""
else
    echo "[WARNING] MySQL client not found"
    echo "Please ensure MySQL Server is installed"
    echo "Download from: https://www.mysql.com/downloads/"
    echo ""
fi

# Check MySQL JDBC Driver
echo "Checking MySQL JDBC Driver..."
if [ -f "mysql-connector-java-8.0.33.jar" ]; then
    echo "[OK] MySQL JDBC Driver found"
else
    echo "[WARNING] MySQL JDBC Driver NOT found"
    echo "Expected file: mysql-connector-java-8.0.33.jar"
    echo ""
    echo "Download from: https://dev.mysql.com/downloads/connector/j/"
    echo "Place JAR file in: $(pwd)"
    echo ""
fi

echo ""
echo "============================================"
echo "  Next Steps:"
echo "============================================"
echo ""
echo "1. Ensure MySQL Server is running"
echo "   - Linux: sudo systemctl start mysql"
echo "   - Mac: brew services start mysql"
echo ""
echo "2. Setup Database:"
echo "   - Run: mysql -u root -p < database_setup.sql"
echo "   - Enter your MySQL root password"
echo ""
echo "3. Update Database Config (if needed):"
echo "   - Edit: config/database.properties"
echo "   - Set correct username and password"
echo ""
echo "4. Compile Code:"
echo "   - Run: ./compile.sh"
echo ""
echo "5. Run Application:"
echo "   - Run: ./run.sh"
echo ""
echo "============================================"
echo ""
