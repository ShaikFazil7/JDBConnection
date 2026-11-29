
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class DBConnection1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/college";

        String username = "root";

        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url,username,password);
            
            System.out.println("Connected!!!!");

        } catch (Exception e) 
        {
            System.out.println("Error!!!!!");
        }
    
    }
    
}
