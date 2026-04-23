package gym.model;

/**
 * ============================================================
 * MembershipPlan model (POJO).
 * ============================================================
 *
 * Represents a gym membership plan (e.g., Monthly, Quarterly, Yearly).
 * Each member is assigned one plan via the plan_id foreign key.
 *
 * Fields:
 * - id:       auto-generated primary key
 * - name:     plan name (e.g., "Monthly")
 * - duration: plan duration in days (e.g., 30, 90, 365)
 * - price:    plan cost in currency units
 *
 * OOP Principle: ENCAPSULATION
 * - All fields are private with public getters/setters.
 */
public class MembershipPlan {

    private int id;
    private String name;
    private int duration;   // Duration in days
    private double price;

    /** Default constructor */
    public MembershipPlan() {
    }

    /** Parameterized constructor */
    public MembershipPlan(int id, String name, int duration, double price) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.price = price;
    }

    // ===== Getters and Setters =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * toString() is used by JComboBox to display plan info.
     * Shows name with duration and price for easy identification.
     */
    @Override
    public String toString() {
        return name + " (" + duration + " days - Rs." + String.format("%.0f", price) + ")";
    }
}
