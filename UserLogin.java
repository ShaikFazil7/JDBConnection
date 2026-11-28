
import java.sql.*;
import java.util.*;

public class UserLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/LoginDB";

        try {
            Connection con = DriverManager.getConnection(
                url, "root", "root");

            System.out.println("CONNECTED!!!!");

            System.out.println("Enter User ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Username:");
            String name = sc.nextLine();

            System.out.println("Enter Password:");
            String pass = sc.nextLine();

            System.out.println("Enter Email:");
            String email = sc.nextLine();

            String sql = "INSERT INTO users VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, pass);
            ps.setString(4, email);

            ps.executeUpdate();
            System.out.println("Registration Successful!");

            System.out.println("\nEnter Login Username:");
            String uname = sc.nextLine();

            System.out.println("Enter Login Password:");
            String password = sc.nextLine();

            String query = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps2 = con.prepareStatement(query);
            ps2.setString(1, uname);
            ps2.setString(2, password);

            ResultSet rs = ps2.executeQuery();

            if(rs.next())
                System.out.println("Login Successful!");
            else
                System.out.println("Invalid Credentials!");

        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
