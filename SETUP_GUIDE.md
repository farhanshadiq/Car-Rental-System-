# SETUP GUIDE FOR CAR RENTAL SYSTEM

## Prerequisites

1. **Java Development Kit (JDK)**
   - Version 8 or higher
   - Download from: https://www.oracle.com/java/technologies/downloads/

2. **MySQL Server**
   - Version 5.7 or higher
   - Download from: https://www.mysql.com/downloads/
   - Or use MariaDB as alternative

3. **MySQL JDBC Driver**
   - Download mysql-connector-java JAR file
   - Link: https://dev.mysql.com/downloads/connector/j/
   - Or use version 8.0.33 (included reference)

## Step-by-Step Installation

### Step 1: Prepare MySQL Database

1. Start MySQL Server
   - Windows: Start from Services or MySQL Command Line Client
   - Linux/Mac: `brew services start mysql` or `sudo systemctl start mysql`

2. Run database setup script:
   ```bash
   mysql -u root -p < database_setup.sql
   ```
   
   Or if MySQL is configured without password:
   ```bash
   mysql -u root < database_setup.sql
   ```

3. Verify database creation:
   ```bash
   mysql -u root -p
   > use car_rental_db;
   > show tables;
   ```
   You should see: users, cars, rentals tables

### Step 2: Configure Database Connection

1. Edit `config/database.properties`:
   ```properties
   db.url=jdbc:mysql://localhost:3306/car_rental_db
   db.username=root
   db.password=YOUR_PASSWORD
   db.driver=com.mysql.cj.jdbc.Driver
   ```

2. Update username and password if different from default

### Step 3: Prepare MySQL JDBC Driver

1. Download mysql-connector-java JAR file
   - Latest version: https://dev.mysql.com/downloads/connector/j/
   - Current reference: mysql-connector-java-8.0.33.jar

2. Place JAR file in project root directory:
   ```
   Car Rental System/
   ├── mysql-connector-java-8.0.33.jar  ← Place here
   ├── src/
   ├── config/
   └── compile.bat
   ```

### Step 4: Compile Project

#### Windows Users:
```bash
compile.bat
```

#### Linux/Mac Users:
```bash
chmod +x compile.sh
./compile.sh
```

#### Manual Compilation (Any OS):
```bash
# Create bin directory
mkdir bin

# Compile database module
javac -d bin src/database/DatabaseConnection.java

# Compile models
javac -d bin -cp "bin:mysql-connector-java-8.0.33.jar" src/models/*.java

# Compile services  
javac -d bin -cp "bin:mysql-connector-java-8.0.33.jar" src/services/*.java

# Compile GUI
javac -d bin -cp "bin:mysql-connector-java-8.0.33.jar" src/gui/*.java

# Compile main
javac -d bin -cp "bin:mysql-connector-java-8.0.33.jar" src/Main.java
```

### Step 5: Run Application

#### Windows Users:
```bash
run.bat
```

#### Linux/Mac Users:
```bash
./run.sh
```

#### Manual Execution (Any OS):
```bash
java -cp "bin:mysql-connector-java-8.0.33.jar" Main
```

## Default Test Accounts

### Admin Account:
- Username: `admin`
- Password: `admin123`

### Regular User Account:
- Username: `testuser`
- Password: `password123`
- Initial Balance: $500.00

### Test Cars Available:
1. Toyota Corolla - $50.00
2. Honda Civic - $55.00
3. Ford Focus - $48.00
4. BMW 3 Series - $100.00
5. Mercedes C-Class - $120.00

## Troubleshooting

### Connection Error: "Communications link failure"
- Ensure MySQL Server is running
- Check database credentials in `config/database.properties`
- Verify database name is `car_rental_db`

### ClassNotFoundException: com.mysql.cj.jdbc.Driver
- Ensure mysql-connector-java JAR is in classpath
- JAR file must be in project root directory
- Check JAR filename matches compile/run scripts

### "Access denied for user 'root'@'localhost'"
- Update password in `config/database.properties`
- Make sure MySQL user account password matches

### Compilation Errors
- Ensure Java 8+ is installed: `java -version`
- Check all .java files are in correct directories
- Verify MySQL JDBC JAR is present

### No Data in Tables
- Re-run: `mysql -u root -p < database_setup.sql`
- Or manually insert sample data via MySQL CLI
- Click "Refresh" buttons in application

## File Structure

```
Car Rental System/
├── src/
│   ├── models/              # Data models
│   │   ├── User.java
│   │   ├── Car.java
│   │   └── Rental.java
│   ├── services/            # Business logic
│   │   ├── UserService.java
│   │   ├── CarService.java
│   │   └── RentalService.java
│   ├── gui/                 # GUI components
│   │   ├── LoginFrame.java
│   │   ├── RegisterFrame.java
│   │   ├── CustomerDashboard.java
│   │   └── AdminDashboard.java
│   ├── database/            # Database connection
│   │   └── DatabaseConnection.java
│   └── Main.java            # Entry point
├── config/
│   └── database.properties  # Database configuration
├── bin/                     # Compiled classes (auto-created)
├── compile.bat              # Windows compile script
├── compile.sh               # Linux/Mac compile script
├── run.bat                  # Windows run script
├── run.sh                   # Linux/Mac run script
├── database_setup.sql       # SQL schema and sample data
├── README.md                # Main documentation
└── SETUP_GUIDE.md          # This file
```

## IDE Setup (Optional)

### IntelliJ IDEA:
1. File → Open → Select project folder
2. Add MySQL JDBC driver to project libraries
3. Run → Run 'Main'

### VS Code with Java Extension:
1. Install Extension Pack for Java
2. Open project folder
3. Configure launch.json for MySQL JDBC classpath
4. Run via Terminal: `java -cp "bin:mysql-connector-java-8.0.33.jar" Main`

### Eclipse:
1. Create new Java Project
2. Import src folder content
3. Add MySQL JDBC driver to Build Path
4. Run as Java Application

## Database Maintenance

### Backup Database:
```bash
mysqldump -u root -p car_rental_db > backup.sql
```

### Restore Database:
```bash
mysql -u root -p car_rental_db < backup.sql
```

### Reset Database:
```bash
mysql -u root -p
> drop database car_rental_db;
> exit;
mysql -u root -p < database_setup.sql
```

## Performance Tips

1. Ensure MySQL is running with sufficient memory
2. Use indexed queries for faster searches
3. Clear old rental records periodically
4. Monitor database size and optimize tables

## Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| JAR not found | Place MySQL JDBC JAR in project root |
| Connection refused | Start MySQL Server first |
| Wrong password | Update config/database.properties |
| Port 3306 in use | Change MySQL port or kill process |
| Class not found | Recompile with correct classpath |

## Next Steps

After successful setup:
1. Register a new customer account
2. Login with admin account to add more cars
3. Rent cars from customer account
4. Return cars and check balance updates
5. Admin can view all rental history

## Support & Documentation

- See README.md for feature descriptions
- Check code comments for implementation details
- Review database_setup.sql for schema details
- Check console output for any error messages

---

For any issues, ensure:
✓ Java is installed and in PATH
✓ MySQL is running and accessible
✓ MySQL JDBC driver is present
✓ Database is created and populated
✓ config/database.properties is correct
