package gym.dao;

import gym.model.MembershipPlan;
import java.util.List;

/**
 * DAO interface for MembershipPlan entity.
 * Demonstrates ABSTRACTION — hides database implementation details.
 */
public interface MembershipPlanDAO {

    /** Insert a new membership plan */
    void addPlan(MembershipPlan plan);

    /** Update an existing plan */
    void updatePlan(MembershipPlan plan);

    /** Delete a plan by ID */
    void deletePlan(int id);

    /** Get a single plan by ID */
    MembershipPlan getPlanById(int id);

    /** Get all plans */
    List<MembershipPlan> getAllPlans();
}
