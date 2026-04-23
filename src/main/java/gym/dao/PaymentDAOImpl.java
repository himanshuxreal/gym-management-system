package gym.dao;

import gym.model.Payment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of PaymentDAO interface.
 * Manages payment recording and revenue calculations.
 */
public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public void addPayment(Payment payment) {
        String sql = "INSERT INTO payments (member_id, amount, date, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, payment.getMemberId());
            pstmt.setDouble(2, payment.getAmount());
            pstmt.setString(3, payment.getDate());
            pstmt.setString(4, payment.getStatus());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding payment: " + e.getMessage(), e);
        }
    }

    @Override
    public void updatePayment(Payment payment) {
        String sql = "UPDATE payments SET member_id=?, amount=?, date=?, status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, payment.getMemberId());
            pstmt.setDouble(2, payment.getAmount());
            pstmt.setString(3, payment.getDate());
            pstmt.setString(4, payment.getStatus());
            pstmt.setInt(5, payment.getId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error updating payment: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Payment> getPaymentsByMember(int memberId) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT p.*, m.name AS member_name FROM payments p " +
                     "JOIN members m ON p.member_id = m.id " +
                     "WHERE p.member_id = ? ORDER BY p.date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, memberId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                payments.add(extractPayment(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting payments: " + e.getMessage(), e);
        }
        return payments;
    }

    @Override
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT p.*, m.name AS member_name FROM payments p " +
                     "JOIN members m ON p.member_id = m.id " +
                     "ORDER BY p.date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                payments.add(extractPayment(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting payments: " + e.getMessage(), e);
        }
        return payments;
    }

    @Override
    public double getTotalRevenue() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE status = 'Paid'";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting revenue: " + e.getMessage(), e);
        }
        return 0;
    }

    @Override
    public double getTotalPending() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE status = 'Pending'";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting pending: " + e.getMessage(), e);
        }
        return 0;
    }

    /** Helper: extract Payment from ResultSet row */
    private Payment extractPayment(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setId(rs.getInt("id"));
        p.setMemberId(rs.getInt("member_id"));
        p.setAmount(rs.getDouble("amount"));
        p.setDate(rs.getString("date"));
        p.setStatus(rs.getString("status"));
        p.setMemberName(rs.getString("member_name"));
        return p;
    }
}
