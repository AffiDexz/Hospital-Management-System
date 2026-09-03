/**
 * StackNode.java
 * A single node in the Treatment Stack.
 */
public class StackNode {
    private TreatmentRecord record;   // this node's treatment record
    private StackNode next;           // points to the node below it in the stack

    public StackNode(TreatmentRecord record) {
        this.record = record;
        this.next = null;
    }

    public TreatmentRecord getRecord() { return record; }
    public StackNode getNext()         { return next; }
    public void setNext(StackNode n)   { this.next = n; }
}