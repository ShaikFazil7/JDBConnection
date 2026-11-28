
import java.sql.*;
import java.util.*;

public class SalesReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/Retail";

        try {
            Connection con = DriverManager.getConnection(
                url, "root", "root");

            System.out.println("CONNECTED!!!!");
            Statement st = con.createStatement();
            ResultSet rs;

            System.out.println("\nAll Sales Records:");
            rs = st.executeQuery("SELECT * FROM sales");

            while(rs.next())
                System.out.println(rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " +
                    rs.getDouble(4) + " " +
                    rs.getDate(5));

            rs = st.executeQuery("SELECT SUM(amount) AS total FROM sales");
            if(rs.next())
                System.out.println("\nTotal Revenue: " + rs.getDouble("total"));

            rs = st.executeQuery("SELECT AVG(amount) AS avg FROM sales");
            if(rs.next())
                System.out.println("Average Sales: " + rs.getDouble("avg"));

            rs = st.executeQuery("SELECT MAX(amount) AS high FROM sales");
            if(rs.next())
                System.out.println("Highest Sales: " + rs.getDouble("high"));

            rs = st.executeQuery("SELECT MIN(amount) AS low FROM sales");
            if(rs.next())
                System.out.println("Lowest Sales: " + rs.getDouble("low"));

            rs = st.executeQuery("SELECT COUNT(*) AS total FROM sales");
            if(rs.next())
                System.out.println("Total Transactions: " + rs.getInt("total"));

            System.out.println("\nEnter Sale Date (YYYY-MM-DD):");
            String date = sc.nextLine();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM sales WHERE sale_date=?");

            ps.setDate(1, Date.valueOf(date));
            rs = ps.executeQuery();

            boolean found = false;
            System.out.println("\nSales on Selected Date:");

            while(rs.next()) {
                found = true;
                System.out.println(rs.getInt(1) + " " +
                    rs.getString(2) + " " + rs.getDouble(4));
            }

            if(!found)
                System.out.println("No Sales Found!");

        }
        catch(Exception e) {
            System.out.println("ERROR!!!!!");
        }
    }
}
