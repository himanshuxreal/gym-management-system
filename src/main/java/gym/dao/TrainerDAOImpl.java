package gym.dao;

import gym.model.Trainer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of TrainerDAO interface.
 * Uses PreparedStatement for all database operations.
 */
public class TrainerDAOImpl implements TrainerDAO {

    @Override
    public void addTrainer(Trainer trainer) {
        String sql = "INSERT INTO trainers (name, specialization, phone) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, trainer.getName());
            pstmt.setString(2, trainer.getSpecialization());
            pstmt.setString(3, trainer.getPhone());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding trainer: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateTrainer(Trainer trainer) {
        String sql = "UPDATE trainers SET name=?, specialization=?, phone=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, trainer.getName());
            pstmt.setString(2, trainer.getSpecialization());
            pstmt.setString(3, trainer.getPhone());
            pstmt.setInt(4, trainer.getId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error updating trainer: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteTrainer(int id) {
        String sql = "DELETE FROM trainers WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting trainer: " + e.getMessage(), e);
        }
    }

    @Override
    public Trainer getTrainerById(int id) {
        String sql = "SELECT * FROM trainers WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return extractTrainer(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting trainer: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public List<Trainer> getAllTrainers() {
        List<Trainer> trainers = new ArrayList<>();
        String sql = "SELECT * FROM trainers ORDER BY id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                trainers.add(extractTrainer(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error getting trainers: " + e.getMessage(), e);
        }
        return trainers;
    }

    @Override
    public int getTrainerCount() {
        String sql = "SELECT COUNT(*) FROM trainers";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error counting trainers: " + e.getMessage(), e);
        }
        return 0;
    }

    /** Helper: extract Trainer from ResultSet row */
    private Trainer extractTrainer(ResultSet rs) throws SQLException {
        Trainer t = new Trainer();
        t.setId(rs.getInt("id"));
        t.setName(rs.getString("name"));
        t.setSpecialization(rs.getString("specialization"));
        t.setPhone(rs.getString("phone"));
        return t;
    }
}
