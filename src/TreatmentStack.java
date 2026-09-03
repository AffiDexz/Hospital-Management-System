/**
 * TreatmentStack.java
 * A manually implemented LIFO stack for completed treatments.
 */
public class TreatmentStack {

    private StackNode top;   // the most recently added record


    // =========================================================
    // IS EMPTY
    // =========================================================

    /**
     * Checks whether the treatment stack is empty.
     *
     * @return true if the stack is empty, otherwise false
     */
    public boolean isEmpty() {
        return top == null;
    }


    // =========================================================
    // PUSH
    // =========================================================

    /**
     * PUSH — adds a new treatment record to the top of the stack.
     *
     * @param record Treatment record to be added
     */
    public void push(TreatmentRecord record) {

        // Create a new node
        StackNode newNode = new StackNode(record);

        // Connect the new node to the current top
        newNode.setNext(top);

        // Move top to the new node
        top = newNode;
    }


    // =========================================================
    // POP
    // =========================================================

    /**
     * POP — removes and returns the record at the top.
     *
     * @return removed TreatmentRecord, or null if the stack is empty
     */
    public TreatmentRecord pop() {

        // Stack is empty
        if (isEmpty()) {
            System.out.println(
                "Treatment history is empty. Nothing to pop."
            );
            return null;
        }

        // Store the record at the top
        TreatmentRecord record = top.getRecord();

        // Move top to the next node below it
        top = top.getNext();

        // Return the removed record
        return record;
    }


    // =========================================================
    // DISPLAY
    // =========================================================

    /**
     * DISPLAY — displays all treatment records
     * from top to bottom.
     */
    public void display() {

        if (isEmpty()) {
            System.out.println(
                "Treatment history is empty."
            );
            return;
        }

        System.out.println(
            "\nTreatment History (most recent first):"
        );

        // Start from the top
        StackNode current = top;

        // Traverse from top to bottom
        while (current != null) {

            System.out.println(current.getRecord());

            current = current.getNext();
        }
    }
}
