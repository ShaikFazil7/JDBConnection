
import java.sql.*;
import java.util.Scanner;

public class Customers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/shopping";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");

            int choice;

            do {
                System.out.println("\n1.Register Customer");
                System.out.println("2.Display All Customers");
                System.out.println("3.Search by ID");
                System.out.println("4.Search by Phone");
                System.out.println("5.Search by City");
                System.out.println("6.Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO customers VALUES(?,?,?,?,?)");

                    System.out.print("Enter ID: ");
                    ps.setInt(1, sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    ps.setString(2, sc.nextLine());

                    System.out.print("Enter Email: ");
                    ps.setString(3, sc.nextLine());

                    System.out.print("Enter Phone: ");
                    ps.setString(4, sc.nextLine());

                    System.out.print("Enter City: ");
                    ps.setString(5, sc.nextLine());

                    ps.executeUpdate();

                    System.out.println("Customer Registered Successfully!");
                    ps.close();
                }

                else {

                    String query = "";

                    if (choice == 2)
                        query = "SELECT * FROM customers";

                    else if (choice == 3)
                        query = "SELECT * FROM customers WHERE customer_id=?";

                    else if (choice == 4)
                        query = "SELECT * FROM customers WHERE phone=?";

                    else if (choice == 5)
                        query = "SELECT * FROM customers WHERE city=?";

                    else if (choice == 6) {
                        System.out.println("Exited!");
                        break;
                    }

                    else {
                        System.out.println("Invalid Choice!");
                        continue;
                    }

                    PreparedStatement ps = con.prepareStatement(query);

                    if (choice == 3) {
                        System.out.print("Enter Customer ID: ");
                        ps.setInt(1, sc.nextInt());
                    }

                    else if (choice == 4) {
                        System.out.print("Enter Phone: ");
                        ps.setString(1, sc.nextLine());
                    }

                    else if (choice == 5) {
                        System.out.print("Enter City: ");
                        ps.setString(1, sc.nextLine());
                    }

                    ResultSet rs = ps.executeQuery();

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println("ID: " + rs.getInt(1));
                        System.out.println("Name: " + rs.getString(2));
                        System.out.println("Email: " + rs.getString(3));
                        System.out.println("Phone: " + rs.getString(4));
                        System.out.println("City: " + rs.getString(5));
                    }

                    if (!found) {
                        System.out.println("Customer Not Found!");
                    }

                    rs.close();
                    ps.close();
                }

            } while (choice != 6);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
