import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    public void registerPatient(Patient p) {

        String query = "INSERT INTO patients2 VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient registered successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayAllPatients() {

        String query = "SELECT * FROM patients2";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- All Patient Details -----");

            while (rs.next()) {

                System.out.println("Patient ID: " +
                    rs.getInt("patientId"));

                System.out.println("Patient Name: " +
                    rs.getString("patientName"));

                System.out.println("Age: " +
                    rs.getInt("age"));

                System.out.println("Disease: " +
                    rs.getString("disease"));

                System.out.println("Doctor Name: " +
                    rs.getString("doctorName"));

                System.out.println("Consultation Fee: " +
                    rs.getDouble("consultationFee"));

            }


        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void searchPatient(int patientId) {

        String query = "SELECT * FROM patients2 WHERE patientId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Patient Found -----");

                System.out.println("Patient ID: " +
                    rs.getInt("patientId"));

                System.out.println("Patient Name: " +
                    rs.getString("patientName"));

                System.out.println("Age: " +
                    rs.getInt("age"));

                System.out.println("Disease: " +
                    rs.getString("disease"));

                System.out.println("Doctor Name: " +
                    rs.getString("doctorName"));

                System.out.println("Consultation Fee: " +
                    rs.getDouble("consultationFee"));

            } else {

                System.out.println("Patient not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void updateDoctor(int patientId, String doctorName) {

        String query = "UPDATE patients2 SET doctorName = ? WHERE patientId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, doctorName);
            ps.setInt(2, patientId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Doctor assigned successfully!");

            } else {

                System.out.println("Patient not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deletePatient(int patientId) {

        String query = "DELETE FROM patients2 WHERE patientId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Patient deleted successfully!");

            } else {

                System.out.println("Patient not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}