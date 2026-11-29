import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class StudentDAO1 {

    // SELECT - Retrieve all students into ArrayList
    public ArrayList<Students1> getAllStudents() {

        ArrayList<Students1> list = new ArrayList<>();

        String query = "SELECT * FROM students3";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Students1 s = new Students1(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                list.add(s);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public void insertStudent(Students1 s, ArrayList<Students1> list) {

        String query =
            "INSERT INTO students3 VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setDouble(5, s.getMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                list.add(s);

                System.out.println("Student added successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void searchStudent(int studentId, ArrayList<Students1> list) {

        boolean found = false;

        for (Students1 s : list) {

            if (s.getStudentId() == studentId) {

                System.out.println("\n----- Student Found -----");

                s.displayDetails();

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("Student not found!");
        }
    }

    public void displayDepartment(String department,
                                  ArrayList<Students1> list) {

        boolean found = false;

        System.out.println("\n----- " + department + " Department -----");

        for (Students1 s : list) {

            if (s.getDepartment().equalsIgnoreCase(department)) {

                s.displayDetails();


                found = true;
            }
        }

        if (!found) {

            System.out.println("No students found in this department!");
        }
    }

    public void updateMarks(int studentId, double marks,
                            ArrayList<Students1> list) {

        String query =
            "UPDATE students3 SET marks = ? WHERE student_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, marks);
            ps.setInt(2, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Students1 s : list) {

                    if (s.getStudentId() == studentId) {

                        s.setMarks(marks);
                        break;
                    }
                }

                System.out.println("Student marks updated successfully!");

            } else {

                System.out.println("Student ID not found in database!");
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deleteStudent(int studentId, ArrayList<Students1> list) {

        String query =
            "DELETE FROM students3 WHERE student_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                list.removeIf(s -> s.getStudentId() == studentId);

                System.out.println("Student deleted successfully!");

            } else {

                System.out.println("Student ID not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayStudents(ArrayList<Students1> list) {

        System.out.println("\n----- All Student Details -----");

        if (list.isEmpty()) {

            System.out.println("No students available!");
            return;
        }

        for (Students1 s : list) {

            s.displayDetails();

        }
    }

    public void displayTotalStudents(ArrayList<Students1> list) {
        System.out.println(
            "\nTotal Number of Students: " + list.size()
        );
    }
}