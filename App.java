import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);
        //url
        String url="jdbc:mysql://localhost:3306/stud_db";
        //username
        String username="root";
        //password
        String password="root";

       try {
        
         //establish connection
        Connection con = DriverManager.getConnection(url,username,password);
        System.out.println("Connected Successfully !");

        String query = "Insert into students values(?, ?, ?, ?)";

        PreparedStatement ps= con.prepareStatement(query);

       System.out.println("Enter your id : ");
       int id = sc.nextInt();
       sc.nextLine();
       System.out.println("Enter your name : ");
       String name = sc.nextLine();
       System.out.println("Enter your department : ");
       String department = sc.nextLine();
       System.out.println("Enter your age : ");
       int age = sc.nextInt();



        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, department);
        ps.setInt(4, age);

        ps.executeUpdate();
       }
        catch (Exception e) 
        {
            System.out.println("Error !!!!! ");
       }

    }
    
}