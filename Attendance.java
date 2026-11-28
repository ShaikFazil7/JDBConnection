import java.sql.*;
import java.util.*;
public class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/College";
        try {
            Connection con = DriverManager.getConnection(
                url, "root", "root");
            System.out.println("CONNECTED!!!!");
            String sql = "INSERT INTO attendance VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.println("Enter Attendance ID:");
            int aid = sc.nextInt();

            System.out.println("Enter Student ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Student Name:");
            String name = sc.nextLine();
            System.out.println("Enter Total Classes:");
            int total = sc.nextInt();

            System.out.println("Enter Attended Classes:");
            int attended = sc.nextInt();

            double percentage = (attended * 100.0) / total;

            ps.setInt(1, aid);
            ps.setInt(2, id);
            ps.setString(3, name);
            ps.setInt(4, total);
            ps.setInt(5, attended);
            ps.setDouble(6, percentage);
            ps.executeUpdate();

            System.out.println("Attendance Inserted Successfully!");

            Statement st = con.createStatement();
            ResultSet rs;

            System.out.println("\nAll Attendance Records:");
            rs = st.executeQuery("SELECT * FROM attendance");
            while(rs.next())
                System.out.println(rs.getInt(2) + " " +
                    rs.getString(3) + " " + rs.getDouble(6));
            System.out.println("\nEnter Student ID to Search:");
            int sid = sc.nextInt();
            PreparedStatement search = con.prepareStatement(
                "SELECT * FROM attendance WHERE student_id=?");
            search.setInt(1, sid);
            rs = search.executeQuery();
            if(rs.next())
                System.out.println(rs.getString(3) + " " +
                    rs.getDouble(6) + "%");
            else
                System.out.println("Student Not Found!");

            System.out.println("\nEnter Student ID to Update:");
            int uid = sc.nextInt();
            PreparedStatement update = con.prepareStatement("UPDATE attendance SET total_classes=total_classes+1, " +"attended_classes=attended_classes+1, " +"attendance_percentage=(attended_classes+1)*100.0/" +"(total_classes+1) WHERE student_id=?");
            update.setInt(1, uid);
            if(update.executeUpdate() > 0)
                System.out.println("Attendance Updated!");
            else
                System.out.println("Student Not Found!");
            System.out.println("\nAttendance Below 75%:");
            rs = st.executeQuery(
                "SELECT * FROM attendance WHERE attendance_percentage<75");
            while(rs.next())
                System.out.println(rs.getString(3) + " " + rs.getDouble(6));
            System.out.println("\nAttendance Above 90%:");
            rs = st.executeQuery(
                "SELECT * FROM attendance WHERE attendance_percentage>90");

            while(rs.next())
                System.out.println(rs.getString(3) + " " + rs.getDouble(6));
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}
