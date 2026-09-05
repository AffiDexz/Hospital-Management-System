import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // =====================================================
        // CREATE DATA STRUCTURE OBJECTS
        // =====================================================

        PatientBST bst = new PatientBST();
        EmergencyQueue queue = new EmergencyQueue();
        TreatmentStack stack = new TreatmentStack();

        Scanner sc = new Scanner(System.in);

        int choice;


        // =====================================================
        // MAIN MENU LOOP
        // =====================================================

        do {

            System.out.println();
            System.out.println("==============================================");
            System.out.println("       HOSPITAL PATIENT MANAGEMENT SYSTEM");
            System.out.println("==============================================");
            System.out.println("1.  Register Patient");
            System.out.println("2.  Search Patient");
            System.out.println("3.  Delete Patient");
            System.out.println("4.  Display All Patients");
            System.out.println("5.  Add Patient to Emergency Queue");
            System.out.println("6.  Treat Next Emergency Patient");
            System.out.println("7.  Display Emergency Queue");
            System.out.println("8.  Complete Treatment");
            System.out.println("9.  View Treatment History");
            System.out.println("10. Pop Last Treatment");
            System.out.println("11. Add Patient Visit");
            System.out.println("12. Search Patient Visit");
            System.out.println("13. Remove Patient Visit");
            System.out.println("14. Display Patient Visit History");
            System.out.println("15. Exit");
            System.out.println("==============================================");

            choice = readInt(sc, "Enter your choice: ");


            // =================================================
            // MENU OPTIONS
            // =================================================

            switch (choice) {


                // -------------------------------------------------
                // OPTION 1: REGISTER PATIENT
                // -------------------------------------------------

                case 1:

                    System.out.println("\n--- Register New Patient ---");

                    int newId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    if (bst.search(newId) != null) {

                        System.out.println(
                            "Patient ID already exists!"
                        );

                        break;
                    }

                    System.out.print("Enter Name: ");
                    String newName = sc.nextLine();

                    int newAge = readInt(
                        sc,
                        "Enter Age: "
                    );

                    System.out.print("Enter Contact: ");
                    String newContact = sc.nextLine();

                    System.out.print("Enter Medical Condition: ");
                    String newCondition = sc.nextLine();

                    bst.insert(
                        new Patient(
                            newId,
                            newName,
                            newAge,
                            newContact,
                            newCondition
                        )
                    );

                    System.out.println(
                        "Patient registered successfully!"
                    );

                    break;


                // -------------------------------------------------
                // OPTION 2: SEARCH PATIENT
                // -------------------------------------------------

                case 2:

                    System.out.println("\n--- Search Patient ---");

                    int searchId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient p = bst.search(searchId);

                    if (p != null) {

                        System.out.println("Patient found:");
                        System.out.println(p);

                    } else {

                        System.out.println(
                            "Patient with ID " + searchId +
                            " not found."
                        );
                    }

                    break;


                // -------------------------------------------------
                // OPTION 3: DELETE PATIENT
                // -------------------------------------------------

                case 3:

                    System.out.println(
                        "\n--- Delete Patient ---"
                    );

                    int deleteId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient deletePatient = bst.search(deleteId);

                    if (deletePatient == null) {

                        System.out.println(
                            "Patient with ID " + deleteId +
                            " not found."
                        );

                    } else {

                        bst.delete(deleteId);

                        System.out.println(
                            "Patient deleted successfully!"
                        );
                    }

                    break;


                // -------------------------------------------------
                // OPTION 4: DISPLAY ALL PATIENTS
                // -------------------------------------------------

                case 4:

                    System.out.println(
                        "\n--- All Patients ---"
                    );

                    bst.displayInOrder();

                    break;


                // -------------------------------------------------
                // OPTION 5: ADD TO EMERGENCY QUEUE
                // -------------------------------------------------

                case 5:

                    System.out.println(
                        "\n--- Add Patient to Emergency Queue ---"
                    );

                    int queueId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient queuePatient = bst.search(queueId);

                    if (queuePatient == null) {

                        System.out.println(
                            "Patient with ID " + queueId +
                            " not found."
                        );

                    } else {

                        queue.enqueue(queuePatient);

                        System.out.println(
                            "Patient added to emergency queue successfully!"
                        );
                    }

                    break;


                // -------------------------------------------------
                // OPTION 6: TREAT NEXT EMERGENCY PATIENT
                // -------------------------------------------------

                case 6:

                    System.out.println(
                        "\n--- Treat Next Emergency Patient ---"
                    );

                    Patient treated = queue.dequeue();

                    if (treated != null) {

                        System.out.println(
                            "Now treating:"
                        );

                        System.out.println(treated);
                    }

                    break;


                // -------------------------------------------------
                // OPTION 7: DISPLAY EMERGENCY QUEUE
                // -------------------------------------------------

                case 7:

                    System.out.println(
                        "\n--- Emergency Queue ---"
                    );

                    queue.display();

                    break;


                // -------------------------------------------------
                // OPTION 8: COMPLETE TREATMENT
                // -------------------------------------------------

                case 8:

                    System.out.println(
                        "\n--- Complete Treatment ---"
                    );

                    int treatmentId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient treatmentPatient =
                        bst.search(treatmentId);

                    if (treatmentPatient == null) {

                        System.out.println(
                            "Patient with ID " + treatmentId +
                            " not found."
                        );

                        break;
                    }

                    System.out.print("Enter Patient Name: ");
                    String treatmentName = sc.nextLine();

                    System.out.print("Enter Diagnosis: ");
                    String diagnosis = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Treatment Date: ");
                    String treatmentDate = sc.nextLine();

                    stack.push(
                        new TreatmentRecord(
                            treatmentId,
                            treatmentName,
                            diagnosis,
                            doctorName,
                            treatmentDate
                        )
                    );

                    System.out.println(
                        "Treatment record added successfully!"
                    );

                    break;


                // -------------------------------------------------
                // OPTION 9: VIEW TREATMENT HISTORY
                // -------------------------------------------------

                case 9:

                    System.out.println(
                        "\n--- Treatment History ---"
                    );

                    stack.display();

                    break;


                // -------------------------------------------------
                // OPTION 10: POP LAST TREATMENT
                // -------------------------------------------------

                case 10:

                    System.out.println(
                        "\n--- Pop Last Treatment ---"
                    );

                    TreatmentRecord popped = stack.pop();

                    if (popped != null) {

                        System.out.println(
                            "Removed treatment:"
                        );

                        System.out.println(popped);
                    }

                    break;


                // -------------------------------------------------
                // OPTION 11: ADD PATIENT VISIT
                // -------------------------------------------------

                case 11:

                    System.out.println(
                        "\n--- Add Patient Visit ---"
                    );

                    // Search for patient
                    int visitPatientId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient visitPatient =
                        bst.search(visitPatientId);

                    if (visitPatient == null) {

                        System.out.println(
                            "Patient with ID " +
                            visitPatientId +
                            " not found."
                        );

                        break;
                    }

                    // Get visit details
                    int visitId = readInt(
                        sc,
                        "Enter Visit ID: "
                    );

                    System.out.print("Enter Visit Date: ");
                    String visitDate = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String visitDoctor = sc.nextLine();

                    System.out.print("Enter Diagnosis: ");
                    String visitDiagnosis = sc.nextLine();

                    System.out.print("Enter Treatment: ");
                    String visitTreatment = sc.nextLine();

                    // Add visit to this patient's own VisitHistory
                    visitPatient.getVisitHistory().addVisit(
                        new Visit(
                            visitId,
                            visitDate,
                            visitDoctor,
                            visitDiagnosis,
                            visitTreatment
                        )
                    );

                    System.out.println(
                        "Visit added successfully!"
                    );

                    break;


                // -------------------------------------------------
                // OPTION 12: SEARCH PATIENT VISIT
                // -------------------------------------------------

                case 12:

                    System.out.println(
                        "\n--- Search Patient Visit ---"
                    );

                    // Search patient first
                    int searchVisitPatientId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient searchVisitPatient =
                        bst.search(searchVisitPatientId);

                    if (searchVisitPatient == null) {

                        System.out.println(
                            "Patient with ID " +
                            searchVisitPatientId +
                            " not found."
                        );

                        break;
                    }

                    // Search visit inside patient's history
                    int searchVisitId = readInt(
                        sc,
                        "Enter Visit ID: "
                    );

                    Visit foundVisit =
                        searchVisitPatient
                            .getVisitHistory()
                            .searchVisit(searchVisitId);

                    if (foundVisit != null) {

                        System.out.println(
                            "Visit found:"
                        );

                        System.out.println(foundVisit);

                    } else {

                        System.out.println(
                            "Visit with ID " +
                            searchVisitId +
                            " not found."
                        );
                    }

                    break;


                // -------------------------------------------------
                // OPTION 13: REMOVE PATIENT VISIT
                // -------------------------------------------------

                case 13:

                    System.out.println(
                        "\n--- Remove Patient Visit ---"
                    );

                    // Search patient first
                    int removeVisitPatientId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient removeVisitPatient =
                        bst.search(removeVisitPatientId);

                    if (removeVisitPatient == null) {

                        System.out.println(
                            "Patient with ID " +
                            removeVisitPatientId +
                            " not found."
                        );

                        break;
                    }

                    // Get visit ID
                    int removeVisitId = readInt(
                        sc,
                        "Enter Visit ID: "
                    );

                    // Remove visit from patient's history
                    removeVisitPatient
                        .getVisitHistory()
                        .removeVisit(removeVisitId);

                    break;


                // -------------------------------------------------
                // OPTION 14: DISPLAY PATIENT VISIT HISTORY
                // -------------------------------------------------

                case 14:

                    System.out.println(
                        "\n--- Patient Visit History ---"
                    );

                    // Search patient first
                    int historyPatientId = readInt(
                        sc,
                        "Enter Patient ID: "
                    );

                    Patient historyPatient =
                        bst.search(historyPatientId);

                    if (historyPatient == null) {

                        System.out.println(
                            "Patient with ID " +
                            historyPatientId +
                            " not found."
                        );

                        break;
                    }

                    // Display this patient's own visit history
                    historyPatient
                        .getVisitHistory()
                        .display();

                    break;


                // -------------------------------------------------
                // OPTION 15: EXIT
                // -------------------------------------------------

                case 15:

                    System.out.println(
                        "\nExiting... Goodbye!"
                    );

                    break;


                // -------------------------------------------------
                // INVALID OPTION
                // -------------------------------------------------

                default:

                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }

        } while (choice != 15);


        // Close Scanner
        sc.close();
    }


    // =========================================================
    // SAFE INTEGER INPUT HELPER
    // =========================================================

    /**
     * Safely reads an integer from the user.
     *
     * If the user enters text instead of a number,
     * the program will not crash.
     */
    private static int readInt(Scanner sc, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (sc.hasNextInt()) {

                int value = sc.nextInt();

                // Clear leftover newline
                sc.nextLine();

                return value;

            } else {

                System.out.println(
                    "Invalid input. Please enter a number."
                );

                // Remove invalid input
                sc.nextLine();
            }
        }
    }
}
