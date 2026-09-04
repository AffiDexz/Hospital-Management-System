/**
 * VisitNode.java
 * A single node in a patient's visit history linked list.
 */
public class VisitNode {
    private Visit visit;      // this node's visit
    private VisitNode next;   // points to the next visit in the list

    public VisitNode(Visit visit) {
        this.visit = visit;
        this.next = null;
    }

    public Visit getVisit()          { return visit; }
    public VisitNode getNext()       { return next; }
    public void setNext(VisitNode n) { this.next = n; }
}