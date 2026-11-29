
import java.sql.*;
import java.util.Scanner;

public class Customer {

    private int customerId;
    private String customerName;
    private String email;
    private String phone;

    public Customer(int customerId, String customerName, String email, String phone) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phone = phone;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");

            int choice;

            do {
                System.out.println("\n1.Display Employees");
                System.out.println("2.Update Salary");
                System.out.println("3.Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                case 1:
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM employees");

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                            System.out.println("ID: " + rs.getInt(1));
                            System.out.println("Name: " + rs.getString(2));
                            System.out.println("Department: " + rs.getString(3));
                            System.out.println("Salary: " + rs.getDouble(4));
                    }
                        break;

                    case 2:
                        PreparedStatement ps2 = con.prepareStatement(
                            "UPDATE employees SET salary=? WHERE emp_id=?");

                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        double salary = sc.nextDouble();

                        ps2.setDouble(1, salary);
                        ps2.setInt(2, id);

                        int rows = ps2.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Salary Updated Successfully!");

                            PreparedStatement ps3 = con.prepareStatement(
                                "SELECT * FROM employees WHERE emp_id=?");

                            ps3.setInt(1, id);

                            ResultSet rs2 = ps3.executeQuery();

                            while (rs2.next()) {
                                System.out.println("Employee ID: " + rs2.getInt(1));
                                System.out.println("Name: " + rs2.getString(2));
                                System.out.println("Department: " + rs2.getString(3));
                                System.out.println("Updated Salary: " + rs2.getDouble(4));
                            }
                        }
                        else {
                            System.out.println("Employee ID Not Found!");
                        }
                        break;

                    case 3:
                        System.out.println("Program Exited!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 3);

        } catch (Exception e) {
            System.out.println("ERROR!!!!!!");
        }
    }
}
