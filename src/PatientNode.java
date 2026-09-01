public class PatientNode {
    private Patient patient;      // the patient this node holds
    private PatientNode left;     // left child (smaller Patient IDs)
    private PatientNode right;    // right child (larger Patient IDs)

    public PatientNode(Patient patient) {
        this.patient = patient;
        this.left = null;
        this.right = null;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {   // needed later for BST delete (two-children case)
        this.patient = patient;
    }

    public PatientNode getLeft() {
        return left;
    }

    public void setLeft(PatientNode left) {
        this.left = left;
    }

    public PatientNode getRight() {
        return right;
    }

    public void setRight(PatientNode right) {
        this.right = right;
    }
}