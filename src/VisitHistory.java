/**
 * VisitHistory.java
 * A manually implemented singly linked list for one patient's visits.
 */
public class VisitHistory {

    private VisitNode head;   // first node in the list


    // =========================================================
    // IS EMPTY
    // =========================================================

    /**
     * Checks whether the visit history is empty.
     *
     * @return true if the list is empty, otherwise false
     */
    public boolean isEmpty() {
        return head == null;
    }


    // =========================================================
    // ADD VISIT
    // =========================================================

    /**
     * ADD VISIT — adds a new visit to the end of the list.
     *
     * @param v Visit to be added
     */
    public void addVisit(Visit v) {

        // Create a new node
        VisitNode newNode = new VisitNode(v);

        // Case 1: List is empty
        if (isEmpty()) {
            head = newNode;
            return;
        }

        // Case 2: List already contains visits
        // Start from the head and find the last node
        VisitNode temp = head;

        while (temp.getNext() != null) {
            temp = temp.getNext();
        }

        // Add the new node at the end
        temp.setNext(newNode);
    }


    // =========================================================
    // SEARCH VISIT
    // =========================================================

    /**
     * SEARCH VISIT — searches for a visit by visit ID.
     *
     * @param visitId visit ID to search for
     * @return the Visit if found, otherwise null
     */
    public Visit searchVisit(int visitId) {

        // Start from the head
        VisitNode temp = head;

        // Traverse the entire list
        while (temp != null) {

            // Check if the current visit ID matches
            if (temp.getVisit().getVisitId() == visitId) {
                return temp.getVisit();
            }

            // Move to the next node
            temp = temp.getNext();
        }

        // Visit not found
        return null;
    }


    // =========================================================
    // REMOVE VISIT
    // =========================================================

    /**
     * REMOVE VISIT — removes a visit by visit ID.
     *
     * Handles:
     * 1. Empty list
     * 2. First node
     * 3. Middle node
     * 4. Last node
     * 5. Visit not found
     *
     * @param visitId visit ID to remove
     */
    public void removeVisit(int visitId) {

        // Case 0: List is empty
        if (isEmpty()) {
            System.out.println("No visit history found.");
            return;
        }


        // -----------------------------------------------------
        // Case 1: The head node is the node to remove
        // -----------------------------------------------------

        if (head.getVisit().getVisitId() == visitId) {

            // Move head to the next node
            head = head.getNext();

            System.out.println(
                "Visit " + visitId + " removed."
            );

            return;
        }


        // -----------------------------------------------------
        // Case 2: Middle or last node
        // -----------------------------------------------------

        // prev = node before current
        VisitNode prev = head;

        // current = node currently being checked
        VisitNode current = head.getNext();


        // Traverse the list
        while (current != null) {

            // Check whether current is the node to remove
            if (current.getVisit().getVisitId() == visitId) {

                // Bypass current node
                prev.setNext(current.getNext());

                System.out.println(
                    "Visit " + visitId + " removed."
                );

                return;
            }

            // Move both references one step forward
            prev = current;
            current = current.getNext();
        }


        // -----------------------------------------------------
        // Case 3: Visit not found
        // -----------------------------------------------------

        System.out.println(
            "Visit " + visitId + " not found."
        );
    }


    // =========================================================
    // DISPLAY
    // =========================================================

    /**
     * DISPLAY — displays all visits from first to last.
     */
    public void display() {

        // List is empty
        if (isEmpty()) {
            System.out.println(
                "No visit history found."
            );
            return;
        }

        System.out.println(
            "\nPatient Visit History:"
        );

        // Start from the head
        VisitNode current = head;

        // Traverse the complete list
        while (current != null) {

            System.out.println(current.getVisit());

            current = current.getNext();
        }
    }
}
