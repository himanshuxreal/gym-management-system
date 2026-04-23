package gym.dao;

import gym.model.Attendance;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of AttendanceDAO interface.
 * Manages attendance marking and retrieval.
 */
public class AttendanceDAOImpl implements AttendanceDAO {

    @Override
    public void addAttendance(Attendance attendance) {
        String sql = "INSERT INTO attendance (member_id, date, status) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, attendance.getMemberId());
            pstmt.setString(2, attendance.getDate());
            pstmt.setString(3, attendance.getStatus());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding attendance: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Attendance> getAttendanceByMember(int memberId) {
        List<Attendance> records = new ArrayList<>();
        String sql = "SELECT a.*, m.name AS member_name FROM attendance a " +
                     "JOIN members m ON a.member_id = m.id " +
                     "WHERE a.member_id = ? ORDER BY a.date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, memberId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                records.add(extractAttendance(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting attendance: " + e.getMessage(), e);
        }
        return records;
    }

    @Override
    public List<Attendance> getAllAttendance() {
        List<Attendance> records = new ArrayList<>();
        String sql = "SELECT a.*, m.name AS member_name FROM attendance a " +
                     "JOIN members m ON a.member_id = m.id " +
                     "ORDER BY a.date DESC, m.name";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                records.add(extractAttendance(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting attendance: " + e.getMessage(), e);
        }
        return records;
    }

    @Override
    public int getTodayPresentCount() {
        String sql = "SELECT COUNT(*) FROM attendance WHERE date = date('now') AND status = 'Present'";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error counting today's attendance: " + e.getMessage(), e);
        }
        return 0;
    }

    /** Helper: extract Attendance from ResultSet row */
    private Attendance extractAttendance(ResultSet rs) throws SQLException {
        Attendance a = new Attendance();
        a.setId(rs.getInt("id"));
        a.setMemberId(rs.getInt("member_id"));
        a.setDate(rs.getString("date"));
        a.setStatus(rs.getString("status"));
        a.setMemberName(rs.getString("member_name"));
        return a;
    }
}
