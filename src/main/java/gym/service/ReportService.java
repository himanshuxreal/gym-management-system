package gym.service;

import gym.dao.DBConnection;
import gym.model.Member;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 * Report Service — generates business reports.
 * ============================================================
 *
 * This service performs cross-cutting queries that span multiple tables.
 * It provides data for the Reports panel in the UI.
 *
 * Reports available:
 * 1. Active Members — members whose membership has NOT expired
 * 2. Expired Memberships — members whose membership HAS expired
 * 3. Payment Summary — total paid vs total pending
 */
public class ReportService {

    /**
     * Get active members — members whose plan has NOT expired.
     * Calculation: join_date + plan_duration > today's date
     */
    public List<Object[]> getActiveMembers() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT m.id, m.name, m.phone, mp.name AS plan_name, " +
                     "m.join_date, " +
                     "date(m.join_date, '+' || mp.duration || ' days') AS expiry_date " +
                     "FROM members m " +
                     "JOIN membership_plans mp ON m.plan_id = mp.id " +
                     "WHERE date(m.join_date, '+' || mp.duration || ' days') >= date('now') " +
                     "ORDER BY m.name";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("plan_name"),
                    rs.getString("join_date"),
                    rs.getString("expiry_date")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error generating active members report: " + e.getMessage(), e);
        }
        return results;
    }

    /**
     * Get expired memberships — members whose plan HAS expired.
     * Calculation: join_date + plan_duration < today's date
     */
    public List<Object[]> getExpiredMemberships() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT m.id, m.name, m.phone, mp.name AS plan_name, " +
                     "m.join_date, " +
                     "date(m.join_date, '+' || mp.duration || ' days') AS expiry_date " +
                     "FROM members m " +
                     "JOIN membership_plans mp ON m.plan_id = mp.id " +
                     "WHERE date(m.join_date, '+' || mp.duration || ' days') < date('now') " +
                     "ORDER BY expiry_date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("plan_name"),
                    rs.getString("join_date"),
                    rs.getString("expiry_date")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error generating expired memberships report: " + e.getMessage(), e);
        }
        return results;
    }

    /**
     * Get payment summary — all payments with member names and status.
     */
    public List<Object[]> getPaymentSummary() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT p.id, m.name AS member_name, p.amount, p.date, p.status " +
                     "FROM payments p " +
                     "JOIN members m ON p.member_id = m.id " +
                     "ORDER BY p.date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("member_name"),
                    rs.getDouble("amount"),
                    rs.getString("date"),
                    rs.getString("status")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error generating payment summary: " + e.getMessage(), e);
        }
        return results;
    }

    /** Get total revenue (sum of Paid payments) */
    public double getTotalRevenue() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE status = 'Paid'";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            throw new RuntimeException("Error: " + e.getMessage(), e);
        }
        return 0;
    }

    /** Get total pending amount */
    public double getTotalPending() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE status = 'Pending'";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            throw new RuntimeException("Error: " + e.getMessage(), e);
        }
        return 0;
    }
}
