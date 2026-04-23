package gym.model;

/**
 * ============================================================
 * Member model class — extends Person (INHERITANCE).
 * ============================================================
 *
 * Represents a gym member with additional fields:
 * - age, email (personal info)
 * - planId (FK → membership_plans table)
 * - trainerId (FK → trainers table)
 * - joinDate (when the member enrolled)
 *
 * OOP Principle: INHERITANCE
 * - Member IS-A Person → inherits id, name, phone from Person.
 * - Only member-specific fields are declared here.
 *
 * OOP Principle: ENCAPSULATION
 * - All fields are private with public getters/setters.
 *
 * Note: planName and trainerName are transient display fields
 * populated via SQL JOINs — they are NOT stored in the members table.
 */
public class Member extends Person {

    private int age;
    private String email;
    private int planId;      // Foreign Key → membership_plans.id
    private int trainerId;   // Foreign Key → trainers.id
    private String joinDate; // Date when member joined the gym

    // Display-only fields (populated from JOIN queries, not stored in DB)
    private String planName;
    private String trainerName;

    /** Default constructor */
    public Member() {
        super();
    }

    /** Parameterized constructor with all fields */
    public Member(int id, String name, int age, String phone, String email,
                  int planId, int trainerId, String joinDate) {
        super(id, name, phone);
        this.age = age;
        this.email = email;
        this.planId = planId;
        this.trainerId = trainerId;
        this.joinDate = joinDate;
    }

    // ===== Getters and Setters =====

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public String getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }
}
