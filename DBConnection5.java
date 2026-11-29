import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection5 {

    public static Connection getConnection() {

        Connection con = null;

        try {

            String url = "jdbc:mysql://localhost:3306/inventory";
            String username = "root";
            String password = "root";

            con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {

           System.out.println("ERROR!!!!!");
        }

        return con;
    }
}