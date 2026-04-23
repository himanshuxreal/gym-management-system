package gym.service;

import gym.dao.DBConnection;
import java.sql.*;

/**
 * ============================================================
 * Authentication Service — handles user login.
 * ============================================================
 *
 * ROLE OF SERVICE LAYER:
 * - Acts as intermediary between UI and DAO/Database.
 * - Contains business logic (credential validation).
 * - UI never accesses the database directly.
 *
 * DATA FLOW for login:
 * LoginFrame (UI) → AuthService (validate) → Database (query)
 */
public class AuthService {

    /**
     * Authenticate a user by checking credentials against the users table.
     *
     * @param username the entered username
     * @param password the entered password
     * @return true if credentials match, false otherwise
     */
    public boolean authenticate(String username, String password) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;  // true if at least one match
            }

        } catch (SQLException e) {
            System.err.println("Authentication error: " + e.getMessage());
        }
        return false;
    }
}
