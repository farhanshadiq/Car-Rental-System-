# Installation Instructions by Operating System

## Windows Users

### Automated Setup (Recommended)
1. **Download MySQL JDBC Driver**
   - Run: `download-jdbc.bat`
   - Or manually download from: https://dev.mysql.com/downloads/connector/j/
   - Place `mysql-connector-java-8.0.33.jar` in project root

2. **Complete Setup Wizard**
   - Double-click: `setup-wizard.bat`
   - Follow the prompts
   - Application will start automatically

### Manual Setup
```cmd
REM Step 1: Download JDBC driver (see above)

REM Step 2: Start MySQL (Command Prompt as Admin)
net start MySQL80

REM Step 3: Setup Database
mysql -u root -p < database_setup.sql
(Enter your MySQL root password)

REM Step 4: Compile Code
compile.bat

REM Step 5: Run Application
run.bat
```

---

## Linux Users

### Automated Setup (Recommended)
1. **Download MySQL JDBC Driver**
   ```bash
   chmod +x download-jdbc.sh
   ./download-jdbc.sh
   ```
   Or manually download from: https://dev.mysql.com/downloads/connector/j/

2. **Complete Setup Wizard**
   ```bash
   chmod +x setup-wizard.sh
   ./setup-wizard.sh
   ```
   Follow the prompts, application will start automatically

### Manual Setup
```bash
# Step 1: Start MySQL
sudo systemctl start mysql

# Step 2: Setup Database
mysql -u root -p < database_setup.sql
(Enter your MySQL root password)

# Step 3: Compile Code
chmod +x compile.sh
./compile.sh

# Step 4: Run Application
chmod +x run.sh
./run.sh
```

---

## macOS Users

### Automated Setup (Recommended)
1. **Install Java** (if not already installed)
   ```bash
   # Using Homebrew
   brew install openjdk@11
   ```

2. **Install MySQL** (if not already installed)
   ```bash
   brew install mysql
   brew services start mysql
   ```

3. **Download MySQL JDBC Driver**
   ```bash
   chmod +x download-jdbc.sh
   ./download-jdbc.sh
   ```

4. **Complete Setup Wizard**
   ```bash
   chmod +x setup-wizard.sh
   ./setup-wizard.sh
   ```

### Manual Setup
```bash
# Step 1: Ensure MySQL is running
brew services start mysql

# Step 2: Setup Database
mysql -u root -p < database_setup.sql
(Enter your MySQL root password, or just press Enter if no password set)

# Step 3: Compile Code
chmod +x compile.sh
./compile.sh

# Step 4: Run Application
chmod +x run.sh
./run.sh
```

---

## Troubleshooting

### Java Not Found
```bash
# Windows
setx JAVA_HOME "C:\Program Files\Java\jdk1.8.0_xxx"
setx PATH "%PATH%;%JAVA_HOME%\bin"

# Linux/Mac
export JAVA_HOME=/usr/lib/jvm/java-8-openjdk-amd64
export PATH=$PATH:$JAVA_HOME/bin
```

### MySQL Not Found
- Windows: Run `mysql --version` from MySQL installation directory
- Linux: `sudo apt-get install mysql-server`
- Mac: `brew install mysql`

### JDBC Driver Not Found
- Download from: https://dev.mysql.com/downloads/connector/j/
- Place `mysql-connector-java-8.0.33.jar` in project root folder

### Database Connection Failed
- Ensure MySQL is running
- Check username/password in `config/database.properties`
- Verify database exists: `mysql -u root -p -e "SHOW DATABASES;"`

### Compilation Errors
- Update Java to version 8 or higher
- Ensure JDBC driver is in project root
- Try: `javac -version` (should be 1.8 or higher)

---

## Quick Reference

### Files Needed
- ✓ Java 8+ (check with `java -version`)
- ✓ MySQL Server running
- ✓ mysql-connector-java-8.0.33.jar

### Main Commands
| Task | Windows | Linux/Mac |
|------|---------|-----------|
| Check Setup | setup-check.bat | ./setup-check.sh |
| Download JDBC | download-jdbc.bat | ./download-jdbc.sh |
| Full Setup | setup-wizard.bat | ./setup-wizard.sh |
| Compile | compile.bat | ./compile.sh |
| Run App | run.bat | ./run.sh |

### Default Credentials
- Admin: `admin` / `admin123`
- User: `testuser` / `password123`

---

## Getting Help

1. Check **README.md** for feature documentation
2. Check **SETUP_GUIDE.md** for detailed instructions
3. Check **QUICKSTART.md** for quick reference
4. Review error messages in console output

---

For production deployment, also see **DEVELOPMENT_GUIDE.md** and **PROJECT_SUMMARY.md**
