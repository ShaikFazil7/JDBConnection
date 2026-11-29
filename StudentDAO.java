import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public void insertStudent(Student s) {

        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getCity());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student inserted successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayStudents() {

        String query = "SELECT * FROM students";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("Student Details");

            while (rs.next()) {

                System.out.println("Student ID: " + rs.getInt("studentId"));

                System.out.println("Student Name: " + rs.getString("studentName"));

                System.out.println("Age: " + rs.getInt("age"));

                System.out.println("Department: " + rs.getString("department"));

                System.out.println("Email: " + rs.getString("city"));
            }

        } catch (Exception e) {
            System.out.println("ERROR!!!!");
        }
    }
}