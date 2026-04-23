package gym.dao;

import java.sql.*;

/**
 * ============================================================
 * Database Initializer — creates tables and inserts sample data.
 * ============================================================
 *
 * Called once when the application starts (from GymApp.main).
 * Uses CREATE TABLE IF NOT EXISTS — safe to call multiple times.
 *
 * This class ensures the database schema exists before any
 * DAO operations are attempted.
 */
public class DatabaseInitializer {

    /**
     * Initialize the database — create all tables and insert sample data.
     * This method is idempotent: calling it multiple times is safe.
     */
    public static void initialize() {
        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();

            // ===== Create Tables =====

            // Users table — stores login credentials
            stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT NOT NULL UNIQUE, " +
                    "password TEXT NOT NULL, " +
                    "role TEXT NOT NULL DEFAULT 'admin'" +
                    ")");

            // Trainers table
            stmt.execute("CREATE TABLE IF NOT EXISTS trainers (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "specialization TEXT NOT NULL, " +
                    "phone TEXT NOT NULL" +
                    ")");

            // Membership Plans table
            stmt.execute("CREATE TABLE IF NOT EXISTS membership_plans (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "duration INTEGER NOT NULL, " +
                    "price REAL NOT NULL" +
                    ")");

            // Members table — has FKs to trainers and membership_plans
            stmt.execute("CREATE TABLE IF NOT EXISTS members (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "age INTEGER NOT NULL, " +
                    "phone TEXT NOT NULL, " +
                    "email TEXT NOT NULL, " +
                    "plan_id INTEGER, " +
                    "trainer_id INTEGER, " +
                    "join_date TEXT NOT NULL DEFAULT (date('now')), " +
                    "FOREIGN KEY (plan_id) REFERENCES membership_plans(id), " +
                    "FOREIGN KEY (trainer_id) REFERENCES trainers(id)" +
                    ")");

            // Attendance table — FK to members
            stmt.execute("CREATE TABLE IF NOT EXISTS attendance (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "member_id INTEGER NOT NULL, " +
                    "date TEXT NOT NULL, " +
                    "status TEXT NOT NULL, " +
                    "FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE" +
                    ")");

            // Payments table — FK to members
            stmt.execute("CREATE TABLE IF NOT EXISTS payments (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "member_id INTEGER NOT NULL, " +
                    "amount REAL NOT NULL, " +
                    "date TEXT NOT NULL, " +
                    "status TEXT NOT NULL, " +
                    "FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE" +
                    ")");

            // Insert default admin user (if not exists)
            stmt.execute("INSERT OR IGNORE INTO users (username, password, role) " +
                    "VALUES ('admin', 'admin123', 'admin')");

            // Insert sample data (only if tables are empty)
            insertSampleData(conn);

            System.out.println("[DB] Database initialized successfully.");

        } catch (SQLException e) {
            System.err.println("[DB] Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Insert sample data for demonstration purposes.
     * Only inserts if the trainers table is empty (first run).
     */
    private static void insertSampleData(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();

        // Check if data already exists — prevent duplicate inserts
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM trainers");
        if (rs.next() && rs.getInt(1) > 0) {
            System.out.println("[DB] Sample data already exists, skipping insertion.");
            return;
        }

        System.out.println("[DB] Inserting sample data...");

        // --- Sample Trainers ---
        stmt.execute("INSERT INTO trainers (name, specialization, phone) VALUES " +
                "('John Smith', 'Weight Training', '9876543210')");
        stmt.execute("INSERT INTO trainers (name, specialization, phone) VALUES " +
                "('Sarah Johnson', 'Yoga', '9876543211')");
        stmt.execute("INSERT INTO trainers (name, specialization, phone) VALUES " +
                "('Mike Wilson', 'Cardio', '9876543212')");

        // --- Sample Membership Plans ---
        stmt.execute("INSERT INTO membership_plans (name, duration, price) VALUES " +
                "('Monthly', 30, 1000.00)");
        stmt.execute("INSERT INTO membership_plans (name, duration, price) VALUES " +
                "('Quarterly', 90, 2500.00)");
        stmt.execute("INSERT INTO membership_plans (name, duration, price) VALUES " +
                "('Yearly', 365, 8000.00)");

        // --- Sample Members ---
        stmt.execute("INSERT INTO members (name, age, phone, email, plan_id, trainer_id, join_date) VALUES " +
                "('Rahul Kumar', 25, '9123456780', 'rahul@email.com', 1, 1, '2024-01-15')");
        stmt.execute("INSERT INTO members (name, age, phone, email, plan_id, trainer_id, join_date) VALUES " +
                "('Priya Sharma', 28, '9123456781', 'priya@email.com', 2, 2, '2024-02-01')");
        stmt.execute("INSERT INTO members (name, age, phone, email, plan_id, trainer_id, join_date) VALUES " +
                "('Amit Patel', 30, '9123456782', 'amit@email.com', 3, 3, '2024-03-10')");

        // --- Sample Payments ---
        stmt.execute("INSERT INTO payments (member_id, amount, date, status) VALUES " +
                "(1, 1000.00, '2024-01-15', 'Paid')");
        stmt.execute("INSERT INTO payments (member_id, amount, date, status) VALUES " +
                "(2, 2500.00, '2024-02-01', 'Paid')");
        stmt.execute("INSERT INTO payments (member_id, amount, date, status) VALUES " +
                "(3, 8000.00, '2024-03-10', 'Pending')");

        // --- Sample Attendance ---
        stmt.execute("INSERT INTO attendance (member_id, date, status) VALUES " +
                "(1, '2024-04-01', 'Present')");
        stmt.execute("INSERT INTO attendance (member_id, date, status) VALUES " +
                "(2, '2024-04-01', 'Present')");
        stmt.execute("INSERT INTO attendance (member_id, date, status) VALUES " +
                "(3, '2024-04-01', 'Absent')");

        System.out.println("[DB] Sample data inserted successfully.");
    }
}
