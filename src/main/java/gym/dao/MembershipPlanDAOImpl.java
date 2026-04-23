package gym.dao;

import gym.model.MembershipPlan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of MembershipPlanDAO interface.
 * Manages CRUD operations for membership plans.
 */
public class MembershipPlanDAOImpl implements MembershipPlanDAO {

    @Override
    public void addPlan(MembershipPlan plan) {
        String sql = "INSERT INTO membership_plans (name, duration, price) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, plan.getName());
            pstmt.setInt(2, plan.getDuration());
            pstmt.setDouble(3, plan.getPrice());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding plan: " + e.getMessage(), e);
        }
    }

    @Override
    public void updatePlan(MembershipPlan plan) {
        String sql = "UPDATE membership_plans SET name=?, duration=?, price=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, plan.getName());
            pstmt.setInt(2, plan.getDuration());
            pstmt.setDouble(3, plan.getPrice());
            pstmt.setInt(4, plan.getId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error updating plan: " + e.getMessage(), e);
        }
    }

    @Override
    public void deletePlan(int id) {
        String sql = "DELETE FROM membership_plans WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting plan: " + e.getMessage(), e);
        }
    }

    @Override
    public MembershipPlan getPlanById(int id) {
        String sql = "SELECT * FROM membership_plans WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return extractPlan(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting plan: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public List<MembershipPlan> getAllPlans() {
        List<MembershipPlan> plans = new ArrayList<>();
        String sql = "SELECT * FROM membership_plans ORDER BY id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                plans.add(extractPlan(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting plans: " + e.getMessage(), e);
        }
        return plans;
    }

    /** Helper: extract MembershipPlan from ResultSet row */
    private MembershipPlan extractPlan(ResultSet rs) throws SQLException {
        MembershipPlan p = new MembershipPlan();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setDuration(rs.getInt("duration"));
        p.setPrice(rs.getDouble("price"));
        return p;
    }
}
