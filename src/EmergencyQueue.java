/**
 * EmergencyQueue.java
 * A manually implemented FIFO queue for emergency patients.
 */
public class EmergencyQueue {

    private QueueNode front;   // remove from here
    private QueueNode rear;    // add here


    // =========================================================
    // IS EMPTY
    // =========================================================

    /**
     * Checks whether the emergency queue is empty.
     *
     * @return true if the queue is empty, otherwise false
     */
    public boolean isEmpty() {
        return front == null;
    }


    // =========================================================
    // ENQUEUE
    // =========================================================

    /**
     * ENQUEUE — adds a patient to the rear of the queue.
     *
     * @param p Patient to be added
     */
    public void enqueue(Patient p) {

        // Create a new node for the patient
        QueueNode newNode = new QueueNode(p);

        // If the queue is empty
        if (isEmpty()) {

            // The new node is both front and rear
            front = newNode;
            rear = newNode;

        } else {

            // Connect the current rear to the new node
            rear.setNext(newNode);

            // Move rear to the new node
            rear = newNode;
        }
    }


    // =========================================================
    // DEQUEUE
    // =========================================================

    /**
     * DEQUEUE — removes and returns the patient at the front.
     *
     * @return removed Patient, or null if the queue is empty
     */
    public Patient dequeue() {

        // Queue is empty
        if (isEmpty()) {
            System.out.println(
                "Emergency queue is empty. No patient to treat."
            );
            return null;
        }

        // Store the patient at the front
        Patient p = front.getPatient();

        // Move front to the next node
        front = front.getNext();

        // If front becomes null, the queue is now empty.
        // Therefore rear must also become null.
        if (front == null) {
            rear = null;
        }

        // Return the removed patient
        return p;
    }


    // =========================================================
    // DISPLAY
    // =========================================================

    /**
     * DISPLAY — displays all patients from front to rear.
     */
    public void display() {

        // Queue is empty
        if (isEmpty()) {
            System.out.println(
                "Emergency queue is empty."
            );
            return;
        }

        System.out.println(
            "\nEmergency Queue (front to rear):"
        );

        // Start from the front
        QueueNode current = front;

        // Traverse until the end of the queue
        while (current != null) {

            System.out.println(current.getPatient());

            current = current.getNext();
        }
    }
}
