package gym.dao;

import gym.model.Member;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 * Implementation of MemberDAO interface.
 * ============================================================
 *
 * OOP Principle: POLYMORPHISM
 * - This class implements the MemberDAO interface.
 * - In the Service layer: MemberDAO dao = new MemberDAOImpl();
 * - The service works with the interface type, not this class directly.
 *
 * JDBC Pattern used in every method:
 * 1. Get Connection from DBConnection (centralized)
 * 2. Create PreparedStatement with parameterized SQL (prevents SQL injection)
 * 3. Set parameters using setXxx() methods
 * 4. Execute the query (executeUpdate for INSERT/UPDATE/DELETE, executeQuery for SELECT)
 * 5. Process ResultSet (for SELECT queries)
 * 6. Close resources automatically via try-with-resources
 */
public class MemberDAOImpl implements MemberDAO {

    /**
     * Insert a new member into the database.
     * Uses PreparedStatement to prevent SQL injection.
     */
    @Override
    public void addMember(Member member) {
        // '?' placeholders are filled by setXxx() methods — safe from SQL injection
        String sql = "INSERT INTO members (name, age, phone, email, plan_id, trainer_id, join_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?, date('now'))";

        // try-with-resources: Connection and PreparedStatement are auto-closed
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, member.getName());
            pstmt.setInt(2, member.getAge());
            pstmt.setString(3, member.getPhone());
            pstmt.setString(4, member.getEmail());
            pstmt.setInt(5, member.getPlanId());
            pstmt.setInt(6, member.getTrainerId());
            pstmt.executeUpdate();  // INSERT returns affected row count

        } catch (SQLException e) {
            throw new RuntimeException("Error adding member: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateMember(Member member) {
        String sql = "UPDATE members SET name=?, age=?, phone=?, email=?, plan_id=?, trainer_id=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, member.getName());
            pstmt.setInt(2, member.getAge());
            pstmt.setString(3, member.getPhone());
            pstmt.setString(4, member.getEmail());
            pstmt.setInt(5, member.getPlanId());
            pstmt.setInt(6, member.getTrainerId());
            pstmt.setInt(7, member.getId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error updating member: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteMember(int id) {
        String sql = "DELETE FROM members WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting member: " + e.getMessage(), e);
        }
    }

    @Override
    public Member getMemberById(int id) {
        // LEFT JOIN fetches plan name and trainer name alongside member data
        String sql = "SELECT m.*, mp.name AS plan_name, t.name AS trainer_name " +
                     "FROM members m " +
                     "LEFT JOIN membership_plans mp ON m.plan_id = mp.id " +
                     "LEFT JOIN trainers t ON m.trainer_id = t.id " +
                     "WHERE m.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return extractMember(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting member: " + e.getMessage(), e);
        }
        return null;
    }

    /**
     * HOW JTable IS POPULATED (data flow):
     * 1. This method executes a SELECT query with JOINs.
     * 2. Each row in the ResultSet is converted to a Member object.
     * 3. The Service layer calls this method and returns List<Member>.
     * 4. The UI layer iterates the list and adds rows to DefaultTableModel.
     * 5. JTable automatically renders the DefaultTableModel data.
     */
    @Override
    public List<Member> getAllMembers() {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT m.*, mp.name AS plan_name, t.name AS trainer_name " +
                     "FROM members m " +
                     "LEFT JOIN membership_plans mp ON m.plan_id = mp.id " +
                     "LEFT JOIN trainers t ON m.trainer_id = t.id " +
                     "ORDER BY m.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                members.add(extractMember(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting members: " + e.getMessage(), e);
        }
        return members;
    }

    @Override
    public int getMemberCount() {
        String sql = "SELECT COUNT(*) FROM members";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error counting members: " + e.getMessage(), e);
        }
        return 0;
    }

    /**
     * Helper: extracts a Member object from the current ResultSet row.
     * Maps database column names to Member object fields.
     */
    private Member extractMember(ResultSet rs) throws SQLException {
        Member m = new Member();
        m.setId(rs.getInt("id"));
        m.setName(rs.getString("name"));
        m.setAge(rs.getInt("age"));
        m.setPhone(rs.getString("phone"));
        m.setEmail(rs.getString("email"));
        m.setPlanId(rs.getInt("plan_id"));
        m.setTrainerId(rs.getInt("trainer_id"));
        m.setJoinDate(rs.getString("join_date"));
        m.setPlanName(rs.getString("plan_name"));
        m.setTrainerName(rs.getString("trainer_name"));
        return m;
    }
}
