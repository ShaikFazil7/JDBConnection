import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResultDAO implements ResultOperations {

    @Override
    public void insertResult(StudentResult s) {

        String query =
            "INSERT INTO exam_results VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.getResultId());
            ps.setInt(2, s.getStudentId());
            ps.setString(3, s.getStudentName());
            ps.setString(4, s.getSubject());
            ps.setInt(5, s.getMarks());
            ps.setString(6, s.getResult());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Result inserted successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void retrieveResult(int studentId) {

        String query =
            "SELECT * FROM exam_results WHERE studentId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Student Examination Results -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Result ID: " +
                    rs.getInt("resultId"));

                System.out.println("Student ID: " +
                    rs.getInt("studentId"));

                System.out.println("Student Name: " +
                    rs.getString("studentName"));

                System.out.println("Subject: " +
                    rs.getString("subject"));

                System.out.println("Marks: " +
                    rs.getInt("marks"));

                System.out.println("Result: " +
                    rs.getString("result"));

            }

            if (!found) {
                System.out.println("Student result not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void updateMarks(int resultId, int marks) {

        String result = marks >= 40 ? "Pass" : "Fail";

        String query =
            "UPDATE exam_results SET marks = ?, result = ? " +
            "WHERE resultId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, marks);
            ps.setString(2, result);
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated successfully!");
            } else {
                System.out.println("Result ID not found!");
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayAbove80() {

        String query =
            "SELECT * FROM exam_results WHERE marks > 80";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Students Scoring Above 80 -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Student ID: " +
                    rs.getInt("studentId"));

                System.out.println("Student Name: " +
                    rs.getString("studentName"));

                System.out.println("Subject: " +
                    rs.getString("subject"));

                System.out.println("Marks: " +
                    rs.getInt("marks"));

            }

            if (!found) {
                System.out.println("No students scored above 80!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void calculateAverageMarks() {

        String query =
            "SELECT AVG(marks) AS averageMarks FROM exam_results";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nAverage Marks: " +
                    rs.getDouble("averageMarks"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayHighestMarks() {

        String query =
            "SELECT MAX(marks) AS highestMarks FROM exam_results";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nHighest Marks: " +
                    rs.getInt("highestMarks"));
            }

        } catch (Exception e) {

            System.out.println("ERROR!!!");
        }
    }
}