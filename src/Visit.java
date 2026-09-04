/**
 * Visit.java
 * Holds the details of one hospital visit.
 */
public class Visit {
    private int visitId;
    private String visitDate;
    private String doctorName;
    private String diagnosis;
    private String treatment;

    public Visit(int visitId, String visitDate, String doctorName,
                 String diagnosis, String treatment) {
        this.visitId = visitId;
        this.visitDate = visitDate;
        this.doctorName = doctorName;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
    }

    public int getVisitId() { return visitId; }

    @Override
    public String toString() {
        return String.format(
            "Visit %-3d | Date: %-12s | Doctor: %-10s | Diagnosis: %-12s | Treatment: %s",
            visitId, visitDate, doctorName, diagnosis, treatment
        );
    }
}