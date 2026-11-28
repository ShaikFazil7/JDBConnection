
import java.sql.*;
import java.util.*;

public class ElectricityBills {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/Electricity";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("CONNECTED!!!!");
            String sql = "INSERT INTO electricity_bills VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            System.out.println("Enter Bill ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Customer Name:");
            String name = sc.nextLine();
            System.out.println("Enter Units:");
            int units = sc.nextInt();
            System.out.println("Enter Amount:");
            double amount = sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter Payment Status:");
            String status = sc.nextLine();
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, units);
            ps.setDouble(4, amount);
            ps.setString(5, status);
            ps.executeUpdate();

            System.out.println("Bill Inserted Successfully!");

            Statement st = con.createStatement();
            ResultSet rs;
            System.out.println("\nAll Electricity Bills:");
            rs = st.executeQuery("SELECT * FROM electricity_bills");
            while(rs.next())
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+ rs.getInt(3)+" "+rs.getDouble(4)+" "+rs.getString(5));
            System.out.println("\nEnter Bill ID to Search:");
            int sid = sc.nextInt();

            PreparedStatement search = con.prepareStatement( "SELECT * FROM electricity_bills WHERE bill_id=?");
            search.setInt(1, sid);
            rs = search.executeQuery();
            if(rs.next())
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                rs.getInt(3)+" "+rs.getDouble(4)+" "+rs.getString(5));
            else
                System.out.println("Bill Not Found!");
            System.out.println("\nUnpaid Bills:");
            rs = st.executeQuery("SELECT * FROM electricity_bills WHERE payment_status='Unpaid'");
            while(rs.next())
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+ rs.getDouble(4));
            System.out.println("\nCustomers Consuming More Than 200 Units:");
            rs = st.executeQuery("SELECT * FROM electricity_bills WHERE units_consumed>200");
            while(rs.next())
                System.out.println(rs.getString(2)+" "+rs.getInt(3));

            System.out.println("\nEnter Bill ID to Update:");
            int uid = sc.nextInt();
            PreparedStatement update = con.prepareStatement("UPDATE electricity_bills SET payment_status='Paid' WHERE bill_id=?");
            update.setInt(1, uid);
            if(update.executeUpdate()>0)
                System.out.println("Payment Updated Successfully!");
            else
                System.out.println("Bill Not Found!");
            rs = st.executeQuery(
                "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status='Unpaid'");
            if(rs.next())
                System.out.println("Total Unpaid Amount: "+rs.getDouble("total"));
        }
        catch(Exception e) {
            System.out.println("Error!!!!");
        }
    }
}
