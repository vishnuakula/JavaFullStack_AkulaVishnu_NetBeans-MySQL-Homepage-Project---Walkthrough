# NetBeans MySQL Homepage Project

A Java Swing application demonstrating MySQL database connectivity and homepage UI design using NetBeans IDE.

## 📋 Project Overview

This project implements:
- **MySQL Database Connection** - Utility class for database connectivity using JDBC
- **Login Form** - User authentication interface with username/password fields
- **Homepage** - Main application page with navigation buttons

## 🚀 Getting Started

### Prerequisites

Before running this project, ensure you have:
- **NetBeans IDE** (version 8.0 or higher recommended)
- **JDK** (Java Development Kit 8 or higher)
- **MySQL Server** (version 5.7 or higher)
- **MySQL Connector/J** (JDBC driver)

### Step 1: Download MySQL Connector/J Driver

1. Visit the [MySQL Connector/J Download Page](https://dev.mysql.com/downloads/connector/j/)
2. Select **Platform Independent** from the dropdown
3. Download the `.zip` or `.tar.gz` file
4. Extract the archive and locate the `.jar` file (e.g., `mysql-connector-java-8.0.30.jar`)

### Step 2: Import Project into NetBeans

1. Open **NetBeans IDE**
2. Go to **File** → **Open Project**
3. Navigate to the `NetBeansHomepageProject` folder
4. Click **Open Project**

### Step 3: Add MySQL JDBC Driver to Project

1. In the **Projects** tab, expand your project
2. Right-click on **Libraries** folder
3. Select **Add JAR/Folder...**
4. Browse to the MySQL Connector/J `.jar` file you downloaded
5. Click **Open** to add it to your project

### Step 4: Configure Database Connection

1. Open `DatabaseConnection.java` in NetBeans
2. Update the following constants with your MySQL credentials:

```java
private static final String URL = "jdbc:mysql://localhost:3306/your_database_name";
private static final String USER = "your_mysql_username";
private static final String PASSWORD = "your_mysql_password";
```

**Example:**
```java
private static final String URL = "jdbc:mysql://localhost:3306/testdb";
private static final String USER = "root";
private static final String PASSWORD = "mypassword123";
```

### Step 5: Create Database (Optional)

If you haven't created a database yet, you can create one using MySQL Workbench or command line:

```sql
CREATE DATABASE your_database_name;
```

## 🧪 Testing the Application

### Test Database Connection

1. In NetBeans, open `DatabaseConnection.java`
2. Right-click in the editor
3. Select **Run File** (Shift + F6)
4. Check the output panel for the message: **"Connected to MySQL database!"**

**Expected Output:**
```
Testing database connection...
Connected to MySQL database!
✓ Database connection successful!
✓ Connection closed properly.
```

### Test Login Form

1. Open `LoginForm.java`
2. Run the file (Shift + F6)
3. Use the demo credentials:
   - **Username:** `admin`
   - **Password:** `admin123`
4. Click **Login** to navigate to the Homepage

### Test Homepage

1. Open `Homepage.java`
2. Run the file (Shift + F6)
3. Test the following buttons:
   - **View Profile** - Shows info dialog
   - **Settings** - Shows info dialog
   - **Logout** - Returns to login form with confirmation

## 📁 Project Structure

```
NetBeansHomepageProject/
│
├── src/
│   ├── DatabaseConnection.java    # MySQL connection utility
│   ├── LoginForm.java             # Login page UI
│   └── Homepage.java              # Main homepage UI
│
└── README.md                      # This file
```

## 🎨 Features

### DatabaseConnection.java
- Static method `getConnection()` for database access
- Automatic JDBC driver loading
- Comprehensive error handling
- Test method for connection verification

### LoginForm.java
- Professional login interface with GroupLayout
- Username and password input fields
- Login validation (demo credentials)
- Clear button functionality
- Styled buttons with hover effects

### Homepage.java
- Welcome title and user greeting
- Navigation buttons:
  - **View Profile** (placeholder)
  - **Settings** (placeholder)
  - **Logout** (returns to login)
- Clean, centered layout using GroupLayout
- Color-coded buttons for visual appeal

## ⚙️ Customization

### Changing Button Colors

In `Homepage.java`, modify the `customizeButton()` calls:

```java
customizeButton(viewProfileButton, new Color(52, 152, 219));  // Blue
customizeButton(settingsButton, new Color(46, 204, 113));     // Green
customizeButton(logoutButton, new Color(231, 76, 60));        // Red
```

### Adding Database Authentication

To implement real database authentication in `LoginForm.java`:

1. Create a users table in MySQL:
```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);
```

2. Replace the demo authentication in `loginButtonActionPerformed()`:

```java
// Get connection
Connection conn = DatabaseConnection.getConnection();

// Prepare SQL query
String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
PreparedStatement pstmt = conn.prepareStatement(sql);
pstmt.setString(1, username);
pstmt.setString(2, password); // Note: Use password hashing in production!

// Execute query
ResultSet rs = pstmt.executeQuery();

if (rs.next()) {
    // Login successful
    this.dispose();
    new Homepage().setVisible(true);
} else {
    // Login failed
    JOptionPane.showMessageDialog(this, "Invalid credentials!");
}
```

## 🐛 Troubleshooting

### MySQL Connection Fails

**Error:** `Connection error: Communications link failure`

**Solutions:**
1. Ensure MySQL server is running
   - Start XAMPP/WAMP control panel
   - Or start MySQL service: `net start MySQL80`
2. Verify the port number (default: 3306)
3. Check firewall settings

**Error:** `Access denied for user`

**Solutions:**
1. Verify username and password in `DatabaseConnection.java`
2. Check user privileges in MySQL
3. Reset MySQL root password if needed

### JDBC Driver Not Found

**Error:** `ClassNotFoundException: com.mysql.cj.jdbc.Driver`

**Solutions:**
1. Verify MySQL Connector/J JAR is added to Libraries
2. Right-click **Libraries** → **Add JAR/Folder**
3. Clean and build the project (Shift + F11)

### UI Components Not Displaying

**Solutions:**
1. Check GroupLayout configuration
2. Ensure all components are added to the panel
3. Call `setVisible(true)` on the JFrame
4. Verify window size is appropriate

## 📝 Next Steps

1. **Implement Database Operations**
   - Create user registration functionality
   - Add password hashing (BCrypt)
   - Implement SQL queries for CRUD operations

2. **Design Additional Pages**
   - Profile page with user details
   - Settings page for preferences
   - Dashboard with data visualization

3. **Enhance Security**
   - Add input validation
   - Implement password strength checker
   - Use prepared statements to prevent SQL injection

4. **Improve UI/UX**
   - Add icons to buttons
   - Implement responsive design
   - Add loading indicators
   - Create custom themes

## 📚 Resources

- [MySQL Connector/J Documentation](https://dev.mysql.com/doc/connector-j/8.0/en/)
- [Java Swing Tutorial](https://docs.oracle.com/javase/tutorial/uiswing/)
- [NetBeans IDE Documentation](https://netbeans.apache.org/kb/)

## 👨‍💻 Assignment Details

**Task 4:** Connect to MySQL Database and Design the Homepage in NetBeans IDE

This project fulfills the following requirements:
- ✅ MySQL JDBC driver integration
- ✅ Database connection class with error handling
- ✅ Homepage JFrame with GroupLayout
- ✅ Navigation buttons with action listeners
- ✅ Professional UI design
- ✅ Comprehensive documentation

---

**Note:** This is a demonstration project for educational purposes. For production use, implement proper security measures including password hashing, SQL injection prevention, and secure session management.
