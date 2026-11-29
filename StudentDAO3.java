package dao;

import java.sql.*;
import java.util.LinkedHashSet;

import util.DBConnection;

public class StudentDAO3 {

    public LinkedHashSet<String> getAllStudentNames() {

        LinkedHashSet<String> students =
            new LinkedHashSet<>();

        String sql =
            "SELECT student_name FROM students " +
            "ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String name =
                    rs.getString("student_name");

                students.add(name);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    public boolean addStudentName(
            String studentName, String department) {

        String sql =
            "INSERT INTO students " +
            "(student_name, department) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setString(1, studentName);
            ps.setString(2, department);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}