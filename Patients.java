import java.sql.*;
import java.util.Scanner;
public class Patients {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/hospital";
        String username = "root", password = "root";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");
            int choice;
            do {
                System.out.println("\n1.Register  2.Display All  3.Search ID");
                System.out.println("4.Search Disease  5.Update Doctor");
                System.out.println("6.Delete Patient  7.Search Doctor  8.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                String query = "";
                switch (choice) {
                    case 1:
                        PreparedStatement ps = con.prepareStatement("INSERT INTO patients VALUES(?,?,?,?,?)");
                        System.out.print("Patient ID: ");
                        ps.setInt(1, sc.nextInt());
                        sc.nextLine();
                        System.out.print("Patient Name: ");
                        ps.setString(2, sc.nextLine());
                        System.out.print("Age: ");
                        ps.setInt(3, sc.nextInt());
                        sc.nextLine();
                        System.out.print("Disease: ");
                        ps.setString(4, sc.nextLine());
                        System.out.print("Doctor Name: ");
                        ps.setString(5, sc.nextLine());
                        ps.executeUpdate();
                        System.out.println("Patient Registered!");
                        break;
                    case 2: query = "SELECT * FROM patients"; break;
                    case 3: query = "SELECT * FROM patients WHERE patient_id=?"; break;
                    case 4: query = "SELECT * FROM patients WHERE disease=?"; break;
                    case 5:
                        query = "UPDATE patients SET doctor_name=? WHERE patient_id=?";
                        PreparedStatement ps2 = con.prepareStatement(query);
                        System.out.print("New Doctor: ");
                        ps2.setString(1, sc.nextLine());
                        System.out.print("Patient ID: ");
                        ps2.setInt(2, sc.nextInt());
                        System.out.println(ps2.executeUpdate() > 0 ? "Doctor Updated!" : "Patient Not Found!");
                        break;
                    case 6:
                        PreparedStatement ps3 = con.prepareStatement("DELETE FROM patients WHERE patient_id=?");
                        System.out.print("Patient ID: ");
                        ps3.setInt(1, sc.nextInt());
                        System.out.println(ps3.executeUpdate() > 0 ? "Patient Deleted!" : "Patient Not Found!");
                        break;
                    case 7: query = "SELECT * FROM patients WHERE doctor_name=?"; break;
                    case 8: System.out.println("Exited!"); break;
                    default: System.out.println("Invalid Choice!");
                }
                if (choice >= 2 && choice <= 4 || choice == 7) {
                    PreparedStatement ps4 = con.prepareStatement(query);
                    if (choice == 3) {
                        System.out.print("Patient ID: ");
                        ps4.setInt(1, sc.nextInt());
                    } else {
                        System.out.print("Enter Disease/Doctor Name: ");
                        ps4.setString(1, sc.nextLine());
                    }
                    ResultSet rs = ps4.executeQuery();
                    boolean found = false;
                    while (rs.next()) {
                        found = true;
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4) + " " + rs.getString(5));
                    }
                    if (!found) System.out.println("No Patients Found!");
                }
            } while (choice != 8);
        } catch (Exception e) {
            System.out.println("ERROR!!!!!!");
        }
    }
}
