import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Employee2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college_management";

        String username = "root";

        String password = "root";
        try {
            
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connected Successfully !");
           
            String query = "insert into employees1 values (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter your Employee ID : ");
            int employee_id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Your Employee name : ");
            String employee_name=sc.nextLine();

            System.out.println("Enter your designation : ");
            String designation = sc.nextLine();

            System.out.println("Enter your Salary : ");
            int salary =sc.nextInt();
            sc.nextLine();

            System.out.println("Enter your department : ");
            String department = sc.nextLine();

            System.out.println("INSERTES !!!!! ");

            ps.setInt(1, employee_id);
            ps.setString(2, employee_name);
            ps.setString(3, designation);
            ps.setInt(4, salary);
            ps.setString(5, department);

            ps.executeUpdate();
        }
         catch (Exception e)
        {
            System.out.println(" ERROR !!!!!! ");

        }
    }
}
