package gym.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * ============================================================
 * Central Database Connection class.
 * ============================================================
 *
 * WHY CENTRALIZED?
 * - Single point of configuration for database URL.
 * - Any change to DB location only requires editing this class.
 * - Follows the DRY principle (Don't Repeat Yourself).
 *
 * WHY SQLite?
 * - Lightweight, serverless database — no installation needed.
 * - Stores the entire database in a single file (gym.db).
 * - Perfect for desktop applications and academic projects.
 * - JDBC driver handles everything — just include the JAR.
 *
 * HOW JDBC WORKS:
 * 1. DriverManager.getConnection(url) establishes a connection.
 * 2. The SQLite JDBC driver is auto-loaded (since JDBC 4.0).
 * 3. Each method call gets a new connection (simple approach).
 * 4. Connections must be closed after use to prevent resource leaks.
 *
 * USAGE PATTERN (try-with-resources):
 * <pre>
 *   try (Connection conn = DBConnection.getConnection()) {
 *       // use connection — automatically closed when block exits
 *   }
 * </pre>
 */
public class DBConnection {

    // SQLite connection URL — gym.db file is created in the project root
    private static final String URL = "jdbc:sqlite:gym.db";

    /**
     * Returns a new database connection.
     * Each call creates a fresh connection — caller must close it.
     *
     * @return active JDBC Connection to SQLite database
     * @throws SQLException if connection cannot be established
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        // Enable foreign key support — SQLite doesn't enable it by default
        conn.createStatement().execute("PRAGMA foreign_keys = ON");
        return conn;
    }
}
