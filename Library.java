import java.sql.*;
import java.util.Scanner;
public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/library";
        String username = "root";
        String password = "root";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");

            int choice;

            do {
                System.out.println("\n1.Add Book");
                System.out.println("2.Display All Books");
                System.out.println("3.Search  Book ID");
                System.out.println("4.Search  Author");
                System.out.println("5.Search  Category");
                System.out.println("6.Update Available Copies");
                System.out.println("7.Books with Zero Copies");
                System.out.println("8.Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                String query = "";

                switch (choice) {

                    case 1:
                        query = "INSERT INTO books VALUES(?,?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(query);

                        System.out.print("Enter Book ID: ");
                        ps.setInt(1, sc.nextInt());
                        sc.nextLine();

                        System.out.print("Enter Book Name: ");
                        ps.setString(2, sc.nextLine());

                        System.out.print("Enter Author: ");
                        ps.setString(3, sc.nextLine());

                        System.out.print("Enter Category: ");
                        ps.setString(4, sc.nextLine());

                        System.out.print("Enter Available Copies: ");
                        ps.setInt(5, sc.nextInt());

                        ps.executeUpdate();
                        System.out.println("Book Added Successfully!");
                        ps.close();
                        break;
                    case 2:
                        query = "SELECT * FROM books";
                        break;
                    case 3:
                        query = "SELECT * FROM books WHERE book_id=?";
                        break;
                    case 4:
                        query = "SELECT * FROM books WHERE author=?";
                        break;
                    case 5:
                        query = "SELECT * FROM books WHERE category=?";
                        break;
                    case 6:
                        query = "UPDATE books SET available_copies=? WHERE book_id=?";
                        PreparedStatement ps2 = con.prepareStatement(query);
                        System.out.print("Enter New Available Copies: ");
                        ps2.setInt(1, sc.nextInt());
                        System.out.print("Enter Book ID: ");
                        ps2.setInt(2, sc.nextInt());
                        int rows = ps2.executeUpdate();
                        System.out.println(rows > 0 ? " Copies Updated Successfully!" : "Book Not Found!");
                        break;
                    case 7:
                        query = "SELECT * FROM books WHERE available_copies=0";
                        break;
                    case 8:
                        System.out.println("Program Exited!");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }
                if (choice >= 2 && choice <= 5 || choice == 7) {
                    PreparedStatement ps3 = con.prepareStatement(query);
                    if (choice == 3) {
                        System.out.print("Enter Book ID: ");
                        ps3.setInt(1, sc.nextInt());
                    }
                    else if (choice == 4 || choice == 5) {
                        System.out.print("Enter Author/Category: ");
                        ps3.setString(1, sc.nextLine());
                    }
                    ResultSet rs = ps3.executeQuery();
                    boolean found = false;
                    while (rs.next()) {
                        found = true;
                        System.out.println("Book ID: " + rs.getInt(1));
                        System.out.println("Book Name: " + rs.getString(2));
                        System.out.println("Author: " + rs.getString(3));
                        System.out.println("Category: " + rs.getString(4));
                        System.out.println("Available Copies: " + rs.getInt(5));
                    }
                    if (!found)
                        System.out.println("No Books Found!");
                }
            } while (choice != 8);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
