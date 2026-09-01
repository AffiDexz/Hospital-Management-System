
/**
 * PatientBST.java
 * Binary Search Tree for storing Patient records.
 *
 * Patient ID is used as the key.
 * Smaller Patient IDs go to the left.
 * Larger Patient IDs go to the right.
 */
public class PatientBST {

    // Root node of the Binary Search Tree
    private PatientNode root;


    // =========================================================
    // INSERT
    // =========================================================

    /**
     * Inserts a patient into the BST.
     *
     * @param p Patient to be inserted
     */
    public void insert(Patient p) {
        root = insertHelper(root, p);
    }

    /**
     * Recursive helper method for insertion.
     */
    private PatientNode insertHelper(PatientNode current, Patient p) {

        // Empty position found - create a new node
        if (current == null) {
            return new PatientNode(p);
        }

        int currentId = current.getPatient().getPatientId();

        // Smaller ID -> go left
        if (p.getPatientId() < currentId) {

            current.setLeft(
                insertHelper(current.getLeft(), p)
            );

        }
        // Larger ID -> go right
        else if (p.getPatientId() > currentId) {

            current.setRight(
                insertHelper(current.getRight(), p)
            );

        }
        // Duplicate ID
        else {

            System.out.println(
                "Patient with ID " + p.getPatientId()
                + " already exists. Duplicate not inserted."
            );
        }

        return current;
    }


    // =========================================================
    // SEARCH
    // =========================================================

    /**
     * Searches for a patient by ID.
     *
     * @param id Patient ID to search for
     * @return the Patient if found, or null if not found
     */
    public Patient search(int id) {
        return searchHelper(root, id);
    }

    /**
     * Recursive helper method for searching.
     */
    private Patient searchHelper(PatientNode current, int id) {

        // Current node is null - patient not found
        if (current == null) {
            return null;
        }

        int currentId = current.getPatient().getPatientId();

        // Patient found
        if (id == currentId) {
            return current.getPatient();
        }

        // Search ID is smaller -> search left subtree
        if (id < currentId) {
            return searchHelper(current.getLeft(), id);
        }

        // Search ID is larger -> search right subtree
        return searchHelper(current.getRight(), id);
    }


    // =========================================================
    // DELETE
    // =========================================================

    /**
     * Deletes a patient by ID from the BST.
     *
     * @param id Patient ID to delete
     */
    public void delete(int id) {
        root = deleteHelper(root, id);
    }

    /**
     * Recursive helper method for deletion.
     *
     * Handles three cases:
     *
     * 1. Leaf node
     * 2. Node with one child
     * 3. Node with two children
     */
    private PatientNode deleteHelper(PatientNode current, int id) {

        // Tree is empty or patient was not found
        if (current == null) {
            System.out.println(
                "Patient with ID " + id + " not found."
            );
            return null;
        }

        int currentId = current.getPatient().getPatientId();


        // -----------------------------------------------------
        // Search for the node to delete
        // -----------------------------------------------------

        // ID is smaller -> go left
        if (id < currentId) {

            current.setLeft(
                deleteHelper(current.getLeft(), id)
            );

            return current;
        }


        // ID is larger -> go right
        else if (id > currentId) {

            current.setRight(
                deleteHelper(current.getRight(), id)
            );

            return current;
        }


        // -----------------------------------------------------
        // Node found - now handle deletion cases
        // -----------------------------------------------------


        // Case 1 & Case 2:
        // No left child OR only right child
        if (current.getLeft() == null) {

            return current.getRight();
        }


        // Case 1 & Case 2:
        // No right child OR only left child
        if (current.getRight() == null) {

            return current.getLeft();
        }


        // -----------------------------------------------------
        // Case 3:
        // Node has TWO children
        // -----------------------------------------------------

        // Step 1:
        // Find the smallest node in the right subtree.
        // This is the inorder successor.
        PatientNode successor = findMin(current.getRight());


        // Step 2:
        // Copy the successor's patient into the current node.
        current.setPatient(successor.getPatient());


        // Step 3:
        // Delete the successor from the right subtree.
        current.setRight(
            deleteHelper(
                current.getRight(),
                successor.getPatient().getPatientId()
            )
        );


        return current;
    }


    // =========================================================
    // FIND MINIMUM
    // =========================================================

    /**
     * Finds the node with the smallest Patient ID
     * in a given subtree.
     *
     * @param node root of the subtree
     * @return node containing the smallest Patient ID
     */
    private PatientNode findMin(PatientNode node) {

        // The smallest value is always at the
        // leftmost node of the subtree.
        while (node.getLeft() != null) {
            node = node.getLeft();
        }

        return node;
    }


    // =========================================================
    // IN-ORDER TRAVERSAL
    // =========================================================

    /**
     * Displays all patients in ascending order of Patient ID.
     */
    public void displayInOrder() {

        if (root == null) {
            System.out.println("No patients found.");
            return;
        }

        System.out.println("\nPatients in ascending ID order:");
        inOrderHelper(root);
    }

    /**
     * Recursive helper for in-order traversal.
     *
     * Order:
     * Left -> Root -> Right
     */
    private void inOrderHelper(PatientNode current) {

        if (current == null) {
            return;
        }

        // Visit left subtree
        inOrderHelper(current.getLeft());

        // Visit current node
        System.out.println(current.getPatient());

        // Visit right subtree
        inOrderHelper(current.getRight());
    }
}

