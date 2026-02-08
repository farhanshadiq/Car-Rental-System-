# QUICK START GUIDE

## 5-Minute Setup Instructions

### Prerequisites Check
- ✓ Java 8+ installed: `java -version`
- ✓ MySQL Server running
- ✓ mysql-connector-java-8.0.33.jar in project folder

### Step 1: Database Setup (2 minutes)
```bash
# Open Command Prompt/Terminal in project directory
mysql -u root -p < database_setup.sql
```
Password: (leave blank if no password set, or enter your MySQL root password)

### Step 2: Update Database Config (1 minute)
Edit `config/database.properties`:
```properties
db.username=root
db.password=YOUR_PASSWORD  (or leave blank)
```

### Step 3: Compile (1 minute)
Windows:
```bash
compile.bat
```
Linux/Mac:
```bash
./compile.sh
```

### Step 4: Run (1 minute)
Windows:
```bash
run.bat
```
Linux/Mac:
```bash
./run.sh
```

---

## First Time Usage

### 1. Login Screen
- Click "Register" to create a new customer account
- Or login with test credentials:
  - Username: `testuser`
  - Password: `password123`

### 2. Customer Dashboard
- **Available Cars**: Browse and rent cars
- **My Rentals**: View active and returned rentals
- **Add Money**: Add balance to your account
- **Logout**: Return to login

### 3. Admin Features
Login as admin:
- Username: `admin`
- Password: `admin123`

Then:
- **Manage Cars**: Add/Edit/Delete cars
- **View Rentals**: Monitor all rental activity
- **Logout**: Exit admin panel

---

## Project Structure at a Glance

```
/src
  /models      → User, Car, Rental classes
  /services    → Business logic (rent, return, etc)
  /gui         → All visual components
  /database    → Database connection
  Main.java    → Application entry point

/config
  database.properties → Database credentials

compile.bat/sh  → Compile all code
run.bat/sh      → Run the application
database_setup.sql → Database initialization
```

---

## Default Test Data

| Type | Username | Password | Balance |
|------|----------|----------|---------|
| Admin | admin | admin123 | N/A |
| User | testuser | password123 | $500 |

**Available Cars:**
- Toyota Corolla ($50)
- Honda Civic ($55)
- Ford Focus ($48)
- BMW 3 Series ($100)
- Mercedes C-Class ($120)

---

## Troubleshooting Quick Fixes

| Problem | Fix |
|---------|-----|
| "Connection refused" | Start MySQL: `net start MySQL` (Windows) or `brew services start mysql` (Mac) |
| "ClassNotFoundException" | Ensure JAR file is in project root folder |
| "Access denied" | Update password in `config/database.properties` |
| "Table doesn't exist" | Re-run: `mysql -u root -p < database_setup.sql` |
| Compilation errors | Check Java version: `java -version` (need 8+) |

---

## What to Test First

1. **Login Screen** - Register and Login ✓
2. **View Available Cars** - Check table populates ✓
3. **Rent a Car** - Select car and rent ✓
4. **Check Balance** - Verify deduction ✓
5. **Return Car** - Select rental and return ✓
6. **Admin Panel** - Add/Edit cars ✓

---

## Next Steps

1. Customize car inventory in admin panel
2. Create more test user accounts
3. Test rental workflows
4. Review code in src/ folder
5. Deploy to production (see README.md)

---

For detailed documentation, see: **README.md** and **SETUP_GUIDE.md**
