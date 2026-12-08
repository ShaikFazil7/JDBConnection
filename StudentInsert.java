
import java.sql.*;
import java.util.Scanner;

public class StudentInsert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root", "root");

            String query = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            for (int i = 1; i <= 5; i++) {
                System.out.println("\nEnter Student " + i + " Details");

                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter email: ");
                String email = sc.nextLine();

                System.out.print("Enter department: ");
                String dept = sc.nextLine();

                System.out.print("Enter marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, dept);
                ps.setDouble(4, marks);

                int result = ps.executeUpdate();

                if (result > 0)
                    System.out.println("Student inserted successfully");
                else
                    System.out.println("Insertion failed");
            }

            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
