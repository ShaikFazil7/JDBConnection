
import java.sql.*;
import java.util.Scanner;

public class Orders {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/shopping";
        String username = "root", password = "root";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");
            int choice;
            do {
                System.out.println("\n1.Insert  2.Display  3.Search ID");
                System.out.println("4.Search Customer  5.Update Status");
                System.out.println("6.Pending Orders  7.Delete Cancelled  8.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                String query = "";
                switch (choice) {
                    case 1:
                        PreparedStatement ps = con.prepareStatement("INSERT INTO orders VALUES(?,?,?,?,?,?)");
                        System.out.print("Order ID: ");
                        ps.setInt(1, sc.nextInt());
                        sc.nextLine();
                        System.out.print("Customer Name: ");
                        ps.setString(2, sc.nextLine());
                        System.out.print("Product Name: ");
                        ps.setString(3, sc.nextLine());
                        System.out.print("Quantity: ");
                        ps.setInt(4, sc.nextInt());
                        System.out.print("Total Amount: ");
                        ps.setDouble(5, sc.nextDouble());
                        sc.nextLine();
                        System.out.print("Order Status: ");
                        ps.setString(6, sc.nextLine());
                        ps.executeUpdate();
                        System.out.println("Order Inserted!");
                        ps.close();
                        break;
                    case 2: query = "SELECT * FROM orders"; break;
                    case 3: query = "SELECT * FROM orders WHERE order_id=?"; break;
                    case 4: query = "SELECT * FROM orders WHERE customer_name=?"; break;
                    case 5:
                        query = "UPDATE orders SET order_status=? WHERE order_id=?";
                        PreparedStatement ps2 = con.prepareStatement(query);
                        System.out.print("New Status: ");
                        ps2.setString(1, sc.nextLine());
                        System.out.print("Order ID: ");
                        ps2.setInt(2, sc.nextInt());
                        System.out.println(ps2.executeUpdate() > 0 ? "Status Updated!" : "Order Not Found!");
                        break;
                    case 6:
                        query = "SELECT * FROM orders WHERE order_status='Pending'";
                        break;
                    case 7:
                        query = "DELETE FROM orders WHERE order_id=? AND order_status='Cancelled'";
                        PreparedStatement ps3 = con.prepareStatement(query);
                        System.out.print("Order ID: ");
                        ps3.setInt(1, sc.nextInt());
                        System.out.println(ps3.executeUpdate() > 0 ?
                            "Order Deleted!" : "Cancelled Order Not Found!");
                        ps3.close();
                        break;
                    case 8: System.out.println("Exited!"); break;
                    default: System.out.println("Invalid Choice!");
                }
                if (choice >= 2 && choice <= 4 || choice == 6) {
                    PreparedStatement ps4 = con.prepareStatement(query);
                    if (choice == 3) {
                        System.out.print("Order ID: ");
                        ps4.setInt(1, sc.nextInt());
                    }
                    else if (choice == 4) {
                        System.out.print("Customer Name: ");
                        ps4.setString(1, sc.nextLine());
                    }
                    ResultSet rs = ps4.executeQuery();
                    boolean found = false;
                    while (rs.next()) {
                        found = true;
                        System.out.println(rs.getInt(1) + " " +
                            rs.getString(2) + " " + rs.getString(3) + " " +
                            rs.getInt(4) + " " + rs.getDouble(5) + " " +
                            rs.getString(6));
                    }
                    if (!found) System.out.println("No Orders Found!");
                }
            } while (choice != 8);
            con.close();
            sc.close();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
