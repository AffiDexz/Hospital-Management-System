/**
 * Patient.java
 * Model class representing a single patient record.
 *
 * This is a plain data-holder (POJO). It stores patient information.
 * Each Patient also has its own VisitHistory linked list.
 */
public class Patient {

    // ---- Fields: all private for encapsulation ----

    // patientId is the KEY used by the Binary Search Tree.
    // It is final because changing an ID after insertion
    // would break the BST ordering.
    private final int patientId;

    private String name;
    private int age;
    private String contactNumber;
    private String medicalCondition;

    // Each patient has their own visit history.
    private VisitHistory visitHistory;


    // ---- Constructor ----

    public Patient(int patientId, String name, int age,
                   String contactNumber, String medicalCondition) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;
        this.medicalCondition = medicalCondition;

        // Create an empty visit history for this patient
        this.visitHistory = new VisitHistory();
    }


    // ---- Getters ----

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    /**
     * Returns this patient's visit history.
     */
    public VisitHistory getVisitHistory() {
        return visitHistory;
    }


    // ---- Setters ----

    // There is deliberately no setter for patientId.
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Setter with a basic validity check.
     */
    public void setAge(int age) {

        if (age < 0 || age > 120) {
            throw new IllegalArgumentException(
                "Age must be between 0 and 120."
            );
        }

        this.age = age;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }


    // ---- Display helper ----

    /**
     * Returns a neatly formatted one-line summary of this patient.
     */
    @Override
    public String toString() {

        return String.format(
            "ID: %-5d | Name: %-15s | Age: %-3d | Contact: %-12s | Condition: %s",
            patientId,
            name,
            age,
            contactNumber,
            medicalCondition
        );
    }
}
