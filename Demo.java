
import java.sql.*;

public class Demo {
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/stud_db";

        String username= "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connected !!!");

            String query="select * from students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);
            while(rs.next())
            {
                int id =rs.getInt("Id");
                String name =rs.getString("name");

                System.out.println(id);
                System.out.println(name);
            }

        } 
        catch (Exception e) {
            System.out.println("Errorr!!!");
        }
    }
}
