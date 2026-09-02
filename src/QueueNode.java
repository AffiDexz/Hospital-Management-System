/**
 * QueueNode.java
 * A single node in the Emergency Queue (a linked structure).
 */
public class QueueNode {
    private Patient patient;   // this node's patient
    private QueueNode next;    // points to the node behind it in the queue

    public QueueNode(Patient patient) {
        this.patient = patient;
        this.next = null;
    }

    public Patient getPatient()      { return patient; }
    public QueueNode getNext()       { return next; }
    public void setNext(QueueNode n) { this.next = n; }
}