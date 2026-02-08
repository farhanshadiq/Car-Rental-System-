#!/bin/bash

# Car Rental System - Testing Suite
# Comprehensive testing script

clear
echo ""
echo "============================================="
echo "  Car Rental System - Testing Suite"
echo "============================================="
echo ""

# Check if database exists
echo "Verifying database setup..."
mysql -u root -e "USE car_rental_db; SELECT COUNT(*) FROM users;" &>/dev/null

if [ $? -ne 0 ]; then
    echo "[ERROR] Database not found or MySQL not running"
    echo ""
    echo "Please run: mysql -u root -p less database_setup.sql"
    echo ""
    exit 1
fi

echo "[OK] Database is set up"
echo ""

# Count users
echo "Verifying sample data..."
user_count=$(mysql -u root -N -e "USE car_rental_db; SELECT COUNT(*) FROM users;")
echo "Users in database: $user_count"

car_count=$(mysql -u root -N -e "USE car_rental_db; SELECT COUNT(*) FROM cars;")
echo "Cars in database: $car_count"

rental_count=$(mysql -u root -N -e "USE car_rental_db; SELECT COUNT(*) FROM rentals;")
echo "Rentals in database: $rental_count"
echo ""

# Check compiled classes
echo "Verifying compiled classes..."
if [ -f "bin/Main.class" ]; then
    echo "[OK] Main class compiled"
else
    echo "[ERROR] Main class not found"
    echo "Please run: ./compile.sh"
    exit 1
fi

if [ -f "bin/gui/LoginFrame.class" ]; then
    echo "[OK] GUI classes compiled"
else
    echo "[ERROR] GUI classes not found"
    exit 1
fi

if [ -f "bin/services/UserService.class" ]; then
    echo "[OK] Service classes compiled"
else
    echo "[ERROR] Service classes not found"
    exit 1
fi

echo ""
echo "============================================="
echo "  All Tests Passed!"
echo "============================================="
echo ""
echo "System is ready for use."
echo ""
echo "Next steps:"
echo "   - Run: ./run.sh"
echo "   - Login with: admin / admin123"
echo "   - Or: testuser / password123"
echo ""
