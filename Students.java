import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Students {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        String url = "jdbc:mysql://localhost:3306/College";

        String username = "root";

        String password = "root";

       try {
           
         Connection con = DriverManager.getConnection(url,username,password);
         System.out.println("Connected Successfully !");

         String query = "Insert into students1 values(?,?,?,?,?)";

         PreparedStatement ps = con.prepareStatement(query);

             
         System.out.println("Enter student ID :");
         int student_id = sc.nextInt();
         sc.nextLine();

         System.out.println("Enter student Name : ");
         String student_name = sc.nextLine();

         System.out.println("Enter your age :");
         int age =  sc.nextInt();
         sc.nextLine();

         System.out.println("Enter your department : ");
         String department = sc.nextLine();

         System.out.println("Enter your EMAIL : ");
         String email = sc.nextLine();

         System.out.println("Inserted Successfully !!!");

         ps.setInt(1, student_id);
         ps.setString(2, student_name);
         ps.setInt(3, age);
         ps.setString(4, department);
         ps.setString(5, email);

         ps.executeUpdate();

    
       }
        catch (Exception e) {

            System.out.println("Error !!!!!!!! ");
       }
    }
}
