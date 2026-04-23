package gym.dao;

import gym.model.Trainer;
import java.util.List;

/**
 * DAO interface for Trainer entity.
 * Demonstrates ABSTRACTION — hides database implementation details.
 */
public interface TrainerDAO {

    /** Insert a new trainer */
    void addTrainer(Trainer trainer);

    /** Update an existing trainer */
    void updateTrainer(Trainer trainer);

    /** Delete a trainer by ID */
    void deleteTrainer(int id);

    /** Get a single trainer by ID */
    Trainer getTrainerById(int id);

    /** Get all trainers */
    List<Trainer> getAllTrainers();

    /** Get total trainer count */
    int getTrainerCount();
}
