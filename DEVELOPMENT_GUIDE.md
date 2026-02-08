# DEVELOPMENT GUIDE

## Architecture Overview

### Three-Tier Architecture

#### 1. Presentation Layer (GUI)
**Location**: `src/gui/`

**Components**:
- **LoginFrame.java** - Login/Register entry point
- **RegisterFrame.java** - New user registration
- **CustomerDashboard.java** - Customer interface
- **AdminDashboard.java** - Admin interface

**Technologies**: Java Swing (JFrame, JPanel, JTable, JButton)

#### 2. Application Layer (Business Logic)
**Location**: `src/services/`

**Components**:
- **UserService.java** - User operations
  - loginUser() - Authenticate user
  - registerUser() - Create new account
  - addMoney() - Balance increase
  - deductMoney() - Balance decrease
  - getUserById() - Retrieve user data

- **CarService.java** - Car management
  - getAllCars() - Get all cars
  - getAvailableCars() - Filter available
  - addCar() - Create new car entry
  - updateCar() - Modify car details
  - removeCar() - Delete car
  - updateCarAvailability() - Update status

- **RentalService.java** - Rental operations
  - rentCar() - Execute rental transaction
  - returnCar() - Process car return
  - getUserRentals() - Get user's rentals
  - getAllRentals() - Get all rentals (admin)

**Technologies**: Pure Java, JDBC, Transaction management

#### 3. Data Layer (Database)
**Location**: `src/database/`

**Components**:
- **DatabaseConnection.java** - JDBC connection management
  - getConnection() - Create/retrieve connection
  - closeConnection() - Clean shutdown
  - Properties-based configuration

**Technologies**: MySQL, JDBC, PreparedStatements

---

## Code Flow Examples

### User Registration Flow
```
LoginFrame.registerButton.click
    ↓
RegisterFrame opens
    ↓
User enters: username, password
    ↓
RegisterFrame.performRegister()
    ↓
UserService.usernameExists(username) → Check if unique
    ↓
UserService.registerUser(username, password)
    ↓
INSERT INTO users TABLE (username, password, balance=0, is_admin=0)
    ↓
Success → LoginFrame
```

### Car Rental Flow
```
CustomerDashboard.rentButton.click
    ↓
Selected car validated
    ↓
CarService.getCarById(carId)
    ↓
Balance validation: user.balance >= car.rentPrice
    ↓
RentalService.rentCar(userId, carId)
    ↓
Transaction Start (setAutoCommit(false))
    ├─ UserService.deductMoney(userId, carPrice)
    ├─ CarService.updateCarAvailability(carId, false)
    └─ INSERT INTO rentals TABLE
    ↓
Transaction Commit
    ↓
Success → Refresh dashboard
```

### Car Return Flow
```
CustomerDashboard.returnButton.click
    ↓
RentalService.returnCar(rentalId)
    ↓
Transaction Start
    ├─ UPDATE rentals SET returned=1
    └─ CarService.updateCarAvailability(carId, true)
    ↓
Transaction Commit
    ↓
Success → Refresh dashboard
```

---

## Key Design Patterns

### 1. Service Layer Pattern
- Business logic separated from GUI
- Reusable across different interfaces
- Easy to test independently

### 2. Transaction Management Pattern
```java
connection.setAutoCommit(false);
try {
    // Multiple operations
    connection.commit();
} catch (Exception e) {
    connection.rollback();
} finally {
    connection.setAutoCommit(true);
}
```

### 3. PreparedStatement Pattern
```java
String query = "SELECT * FROM users WHERE username = ? AND password = ?";
PreparedStatement stmt = connection.prepareStatement(query);
stmt.setString(1, username);
stmt.setString(2, password);
ResultSet rs = stmt.executeQuery();
```

### 4. Model-View Pattern
- Models act as data containers
- Services handle operations
- GUI displays and interacts

---

## Configuration Management

### database.properties
```properties
db.url=jdbc:mysql://localhost:3306/car_rental_db
db.username=root
db.password=
db.driver=com.mysql.cj.jdbc.Driver
```

**How to use**:
```java
Properties props = new Properties();
FileInputStream fis = new FileInputStream("config/database.properties");
props.load(fis);
String url = props.getProperty("db.url");
```

---

## Error Handling Strategy

### Exception Hierarchy
```
SQLException (Database errors)
    ├─ Connection errors
    ├─ SQL syntax errors
    └─ Data integrity errors

NumberFormatException (Input validation)
    └─ Invalid numeric input

General Exception (Catch-all)
    └─ Logged and displayed to user
```

### User Feedback
```java
JOptionPane.showMessageDialog(
    parentComponent, 
    "Error message", 
    "Error", 
    JOptionPane.ERROR_MESSAGE
);
```

---

## Extending the System

### Adding a New Feature

**Example: Email Notifications**

1. **Modify UserService**
```java
public class UserService {
    public void notifyUser(int userId, String message) {
        // Send email
    }
}
```

2. **Update RentalService**
```java
public boolean rentCar(int userId, int carId) {
    // ... existing code ...
    userService.notifyUser(userId, "Car rented successfully");
}
```

3. **Update GUI**
```java
// Show confirmation with email notification option
JOptionPane.showMessageDialog(...);
```

### Adding a New Report

**Example: Revenue Report**

1. **Create ReportService**
```java
public class ReportService {
    public double getTotalRevenue(Date startDate, Date endDate) {
        String query = "SELECT SUM(rent_price) FROM rentals WHERE rental_date BETWEEN ? AND ?";
        // Implementation
    }
}
```

2. **Add to AdminDashboard**
```java
tabbedPane.add("Reports", createReportsPanel());

private JPanel createReportsPanel() {
    // Create report UI
}
```

---

## Testing Approach

### Unit Testing (Manual)
Test each service independently:
```java
UserService userService = new UserService();
User user = userService.loginUser("admin", "admin123");
assert user != null;
assert user.isAdmin() == true;
```

### Integration Testing
Test service interactions:
```java
RentalService rentalService = new RentalService();
boolean success = rentalService.rentCar(1, 1);
// Verify car availability changed
// Verify balance was deducted
// Verify rental record created
```

### User Acceptance Testing
1. Register new account
2. Add balance
3. Rent multiple cars
4. Return cars
5. Check admin functions

---

## Performance Optimization Tips

### Database Level
- Add indexes on frequently queried columns
```sql
CREATE INDEX idx_username ON users(username);
CREATE INDEX idx_available ON cars(available);
```

### Application Level
- Cache car availability
- Lazy load rental history
- Use connection pooling (future enhancement)

### GUI Level
- Use SwingWorker for long operations
- Update tables incrementally
- Dispose unused frames

---

## Security Considerations

### Current Implementation
- ✓ SQL Injection prevention (PreparedStatements)
- ✓ Role-based access control

### To Enhance (Production)
- [ ] Password hashing (BCrypt)
- [ ] Input sanitization
- [ ] HTTPS (if web-based)
- [ ] Audit logging
- [ ] Session management
- [ ] Rate limiting

---

## Debugging Tips

### Enable Verbose Output
```java
System.out.println("Debug: " + variable);
// Or use logger
Logger.getLogger("ClassName").info("Debug message");
```

### Check Database State
```sql
SELECT * FROM users;
SELECT * FROM cars WHERE available = 0;
SELECT * FROM rentals WHERE returned = 0;
```

### Common Issues
1. **Connection Failed**
   - Check MySQL is running
   - Verify credentials
   - Check network connectivity

2. **ClassCastException**
   - Verify data types from database
   - Check table schema

3. **GUI Not Responding**
   - Verify database operation isn't blocking
   - Check thread management
   - Review event listeners

---

## Build and Deployment

### Development Build
```bash
./compile.sh
./run.sh
```

### Production Build
```bash
# Optimize compilation
javac -O -d bin src/**/*.java

# Create JAR file
jar cvf CarRentalSystem.jar -C bin .

# Run JAR
java -cp ".:mysql-connector-java-8.0.33.jar" -jar CarRentalSystem.jar
```

---

## Version Control Integration

### .gitignore
```
bin/
*.class
*.log
config/database.properties
```

### Commit Structure
```
Commit: Add user registration feature
- Add RegisterFrame.java
- Update UserService.registerUser()
- Add unique username validation

Commit: Fix car rental transaction
- Improve rollback handling
- Add transaction logging
```

---

## Documentation Standards

### Code Comments
```java
/**
 * Rents a car to a user with transaction management
 * 
 * @param userId The user's ID
 * @param carId The car's ID
 * @return true if rental successful, false otherwise
 * @throws SQLException if database operation fails
 */
public boolean rentCar(int userId, int carId) {
    // Implementation with comments for complex logic
}
```

### README Updates
Keep documentation synchronized with code changes

---

## Maintenance Schedule

### Daily
- Monitor application logs
- Check database size

### Weekly
- Backup database
- Review error logs
- Test critical features

### Monthly
- Database optimization
- Performance analysis
- Security audit

### Quarterly
- Feature planning
- Technology updates
- Release planning

---

For more details, review inline code comments and specific class documentation.
