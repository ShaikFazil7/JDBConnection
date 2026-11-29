package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Student;
import model.StudentMarks;

public class StudentDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/ecommerce";
        return DriverManager.getConnection(url, "root", "root");
    }

    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age")
                ));
            }
        } catch (SQLException | NullPointerException e) {
            e.printStackTrace();
        }
        return students;
    }

    public ArrayList<StudentMarks> getAllMarks() {
        ArrayList<StudentMarks> marks = new ArrayList<>();
        String sql = "SELECT * FROM marks";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                marks.add(new StudentMarks(
                    rs.getInt("mark_id"),
                    rs.getInt("student_id"),
                    rs.getString("subject"),
                    rs.getInt("marks")
                ));
            }
        } catch (SQLException | NullPointerException e) {
            e.printStackTrace();
        }
        return marks;
    }

    public boolean addStudent(Student s) {
        String sql = "INSERT INTO students "
                   + "(student_name, department, age) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getDepartment());
            ps.setInt(3, s.getAge());
            return ps.executeUpdate() > 0;
        } catch (SQLException | NullPointerException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateMarks(int markId, int newMarks) {
        String sql = "UPDATE marks SET marks = ? WHERE mark_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, newMarks);
            ps.setInt(2, markId);
            return ps.executeUpdate() > 0;
        } catch (SQLException | NullPointerException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException | NullPointerException e) {
            e.printStackTrace();
        }
        return false;
    }
}
