public class Main6 {

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAO();

        Patient p1 = new Patient(
            101, "Rahul", 25, "Fever", "Dr. Kumar", 500
        );

        Patient p2 = new Patient(
            102, "Priya", 30, "Diabetes", "Dr. Sharma", 800
        );

        Patient p3 = new Patient(
            103, "Arjun", 40, "Blood Pressure", "Dr. Reddy", 700
        );

        dao.registerPatient(p1);
        dao.registerPatient(p2);
        dao.registerPatient(p3);

        p1.displayDetails();

        Doctor d1 = new Doctor(
            201, "Dr. Kumar", 45, "General Physician"
        );

        d1.displayDetails();

        dao.displayAllPatients();

        dao.searchPatient(101);

        dao.updateDoctor(101, "Dr. Ramesh");

        System.out.println("\nAfter Doctor Assignment:");

        dao.searchPatient(101);

        dao.deletePatient(103);

        System.out.println("\nFinal Patient List:");

        dao.displayAllPatients();
    }
}