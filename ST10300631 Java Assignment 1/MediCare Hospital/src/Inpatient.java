public class Inpatient extends Patient {
    private int wardNumber;
    private int bedNumber;

    // Constructor using super() to initialize inherited fields
    public Inpatient(String firstName, String lastName, int age, String gender, String medicalCondition, int wardNumber, int bedNumber) {
        super(firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    // Getters and Setters for extra fields
    public int getWardNumber() { return wardNumber; }
    public int getBedNumber() { return bedNumber; }

    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }

    public void setBedNumber(int bedNumber) {
        this.bedNumber = bedNumber;
    }

    // Override the display method to include ward and bed info
    @Override
    public void displayDetails() {
        super.displayDetails(); // Prints the common information first
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Bed Number: " + bedNumber);
    }
}

