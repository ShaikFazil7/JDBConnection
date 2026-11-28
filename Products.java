
import java.sql.*;
import java.util.Scanner;

public class Products {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/retail";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");

            int choice;

            do {
                System.out.println("\n1.Insert Product");
                System.out.println("2.Display All Products");
                System.out.println("3.Search by ID");
                System.out.println("4.Stock Below 10");
                System.out.println("5.Total Products");
                System.out.println("6.Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO products VALUES(?,?,?,?)");

                    System.out.print("Enter ID: ");
                    ps.setInt(1, sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    ps.setString(2, sc.nextLine());

                    System.out.print("Enter Price: ");
                    ps.setDouble(3, sc.nextDouble());

                    System.out.print("Enter Stock: ");
                    ps.setInt(4, sc.nextInt());

                    ps.executeUpdate();
                    System.out.println("Product Inserted Successfully!");
                    ps.close();
                }

                else {

                    String query = "";

                    if (choice == 2)
                        query = "SELECT * FROM products";

                    else if (choice == 3)
                        query = "SELECT * FROM products WHERE product_id=?";

                    else if (choice == 4)
                        query = "SELECT * FROM products WHERE stock_quantity<10";

                    else if (choice == 5)
                        query = "SELECT COUNT(*) FROM products";

                    else if (choice == 6) {
                        System.out.println("Exited!");
                        break;
                    }

                    else {
                        System.out.println("Invalid Choice!");
                        continue;
                    }

                    PreparedStatement ps = con.prepareStatement(query);

                    if (choice == 3) {
                        System.out.print("Enter Product ID: ");
                        ps.setInt(1, sc.nextInt());
                    }

                    ResultSet rs = ps.executeQuery();

                    if (choice == 5) {
                        if (rs.next())
                            System.out.println("Total Products: " + rs.getInt(1));
                    }

                    else {
                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt(1));
                            System.out.println("Name: " + rs.getString(2));
                            System.out.println("Price: " + rs.getDouble(3));
                            System.out.println("Stock: " + rs.getInt(4));
                            System.out.println("----------------");
                        }
                    }

                    rs.close();
                    ps.close();
                }

            } while (choice != 6);

            con.close();
            sc.close();
        }

        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}