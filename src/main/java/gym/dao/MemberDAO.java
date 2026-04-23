package gym.dao;

import gym.model.Member;
import java.util.List;

/**
 * ============================================================
 * Data Access Object (DAO) interface for Member entity.
 * ============================================================
 *
 * WHY DAO PATTERN?
 * - Separates database access logic from business logic.
 * - The Service layer depends on this INTERFACE, not the implementation.
 * - Makes it easy to swap implementations (e.g., switch from SQLite to MySQL)
 *   without changing the Service or UI layers.
 *
 * OOP Principle: ABSTRACTION
 * - This interface hides HOW data is accessed.
 * - It only exposes WHAT operations are available.
 *
 * OOP Principle: POLYMORPHISM
 * - MemberDAOImpl implements this interface.
 * - The Service layer references MemberDAO (interface type).
 * - This is "programming to an interface" — a key OOP principle.
 */
public interface MemberDAO {

    /** Insert a new member into the database */
    void addMember(Member member);

    /** Update an existing member's information */
    void updateMember(Member member);

    /** Delete a member by their ID */
    void deleteMember(int id);

    /** Retrieve a single member by ID (with plan and trainer names) */
    Member getMemberById(int id);

    /** Retrieve all members (with plan and trainer names via JOIN) */
    List<Member> getAllMembers();

    /** Get the total count of members */
    int getMemberCount();
}
