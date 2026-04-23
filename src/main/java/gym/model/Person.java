package gym.model;

/**
 * ============================================================
 * Abstract base class for all person entities in the system.
 * ============================================================
 *
 * OOP Principle: INHERITANCE
 * - Person is the parent class for Member and Trainer.
 * - Common fields (id, name, phone) are defined here once.
 * - Child classes inherit these fields, avoiding code duplication.
 *
 * OOP Principle: ABSTRACTION
 * - Declared 'abstract' because we never create a plain Person object.
 * - Only concrete subclasses (Member, Trainer) are instantiated.
 *
 * OOP Principle: ENCAPSULATION
 * - All fields are private.
 * - Access is provided only through public getters and setters.
 * - This protects data integrity and allows future validation.
 */
public abstract class Person {

    // Private fields — ENCAPSULATION: direct access is prevented
    private int id;
    private String name;
    private String phone;

    /**
     * Default constructor — required for creating empty objects
     * before setting fields individually (e.g., from ResultSet).
     */
    public Person() {
    }

    /**
     * Parameterized constructor — for creating fully initialized objects.
     *
     * @param id    unique identifier
     * @param name  person's full name
     * @param phone contact phone number
     */
    public Person(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // ===== Getters and Setters (Encapsulation) =====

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * toString() is overridden to provide a meaningful representation.
     * This is especially useful when Person objects are displayed
     * in JComboBox components — Swing calls toString() automatically.
     */
    @Override
    public String toString() {
        return name;
    }
}
