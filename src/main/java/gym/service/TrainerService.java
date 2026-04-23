package gym.service;

import gym.dao.TrainerDAO;
import gym.dao.TrainerDAOImpl;
import gym.model.Trainer;
import java.util.List;

/**
 * Service layer for Trainer operations.
 * Validates trainer data before passing to DAO layer.
 */
public class TrainerService {

    private final TrainerDAO trainerDAO;

    public TrainerService() {
        this.trainerDAO = new TrainerDAOImpl();
    }

    public void addTrainer(Trainer trainer) {
        validateTrainer(trainer);
        trainerDAO.addTrainer(trainer);
    }

    public void updateTrainer(Trainer trainer) {
        validateTrainer(trainer);
        trainerDAO.updateTrainer(trainer);
    }

    public void deleteTrainer(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Please select a trainer to delete.");
        }
        trainerDAO.deleteTrainer(id);
    }

    public Trainer getTrainerById(int id) {
        return trainerDAO.getTrainerById(id);
    }

    public List<Trainer> getAllTrainers() {
        return trainerDAO.getAllTrainers();
    }

    public int getTrainerCount() {
        return trainerDAO.getTrainerCount();
    }

    /** Validate trainer data before database operations */
    private void validateTrainer(Trainer trainer) {
        if (trainer.getName() == null || trainer.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Trainer name cannot be empty.");
        }
        if (trainer.getSpecialization() == null || trainer.getSpecialization().trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty.");
        }
        if (trainer.getPhone() == null || !trainer.getPhone().matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits.");
        }
    }
}
