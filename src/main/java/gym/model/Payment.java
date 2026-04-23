package gym.model;

/**
 * ============================================================
 * Payment model (POJO).
 * ============================================================
 *
 * Tracks payments made by gym members.
 *
 * Fields:
 * - id:        auto-generated primary key
 * - memberId:  FK → members table
 * - amount:    payment amount
 * - date:      payment date (format: yyyy-MM-dd)
 * - status:    "Paid" or "Pending"
 *
 * memberName is a transient display field populated via SQL JOIN.
 */
public class Payment {

    private int id;
    private int memberId;
    private double amount;
    private String date;
    private String status;  // "Paid" or "Pending"

    // Display-only field (from JOIN, not stored in payments table)
    private String memberName;

    /** Default constructor */
    public Payment() {
    }

    /** Parameterized constructor */
    public Payment(int id, int memberId, double amount, String date, String status) {
        this.id = id;
        this.memberId = memberId;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    // ===== Getters and Setters =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
}
