package gym.service;

import gym.dao.MemberDAO;
import gym.dao.MemberDAOImpl;
import gym.model.Member;
import java.util.List;

/**
 * ============================================================
 * Service layer for Member operations.
 * ============================================================
 *
 * ROLE OF SERVICE LAYER:
 * - Acts as intermediary between UI and DAO.
 * - Contains business logic and VALIDATION rules.
 * - UI never calls DAO directly — always through this Service.
 *
 * DATA FLOW:
 * UI (button click) → MemberService (validate) → MemberDAO (SQL) → Database
 *                   ←                           ←                 ←
 *
 * OOP Principle: POLYMORPHISM
 * - memberDAO is declared as MemberDAO (interface type).
 * - Actual object is MemberDAOImpl (implementation).
 * - This is "programming to an interface."
 */
public class MemberService {

    // Interface type reference — POLYMORPHISM in action
    private final MemberDAO memberDAO;

    public MemberService() {
        // Implementation injected here — could be swapped easily
        this.memberDAO = new MemberDAOImpl();
    }

    public void addMember(Member member) {
        validateMember(member);
        memberDAO.addMember(member);
    }

    public void updateMember(Member member) {
        validateMember(member);
        memberDAO.updateMember(member);
    }

    public void deleteMember(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Please select a member to delete.");
        }
        memberDAO.deleteMember(id);
    }

    public Member getMemberById(int id) {
        return memberDAO.getMemberById(id);
    }

    public List<Member> getAllMembers() {
        return memberDAO.getAllMembers();
    }

    public int getMemberCount() {
        return memberDAO.getMemberCount();
    }

    /**
     * VALIDATION LOGIC — ensures data integrity before database operations.
     * This business logic belongs in the Service layer, NOT in DAO or UI.
     *
     * Rules:
     * - Name cannot be empty
     * - Age must be between 10 and 100
     * - Phone must be exactly 10 digits
     * - Email must contain '@'
     * - Plan and Trainer must be selected
     */
    private void validateMember(Member member) {
        if (member.getName() == null || member.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }
        if (member.getAge() < 10 || member.getAge() > 100) {
            throw new IllegalArgumentException("Age must be between 10 and 100.");
        }
        if (member.getPhone() == null || !member.getPhone().matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits.");
        }
        if (member.getEmail() == null || !member.getEmail().contains("@")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (member.getPlanId() <= 0) {
            throw new IllegalArgumentException("Please select a membership plan.");
        }
        if (member.getTrainerId() <= 0) {
            throw new IllegalArgumentException("Please select a trainer.");
        }
    }
}
