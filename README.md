# Car Rental System

A Java-based desktop application for managing car rentals with a graphical user interface built using Swing and MySQL database.

## Features

### Customer Features:
- User Registration and Login
- View Available Cars
- Rent Cars
- Return Cars
- Check Account Balance
- Add Money to Account
- View Rental History

### Admin Features:
- Admin Login
- Add New Cars
- Update Car Details
- Remove Cars
- View All Rentals
- Monitor Rental Operations

## System Requirements

- Java 8 or higher
- MySQL Server 5.7 or higher
- MySQL JDBC Driver (mysql-connector-java)

## Installation

### 1. Database Setup

1. Open MySQL Workbench or MySQL Command Line
2. Run the SQL script to create the database:
   ```bash
   mysql -u root -p < database_setup.sql
   ```
   Or copy the contents of `database_setup.sql` and execute in MySQL

3. Update database credentials (if needed) in `config/database.properties`

### 2. Project Setup

1. Extract/clone the project files
2. Ensure all `.java` files are in their respective package directories:
   - `src/models/` - Data models (User, Car, Rental)
   - `src/services/` - Business logic (UserService, CarService, RentalService)
   - `src/gui/` - GUI components (LoginFrame, RegisterFrame, CustomerDashboard, AdminDashboard)
   - `src/database/` - Database connection (DatabaseConnection)
   - `src/Main.java` - Application entry point

3. Add MySQL JDBC Driver to your classpath:
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Or use: `mysql-connector-java-8.0.33.jar` (or latest version)

### 3. Compilation

```bash
javac -d bin src/database/DatabaseConnection.java
javac -d bin -cp ".:mysql-connector-java-8.0.33.jar" src/models/*.java
javac -d bin -cp ".:mysql-connector-java-8.0.33.jar" src/services/*.java
javac -d bin -cp ".:mysql-connector-java-8.0.33.jar" src/gui/*.java
javac -d bin -cp ".:mysql-connector-java-8.0.33.jar" src/Main.java
```

### 4. Execution

```bash
java -cp "bin:mysql-connector-java-8.0.33.jar" Main
```

## Default Login Credentials

### Admin Account:
- Username: `admin`
- Password: `admin123`

### Test User Account:
- Username: `testuser`
- Password: `password123`
- Balance: $500

## Database Schema

### Users Table:
- `id` - Unique user identifier
- `username` - Unique username
- `password` - User password
- `balance` - Account balance
- `is_admin` - Admin flag (0/1)

### Cars Table:
- `id` - Unique car identifier
- `model` - Car model name
- `rent_price` - Daily rental price
- `available` - Availability status (1/0)

### Rentals Table:
- `rental_id` - Unique rental identifier
- `user_id` - User ID (foreign key)
- `car_id` - Car ID (foreign key)
- `returned` - Return status (0/1)
- `rental_date` - Rental timestamp

## Project Structure

```
Car Rental System/
├── src/
│   ├── models/
│   │   ├── User.java
│   │   ├── Car.java
│   │   └── Rental.java
│   ├── services/
│   │   ├── UserService.java
│   │   ├── CarService.java
│   │   └── RentalService.java
│   ├── gui/
│   │   ├── LoginFrame.java
│   │   ├── RegisterFrame.java
│   │   ├── CustomerDashboard.java
│   │   └── AdminDashboard.java
│   ├── database/
│   │   └── DatabaseConnection.java
│   └── Main.java
├── config/
│   └── database.properties
├── database_setup.sql
└── README.md
```

## Key Features Implementation

### Transaction Management:
- Used `setAutoCommit(false)`, `commit()`, and `rollback()` for atomic operations
- Applies to rental and return operations

### Security:
- SQL Injection Prevention: Uses PreparedStatements
- Role-based Access Control: Admin vs Customer roles

### Error Handling:
- Try-catch blocks for SQL exceptions
- Input validation for all user inputs
- User-friendly error dialogs

### GUI Design:
- Clean, intuitive interface using Java Swing
- JTabbedPane for organizing features
- JTable for data display
- GridBagLayout for responsive design

## Usage Guide

### For Customers:
1. Launch application and register a new account
2. Login with credentials
3. View available cars in the "Available Cars" tab
4. Click "Rent" to rent a car (balance will be deducted)
5. View your rentals in "My Rentals" tab
6. Return a car when done (car becomes available)
7. Add money to your account via "Add Money" tab

### For Admins:
1. Login with admin credentials
2. Go to "Manage Cars" tab to add/update/remove cars
3. Go to "View All Rentals" to monitor all rental activities
4. Add new cars with model name and rental price
5. Update car details as needed
6. Remove cars that are not currently rented

## Troubleshooting

### Connection Issues:
- Ensure MySQL Server is running
- Verify database credentials in `database.properties`
- Check MySQL JDBC driver is in classpath

### Compilation Errors:
- Ensure MySQL JDBC driver JAR file is in classpath
- Check all files are in correct package directories
- Verify Java version is 8 or higher

### No Data Display:
- Run `database_setup.sql` to populate sample data
- Refresh tables using the "Refresh" button
- Check database connection in console output

## Future Enhancements

- Password hashing using BCrypt
- Web-based interface using Spring MVC
- Email notifications for rentals
- Advanced reporting and analytics
- Mobile app integration
- Payment gateway integration
- Insurance options for rentals

## Notes

- Current implementation stores passwords in plain text (add hashing for production)
- No user authentication tokens (implement JWT for web version)
- All transactions are local (consider cloud deployment)
- Database runs on local MySQL (migrate to cloud DB for production)

## License

This project is provided for educational purposes.

## Support

For issues or questions, please review the code comments and README documentation.
