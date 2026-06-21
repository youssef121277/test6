package com.bank.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Configuration
 * Returns a new connection each time to avoid "Closed Connection" issues
 */
public class DBConfig {
    
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USERNAME = "joo";
    private static final String PASSWORD = "joo";
    private static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    
    private DBConfig() {} // Prevent instantiation
    
    /**
     * Get a fresh database connection
     * Creates a new connection each time to avoid closed connection issues
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ Database Connected Successfully!");
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Oracle Driver not found: " + e.getMessage());
            throw new SQLException("Oracle Driver not found", e);
        }
    }
    
    /**
     * Test if connection is alive
     */
    public static boolean isConnected(Connection conn) {
        try {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}