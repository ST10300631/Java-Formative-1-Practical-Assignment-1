import java.util.ArrayList;
import java.util.Scanner;

    public class Hospital_System extends Patient {

        private String HospitalName;

        Scanner scanner = new Scanner(System.in);

        public void Start() {
            boolean running = true;

            while (running) {
                System.out.println("\n========= MediCare Hospital =========");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by Id");
                System.out.println("4. Delete Patient by Id");
                System.out.println("5. Update Patient by Id");
                System.out.println("6. Bed Management Operations");
                System.out.println("7. Exit System");
                System.out.println("========================================");
                System.out.print("Please select an option (1-7): ");

                // Read user menu selection
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        register();
                        break;
                    case 2:
                        DisplayAllRecords();
                        break;
                    case 3:
                        SearchPatient();
                        break;
                    case 4:
                        DeletePatient();
                        break;
                    case 5:
                        UpDatePatient();
                        break;
                    case 6: bedMenu();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Exiting system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option! Please enter a number between 1 and 6.");
                        break;
                }
            }

            // close scanner ending completely
            scanner.close();
        }

            // 1. Declare and initialize the ArrayList
        ArrayList<Patient> patientList = new ArrayList<>();

        public void register() {
            System.out.println("Welcome new Patient");

            System.out.println("***************************");
            System.out.println(" What is your FirstName?");
            String FirstName = scanner.nextLine();
            while (FirstName.trim().isEmpty()) {
                System.out.println("Cannot be empty. Enter FirstName:");
                FirstName = scanner.nextLine();
            }

            System.out.println("***************************");
            System.out.println(" What is your LastName?");
            String LastName = scanner.nextLine();
            while (LastName.trim().isEmpty()) {
                System.out.println("Cannot be empty. Enter LastName:");
                LastName = scanner.nextLine();
            }

            System.out.println("***************************");
            System.out.println(" What is your Age?");
            int Age = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            System.out.println("***************************");
            System.out.println(" What is your Gender?");
            String Gender = scanner.nextLine();

            System.out.println("***************************");
            System.out.println(" What is your MedicalCondition?");
            String MedicalCondition = scanner.nextLine();

            // 1. Gather and Validate the Enum Category
            System.out.println("***************************");
            System.out.println(" Select Patient Category (1. Inpatient, 2. Outpatient, 3. Emergency):");
            int catChoice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            PatientCategory selectedCategory = null;
            while (selectedCategory == null) {
                if (catChoice == 1) selectedCategory = PatientCategory.INPATIENT;
                else if (catChoice == 2) selectedCategory = PatientCategory.OUTPATIENT;
                else if (catChoice == 3) selectedCategory = PatientCategory.EMERGENCY;
                else {
                    System.out.println("Invalid selection. Enter 1, 2, or 3:");
                    catChoice = scanner.nextInt();
                    scanner.nextLine();
                }
            }

            // 2. Polymorphic Object Creation
            if (selectedCategory == PatientCategory.INPATIENT) {
                // Gather additional fields strictly required for an Inpatient
                System.out.print("Enter Ward Number: ");
                int ward = scanner.nextInt();
                System.out.print("Enter Bed Number: ");
                int bed = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                // Instantiates using the child class constructor
                Inpatient newInpatient = new Inpatient(FirstName, LastName, Age, Gender, MedicalCondition, ward, bed);
                patientList.add(newInpatient);

            } else {
                // Instantiates using the standard base Patient constructor
                Patient newPatient = new Patient(FirstName, LastName, Age, Gender, MedicalCondition, selectedCategory);
                patientList.add(newPatient);
            }

            System.out.println("Patient successfully registered!");
        }


        public void SearchPatient() {
            // 1. Check if the list has any records first
            if (patientList.isEmpty()) {
                System.out.println("No patient records available to search.");
                return;
            }

            System.out.println("Enter the Patient Number to search:");
            int searchNumber = scanner.nextInt();
            scanner.nextLine(); // Clear the newline buffer

            // 2. Convert the 1-based display number back to a 0-based list index
            int targetIndex = searchNumber - 1;

            // 3. Validate if the number exists within the current list size
            if (targetIndex >= 0 && targetIndex < patientList.size()) {
                Patient patient = patientList.get(targetIndex);

                System.out.println("\n========== Patient Found ==========");
                System.out.println("Patient #" + searchNumber);
                System.out.println("Name: " + patient.getFirstName() + " " + patient.getLastName());
                System.out.println("Age: " + patient.getAge());
                System.out.println("Gender: " + patient.getGender());
                System.out.println("Condition: " + patient.getMedicalCondition());
                System.out.println("-----------------------------------");
            } else {
                System.out.println("Error: Patient #" + searchNumber + " does not exist.");
            }
        }

        public void UpDatePatient() {

            // 1. Check if the list has any records to update
            if (patientList.isEmpty()) {
                System.out.println("No patient records available to update.");
                return;
            }

            System.out.println("Enter the Patient Number you want to UPDATE:");
            int updateNumber = scanner.nextInt();
            scanner.nextLine(); // Clear the newline buffer

            // 2. Convert the 1-based display number to a 0-based index
            int targetIndex = updateNumber - 1;

            // 3. Validate if the patient exists
            if (targetIndex >= 0 && targetIndex < patientList.size()) {
                // Fetch the existing patient object reference
                Patient patient = patientList.get(targetIndex);

                System.out.println("\nUpdating records for: " + patient.getFirstName() + " " + patient.getLastName());
                System.out.println("Leave field blank and press Enter to keep current value.");

                // Update First Name
                System.out.print("New FirstName (" + patient.getFirstName() + "): ");
                String newFirstName = scanner.nextLine();
                if (!newFirstName.trim().isEmpty()) {
                    patient.setFirstName(newFirstName);
                }

                // Update Last Name
                System.out.print("New LastName (" + patient.getLastName() + "): ");
                String newLastName = scanner.nextLine();
                if (!newLastName.trim().isEmpty()) {
                    patient.setLastName(newLastName);
                }

                // Update Age
                System.out.print("New Age (" + patient.getAge() + "): ");
                String newAgeInput = scanner.nextLine();
                if (!newAgeInput.trim().isEmpty()) {
                    patient.setAge(Integer.parseInt(newAgeInput));
                }

                // Update Gender
                System.out.print("New Gender (" + patient.getGender() + "): ");
                String newGender = scanner.nextLine();
                if (!newGender.trim().isEmpty()) {
                    patient.setGender(newGender);
                }

                // Update Medical Condition
                System.out.print("New MedicalCondition (" + patient.getMedicalCondition() + "): ");
                String newCondition = scanner.nextLine();
                if (!newCondition.trim().isEmpty()) {
                    patient.setMedicalCondition(newCondition);
                }

                System.out.println("Success: Patient #" + updateNumber + " record has been updated!");
            } else {
                System.out.println("Error: Patient #" + updateNumber + " does not exist.");
            }
        }

        public void DeletePatient() {

            // 1. Check if the list has any records to delete
            if (patientList.isEmpty()) {
                System.out.println("No patient records available to delete.");
                return;
            }

            System.out.println("Enter the Patient Number you want to REMOVE:");
            int deleteNumber = scanner.nextInt();
            scanner.nextLine(); // Clear the newline buffer

            // 2. Convert the 1-based display number to a 0-based index
            int targetIndex = deleteNumber - 1;

            // 3. Validate if the number exists before removing
            if (targetIndex >= 0 && targetIndex < patientList.size()) {
                // Fetch the name first just to confirm to the user who was removed
                String removedName = patientList.get(targetIndex).getFirstName() + " " + patientList.get(targetIndex).getLastName();

                // Remove the item from the ArrayList
                patientList.remove(targetIndex);

                System.out.println("Success: Patient #" + deleteNumber + " (" + removedName + ") has been deleted.");
            } else {
                System.out.println("Error: Patient #" + deleteNumber + " does not exist.");
            }
        }

        public void DisplayAllRecords() {
            System.out.println("\n========== All Registered Patients ==========");
            if (patientList.isEmpty()) {
                System.out.println("No patient records found.");
                return;
            }

            for (int i = 0; i < patientList.size(); i++) {
                System.out.println("Patient #" + (i + 1));
                // Dynamically calls standard details OR extended details depending on object type
                patientList.get(i).displayDetails();
                System.out.println("---------------------------------------------");
            }
        }


        // 4 rows, 5 columns = 20 beds total
        Patient[][] ward = new Patient[4][5];

        // Helper method to convert a 1-20 bed number to Row index
        private int getRow(int bedNum) { return (bedNum - 1) / 5; }

        // Helper method to convert a 1-20 bed number to Column index
        private int getCol(int bedNum) { return (bedNum - 1) % 5; }

        // Helper method to generate the B01 - B20 labels dynamically
        private String getBedLabel(int row, int col) {
            int num = (row * 5) + col + 1;
            return String.format("B%02d", num);
        }

        // METHOD A: Display the complete ward layout grid
        public void displayWardLayout() {
            System.out.println("\n================ WARD LAYOUT ================");
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 5; c++) {
                    String label = getBedLabel(r, c);
                    if (ward[r][c] == null) {
                        System.out.print(label + " [Available]  ");
                    } else {
                        System.out.print(label + " [" + ward[r][c].getFirstName() + "]  ");
                    }
                }
                System.out.println(); // New line after each row
            }
        }

        // METHOD B: Display only available beds
        public void displayAvailableBeds() {
            System.out.println("\n--- Available Beds ---");
            boolean empty = true;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 5; c++) {
                    if (ward[r][c] == null) {
                        System.out.print(getBedLabel(r, c) + " ");
                        empty = false;
                    }
                }
            }
            if (empty) System.out.print("None (Ward is Full!)");
            System.out.println();
        }

        // METHOD C: Display only occupied beds
        public void displayOccupiedBeds() {
            System.out.println("\n--- Occupied Beds ---");
            boolean empty = true;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 5; c++) {
                    if (ward[r][c] != null) {
                        System.out.println(getBedLabel(r, c) + ": " + ward[r][c].getFirstName() + " " + ward[r][c].getLastName());
                        empty = false;
                    }
                }
            }
            if (empty) System.out.println("No beds are currently occupied.");
        }

        // METHOD: Allocate an available bed to an inpatient
        public void allocateBed() {
            if (patientList.isEmpty()) {
                System.out.println("No patient records available.");
                return;
            }

            System.out.println("Enter the Patient Number to allocate a bed to:");
            int pNum = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            int targetIndex = pNum - 1;
            if (targetIndex < 0 || targetIndex >= patientList.size()) {
                System.out.println("Error: Invalid Patient Number.");
                return;
            }

            Patient patient = patientList.get(targetIndex);

            // 1. RULE ENFORCEMENT: Check enum instead of text strings
            if (patient.getCategory() != PatientCategory.INPATIENT) {
                System.out.println("Error: Allocation denied. " + patient.getFirstName() + " is an " + patient.getCategory() + ".");
                return;
            }

            displayAvailableBeds();
            System.out.print("Select an available bed number (1-20): ");
            int bedChoice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            if (bedChoice < 1 || bedChoice > 20) {
                System.out.println("Invalid bed selection.");
                return;
            }

            int row = (bedChoice - 1) / 5;
            int col = (bedChoice - 1) % 5;

            if (ward[row][col] != null) {
                System.out.println("Error: That bed is already taken.");
            } else {
                // 2. Store patient in the 2D grid
                ward[row][col] = patient;

                // 3. DOWNCASTING: Safely cast to Inpatient to update the internal object fields
                Inpatient inpatient = (Inpatient) patient;
                // Assuming your layout handles Ward 1 by default
                inpatient.setWardNumber(1);
                inpatient.setBedNumber(bedChoice);

                System.out.println("Success: Bed B" + String.format("%02d", bedChoice) + " allocated to Inpatient " + patient.getFirstName());
            }
        }

        // METHOD: Release a bed during discharge
        public void releaseBed() {
            System.out.print("Enter the bed number to release (1-20): ");
            int bedChoice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            if (bedChoice < 1 || bedChoice > 20) {
                System.out.println("Invalid bed selection.");
                return;
            }

            int row = (bedChoice - 1) / 5;
            int col = (bedChoice - 1) % 5;

            if (ward[row][col] == null) {
                System.out.println("This bed is already empty.");
            } else {
                // Downcast to clear tracking numbers inside the patient object before clearing the bed
                if (ward[row][col] instanceof Inpatient) {
                    Inpatient inpatient = (Inpatient) ward[row][col];
                    inpatient.setWardNumber(0); // Reset tracking values
                    inpatient.setBedNumber(0);
                }

                System.out.println("Success: Bed released. Patient " + ward[row][col].getFirstName() + " discharged.");
                ward[row][col] = null; // Free up the grid space
            }
        }

        public void deletePatientByNumber() {
            // 1. Check if the list has any records to delete
            if (patientList.isEmpty()) {
                System.out.println("No patient records available to delete.");
                return;
            }

            System.out.println("Enter the Patient Number you want to REMOVE:");
            int deleteNumber = scanner.nextInt();
            scanner.nextLine(); // Clear the newline buffer

            // 2. Convert the 1-based display number to a 0-based index
            int targetIndex = deleteNumber - 1;

            // 3. Validate if the number exists before removing
            if (targetIndex >= 0 && targetIndex < patientList.size()) {
                // Fetch the reference to the patient object being deleted
                Patient patientToBeDeleted = patientList.get(targetIndex);
                String removedName = patientToBeDeleted.getFirstName() + " " + patientToBeDeleted.getLastName();

                // AUTO-RELEASE BED LOGIC: Scan the 2D ward array for this specific object reference
                boolean bedWasReleased = false;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 5; c++) {
                        // Check if the bed contains the exact patient we are deleting
                        if (ward[r][c] == patientToBeDeleted) {
                            ward[r][c] = null; // Clear the bed allocation
                            System.out.println("Notice: Bed " + getBedLabel(r, c) + " has been automatically released.");
                            bedWasReleased = true;
                            break; // Break the inner loop since a patient can only occupy one bed
                        }
                    }
                    if (bedWasReleased) break; // Break outer loop if bed found
                }

                // Remove the item from the ArrayList
                patientList.remove(targetIndex);
                System.out.println("Success: Patient #" + deleteNumber + " (" + removedName + ") has been deleted.");
            } else {
                System.out.println("Error: Patient #" + deleteNumber + " does not exist.");
            }
        }

        public void bedMenu() {
            boolean inBedMenu = true;

            while (inBedMenu) {
                System.out.println("\n========= BED MANAGEMENT MENU =========");
                System.out.println("1. Display Complete Ward Layout");
                System.out.println("2. Display Only Available Beds");
                System.out.println("3. Display Only Occupied Beds");
                System.out.println("4. Allocate Bed to Inpatient");
                System.out.println("5. Release Bed (Discharge Patient)");
                System.out.println("6. Back to Main Menu");
                System.out.println("=======================================");
                System.out.print("Please select an option (1-6): ");

                int bedChoice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline buffer

                switch (bedChoice) {
                    case 1:
                        displayWardLayout();
                        break;
                    case 2:
                        displayAvailableBeds();
                        break;
                    case 3:
                        displayOccupiedBeds();
                        break;
                    case 4:
                        allocateBed();
                        break;
                    case 5:
                        releaseBed();
                        break;
                    case 6:
                        inBedMenu = false; // Exits loop, returning control to main menu
                        System.out.println("Returning to Main Menu...");
                        break;
                    default:
                        System.out.println("Invalid option! Please enter a number between 1 and 6.");
                        break;






                }
            }
        }
    }