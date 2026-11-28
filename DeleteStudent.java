import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class DeleteStudent {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/College";

        String username = "root";

        String password = "root";
        try {

            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("CONNECTED!!!!");

            Statement st = con.createStatement();

            System.out.println("all students records ");

            ResultSet rs = st.executeQuery("Select * from student2");

            while(rs.next())
            {

             System.out.println(rs.getInt("student_id") + " " + rs.getString("student_name") + " " + rs.getString("department") + " " + rs.getInt("age"));

            }

            System.out.println("Accept Student ID : ");
            int id=sc.nextInt();

            String sql = "delete from student2 where student_id = ?";

            PreparedStatement ps =con.prepareStatement(sql);

            ps.setInt(1, id);

            int count =ps.executeUpdate();

            if (count > 0) {
                System.out.println("Students records is deleted ");
                
            } else {
                System.out.println("No records deleted");
            }

            System.out.println("Remaining Students  : ");

            rs = st.executeQuery("select * from student2");

            while(rs.next())
            {

                System.out.println(rs.getInt("student_id")+ " " + rs.getString("student_name") + " " + rs.getString("department") + " " + rs.getInt("age"));

            }
        } catch (Exception e) 
        {
            System.out.println("ERROR!!!!!");
        }
    }
}
