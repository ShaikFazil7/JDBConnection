
import java.sql.*;
import java.util.*;

public class PurchaseReport {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Shopping";

        try {
            Connection con = DriverManager.getConnection(
                url, "root", "root");

            System.out.println("CONNECTED!!!!");

            Statement st = con.createStatement();
            ResultSet rs;

            System.out.println("\nCustomer Purchase Details:");

            rs = st.executeQuery(
                "SELECT c.customer_name, p.product_name, " +
                "o.quantity, o.total_amount " +
                "FROM customers c " +
                "JOIN orders o ON c.customer_id=o.customer_id " +
                "JOIN products p ON o.product_id=p.product_id");

            while(rs.next())
                System.out.println(
                    rs.getString(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " +
                    rs.getDouble(4));

            System.out.println("\nAll Customers:");

            rs = st.executeQuery(
                "SELECT c.customer_name, p.product_name " +
                "FROM customers c LEFT JOIN orders o " +
                "ON c.customer_id=o.customer_id " +
                "LEFT JOIN products p ON o.product_id=p.product_id");

            while(rs.next())
                System.out.println(rs.getString(1) + " " +
                    rs.getString(2));

            System.out.println("\nTotal Orders Per Customer:");

            rs = st.executeQuery(
                "SELECT c.customer_name, COUNT(o.order_id) AS total " +
                "FROM customers c LEFT JOIN orders o " +
                "ON c.customer_id=o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name");

            while(rs.next())
                System.out.println(rs.getString(1) + " " +
                    rs.getInt(2));

            Scanner sc = new Scanner(System.in);
            System.out.println("\nEnter Customer ID:");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "SELECT c.customer_name, p.product_name, " +
                "o.quantity, o.total_amount " +
                "FROM customers c JOIN orders o " +
                "ON c.customer_id=o.customer_id " +
                "JOIN products p ON o.product_id=p.product_id " +
                "WHERE c.customer_id=?");

            ps.setInt(1, id);
            rs = ps.executeQuery();

            boolean found = false;
            while(rs.next()) {
                found = true;
                System.out.println(rs.getString(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " + rs.getDouble(4));
            }

            if(!found)
                System.out.println("No Orders Found!");

        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
