package gym.service;

import gym.dao.MembershipPlanDAO;
import gym.dao.MembershipPlanDAOImpl;
import gym.model.MembershipPlan;
import java.util.List;

/**
 * Service layer for Membership Plan operations.
 * Validates plan data before passing to DAO layer.
 */
public class MembershipPlanService {

    private final MembershipPlanDAO planDAO;

    public MembershipPlanService() {
        this.planDAO = new MembershipPlanDAOImpl();
    }

    public void addPlan(MembershipPlan plan) {
        validatePlan(plan);
        planDAO.addPlan(plan);
    }

    public void updatePlan(MembershipPlan plan) {
        validatePlan(plan);
        planDAO.updatePlan(plan);
    }

    public void deletePlan(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Please select a plan to delete.");
        }
        planDAO.deletePlan(id);
    }

    public MembershipPlan getPlanById(int id) {
        return planDAO.getPlanById(id);
    }

    public List<MembershipPlan> getAllPlans() {
        return planDAO.getAllPlans();
    }

    /** Validate plan data */
    private void validatePlan(MembershipPlan plan) {
        if (plan.getName() == null || plan.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Plan name cannot be empty.");
        }
        if (plan.getDuration() <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0 days.");
        }
        if (plan.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
    }
}
