public class Doctor extends Person {

    private String specialization;

    public Doctor(int doctorId, String doctorName,
                  int age, String specialization) {

        super(doctorId, doctorName, age);

        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- Doctor Details -----");

        super.displayDetails();

        System.out.println("Specialization: " + specialization);
    }
}