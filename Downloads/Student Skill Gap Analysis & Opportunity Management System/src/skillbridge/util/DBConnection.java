package skillbridge.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton database connection manager for SQLite.
 */
public class DBConnection {
    private static final String URL = "jdbc:sqlite:skillbridge.db";
    private static Connection connection = null;

    // Private constructor for singleton
    private DBConnection() {}

    /**
     * Gets the active database connection, opening a new one if necessary.
     * @return Connection object
     * @throws SQLException On database connection error
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Load SQLite JDBC driver explicitly (useful for some older Java versions)
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(URL);
                System.out.println("Connection to SQLite has been established.");
            } catch (ClassNotFoundException e) {
                System.err.println("SQLite JDBC Driver not found. Please ensure it is in the classpath.");
                e.printStackTrace();
            }
        }
        return connection;
    }

    /**
     * Closes the connection gracefully.
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
