
import java.sql.*;
import java.util.*;

import model.Student;
import model.StudentMarks;
import util.DBConnection;

public class StudentDAO2 {

    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student s = new Student(rs.getInt("student_id"),rs.getString("student_name"),rs.getString("department"),rs.getInt("age"));

                students.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    public ArrayList<StudentMarks> getAllMarks() {

        ArrayList<StudentMarks> marksList =
            new ArrayList<>();

        String sql = "SELECT * FROM marks";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                StudentMarks sm = new StudentMarks(
                    rs.getInt("mark_id"),
                    rs.getInt("student_id"),
                    rs.getString("subject"),
                    rs.getInt("marks")
                );

                marksList.add(sm);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return marksList;
    }

    public boolean addStudent(Student s) {

        String sql =
            "INSERT INTO students " +
            "(student_name, department, age) " +
            "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getDepartment());
            ps.setInt(3, s.getAge());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean addMarks(StudentMarks sm) {

        String sql =
            "INSERT INTO marks " +
            "(student_id, subject, marks) " +
            "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setInt(1, sm.getStudentId());
            ps.setString(2, sm.getSubject());
            ps.setInt(3, sm.getMarks());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateMarks(int markId, int newMarks) {

        String sql =
            "UPDATE marks SET marks = ? WHERE mark_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setInt(1, newMarks);
            ps.setInt(2, markId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteStudent(int studentId) {

        String sql =
            "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}