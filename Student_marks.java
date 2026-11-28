
import java.sql.*;
import java.util.Scanner;

public class Student_marks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_management";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");

            int choice;

            do {
                System.out.println("\n1.Insert Marks");
                System.out.println("2.Display All Marks");
                System.out.println("3.Search by Student ID");
                System.out.println("4.Marks Above 80");
                System.out.println("5.Failed Students");
                System.out.println("6.Update Marks");
                System.out.println("7.Highest Marks");
                System.out.println("8.Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                String query = "";

                switch (choice) {

                    case 1:
                        query = "INSERT INTO student_marks VALUES(?,?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(query);

                        System.out.print("Enter Mark ID: ");
                        ps.setInt(1, sc.nextInt());

                        System.out.print("Enter Student ID: ");
                        ps.setInt(2, sc.nextInt());
                        sc.nextLine();

                        System.out.print("Enter Subject: ");
                        ps.setString(3, sc.nextLine());

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        ps.setInt(4, marks);
                        ps.setString(5, marks >= 35 ? "Pass" : "Fail");

                        ps.executeUpdate();
                        System.out.println("Marks Inserted Successfully!");
                        ps.close();
                        break;

                    case 2:
                        query = "SELECT * FROM student_marks";
                        break;

                    case 3:
                        query = "SELECT * FROM student_marks WHERE student_id=?";
                        break;

                    case 4:
                        query = "SELECT * FROM student_marks WHERE marks>80";
                        break;

                    case 5:
                        query = "SELECT * FROM student_marks WHERE marks<35";
                        break;

                    case 6:
                        query = "UPDATE student_marks SET marks=?, result=? WHERE student_id=?";

                        PreparedStatement ps2 = con.prepareStatement(query);

                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();

                        ps2.setInt(1, newMarks);
                        ps2.setString(2, newMarks >= 35 ? "Pass" : "Fail");
                        ps2.setInt(3, id);

                        int rows = ps2.executeUpdate();

                        System.out.println(rows > 0 ?
                            "Marks Updated Successfully!" : "Student Not Found!");

                        ps2.close();
                        break;

                    case 7:
                        query = "SELECT MAX(marks) FROM student_marks";
                        break;

                    case 8:
                        System.out.println("Program Exited!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

                if (choice == 2 || choice == 3 ||
                    choice == 4 || choice == 5 || choice == 7) {

                    PreparedStatement ps3 = con.prepareStatement(query);

                    if (choice == 3) {
                        System.out.print("Enter Student ID: ");
                        ps3.setInt(1, sc.nextInt());
                    }

                    ResultSet rs = ps3.executeQuery();

                    if (choice == 7) {
                        rs.next();
                        System.out.println("Highest Marks: " + rs.getInt(1));
                    } else {
                        boolean found = false;

                        while (rs.next()) {
                            found = true;

                            System.out.println("Mark ID: " + rs.getInt(1));
                            System.out.println("Student ID: " + rs.getInt(2));
                            System.out.println("Subject: " + rs.getString(3));
                            System.out.println("Marks: " + rs.getInt(4));
                            System.out.println("Result: " + rs.getString(5));
                            System.out.println("-------------------");
                        }

                        if (!found)
                            System.out.println("No Records Found!");
                    }

                }

            } while (choice != 8);

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
