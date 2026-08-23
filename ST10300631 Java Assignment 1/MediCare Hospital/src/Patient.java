public class Patient {

    protected String FirstName;
    protected String LastName;
    protected int Age;
    protected String Gender;
    protected String MedicalCondition;
    protected PatientCategory category;

    public Patient() {
    }

    // Constructor used by all patients
    public Patient(String FirstName, String LastName, int Age, String Gender, String MedicalCondition, PatientCategory category) {
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.Age = Age;
        this.Gender = Gender;
        this.MedicalCondition = MedicalCondition;
        this.category = category;
    }

    // Getters and Setters
    public String getFirstName() {
        return FirstName;
    }

    public String getLastName() { return LastName; }
    public int getAge() { return Age; }
    public String getGender() { return Gender; }
    public String getMedicalCondition() { return MedicalCondition; }
    public PatientCategory getCategory() { return category;}

    public void setFirstName(String FirstName)
    {if(FirstName ==null || FirstName.isEmpty()){
        System.out.println("Invalid name");
        } this.FirstName = FirstName;}
    public void setLastName(String LastName) { this.LastName = LastName; }
    public void setAge(int Age) { this.Age = Age; }
    public void setGender(String Gender) { this.Gender = Gender; }
    public void setMedicalCondition(String MedicalCondition) { this.MedicalCondition = MedicalCondition; }
    public void setCategory(PatientCategory category) { this.category = category; }


    // Base display method to be overridden
    public void displayDetails() {
        System.out.println("Name: " + FirstName + " " + LastName);
        System.out.println("Age: " + Age + " | Gender: " + Gender);
        System.out.println("Condition: " + MedicalCondition);
        System.out.println("Category: " + category);
    }

    @Override
    public String toString() {
        return "PatientManagement{" +
                "FirstName='" + FirstName + '\'' +
                ", LastName='" + LastName + '\'' +
                ", Age=" + Age +
                ", Gender='" + Gender + '\'' +
                ", MedicalCondition='" + MedicalCondition + '\'' +
                ", PatientCategory='" + category + '\'' +
                '}';
    }
}
