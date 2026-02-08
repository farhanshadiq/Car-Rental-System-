package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DatabaseConnection {
    private static Connection connection;

    static {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Properties props = new Properties();
                
                // Try to load from config file
                try {
                    FileInputStream fis = new FileInputStream("config/database.properties");
                    props.load(fis);
                    fis.close();
                } catch (IOException e) {
                    System.out.println("Config file not found, using default credentials");
                }

                String url = props.getProperty("db.url", "jdbc:mysql://localhost:3306/car_rental_db");
                String username = props.getProperty("db.username", "root");
                String password = props.getProperty("db.password", "");

                connection = DriverManager.getConnection(url, username, password);
                System.out.println("Database connection established successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error connecting to database: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
