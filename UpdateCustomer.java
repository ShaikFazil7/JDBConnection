
import java.sql.*;
import java.util.*;

public class UpdateCustomer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/CustomerDB";

        try {
            Connection con = DriverManager.getConnection(
                url, "root", "root");

            System.out.println("CONNECTED!!!!");

            System.out.println("Enter Customer ID:");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM customer WHERE customer_id=?");

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                System.out.println("\nExisting Customer Details:");
                System.out.println("Name: " + rs.getString("customer_name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Phone: " + rs.getString("phone"));

                sc.nextLine();
                System.out.println("\nEnter New Email:");
                String email = sc.nextLine();

                System.out.println("Enter New Phone:");
                String phone = sc.nextLine();

                PreparedStatement update = con.prepareStatement(
                    "UPDATE customer SET email=?, phone=? WHERE customer_id=?");

                update.setString(1, email);
                update.setString(2, phone);
                update.setInt(3, id);

                update.executeUpdate();
                System.out.println("Customer Details Updated!");

                rs = ps.executeQuery();

                if(rs.next()) {
                    System.out.println("\nUpdated Customer Details:");
                    System.out.println("Name: " + rs.getString("customer_name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Phone: " + rs.getString("phone"));
                }

                update.close();
            }
            else {
                System.out.println("Customer ID Not Found!");
            }

        }
        catch(Exception e) {
            System.out.println("ERROR!!!!!");
        }
    }
}
