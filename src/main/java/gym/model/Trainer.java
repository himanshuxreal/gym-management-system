package gym.model;

/**
 * ============================================================
 * Trainer model class — extends Person (INHERITANCE).
 * ============================================================
 *
 * Represents a gym trainer with a specialization field.
 *
 * OOP Principle: INHERITANCE
 * - Trainer IS-A Person → inherits id, name, phone from Person.
 * - Only the 'specialization' field is unique to Trainer.
 *
 * In the database, trainers can be assigned to members
 * via the trainer_id foreign key in the members table.
 */
public class Trainer extends Person {

    private String specialization;

    /** Default constructor */
    public Trainer() {
        super();
    }

    /** Parameterized constructor */
    public Trainer(int id, String name, String specialization, String phone) {
        super(id, name, phone);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    /**
     * toString() returns just the name — used by JComboBox for display.
     * Inherited from Person, no override needed.
     */
}
