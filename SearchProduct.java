
import java.sql.*;
import java.util.*;

public class SearchProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/Shopping";

        try {
            Connection con = DriverManager.getConnection(
                url, "root", "root");

            System.out.println("CONNECTED!!!!");

            System.out.println("Enter Minimum Price:");
            double min = sc.nextDouble();

            System.out.println("Enter Maximum Price:");
            double max = sc.nextDouble();

            String sql = "SELECT * FROM product WHERE price BETWEEN ? AND ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, min);
            ps.setDouble(2, max);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\nProducts Within Your Budget:");

            while(rs.next()) {
                found = true;
                System.out.println(
                    rs.getString("product_name") + " " +
                    rs.getDouble("price"));
            }

            if(!found)
                System.out.println("No Products Available!");

            rs.close();
            ps.close();
            con.close();
            sc.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
