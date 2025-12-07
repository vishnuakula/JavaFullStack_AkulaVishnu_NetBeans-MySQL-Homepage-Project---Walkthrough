import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection - Utility class for MySQL database connection
 * 
 * This class provides a static method to obtain a connection to the MySQL database.
 * It handles JDBC driver loading and connection establishment with proper error handling.
 * 
 * @author NetBeans Assignment
 * @version 1.0
 */
public class DatabaseConnection {
    
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/your_database_name";
    private static final String USER = "your_mysql_username";
    private static final String PASSWORD = "your_mysql_password";
    
    /**
     * Establishes and returns a connection to the MySQL database
     * 
     * @return Connection object if successful, null if connection fails
     */
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish the connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to MySQL database!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
            System.err.println("Make sure mysql-connector-java.jar is added to Libraries.");
            
        } catch (SQLException e) {
            System.err.println("Connection error: " + e.getMessage());
            System.err.println("Check your database URL, username, and password.");
        }
        
        return connection;
    }
    
    /**
     * Test method to verify database connection
     * Run this method to test if the connection works
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Testing database connection...");
        Connection conn = getConnection();
        
        if (conn != null) {
            System.out.println("✓ Database connection successful!");
            try {
                conn.close();
                System.out.println("✓ Connection closed properly.");
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        } else {
            System.out.println("✗ Database connection failed!");
            System.out.println("\nTroubleshooting steps:");
            System.out.println("1. Ensure MySQL server is running");
            System.out.println("2. Update URL, USER, and PASSWORD variables");
            System.out.println("3. Add MySQL Connector/J JAR to Libraries");
        }
    }
}
