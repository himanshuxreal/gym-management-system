package gym.model;

/**
 * ============================================================
 * Attendance model (POJO).
 * ============================================================
 *
 * Tracks daily attendance for gym members.
 *
 * Fields:
 * - id:        auto-generated primary key
 * - memberId:  FK → members table
 * - date:      attendance date (format: yyyy-MM-dd)
 * - status:    "Present" or "Absent"
 *
 * memberName is a transient display field populated via SQL JOIN.
 */
public class Attendance {

    private int id;
    private int memberId;
    private String date;
    private String status;  // "Present" or "Absent"

    // Display-only field (from JOIN, not stored in attendance table)
    private String memberName;

    /** Default constructor */
    public Attendance() {
    }

    /** Parameterized constructor */
    public Attendance(int id, int memberId, String date, String status) {
        this.id = id;
        this.memberId = memberId;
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
