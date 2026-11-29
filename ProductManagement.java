import java.sql.*;
import java.util.*;

public class ProductManagement {

    public static void main(String[] args) {

        ArrayList<Product3> productList = new ArrayList<>();

        HashMap<Integer, Double> priceMap = new HashMap<>();

        String url = "jdbc:mysql://localhost:3306/shopping_db";
        String username = "root";
        String password = "root";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            String selectQuery = "SELECT * FROM products";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            while (rs.next()) {

                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock_quantity");

                Product3 p = new Product3(id, name, price, stock);

                productList.add(p);

                priceMap.put(id, price);
            }

            System.out.println("\n--- All Products ---");

            System.out.println("ID\tName\t\tPrice\tStock");

            for (Product3 p : productList) {
                p.display();
            }

            int searchId = 102;

            System.out.println("\n--- Search Product Price ---");

            if (priceMap.containsKey(searchId)) {

                System.out.println(
                    "Product ID: " + searchId
                );

                System.out.println(
                    "Product Price: ₹" + priceMap.get(searchId)
                );

            } else {
                System.out.println("Product Not Found");
            }

            System.out.println("\n--- Products Above ₹5000 ---");

            for (Product3 p : productList) {

                if (p.getPrice() > 5000) {
                    p.display();
                }
            }

            int updateId = 103;
            double newPrice = 4500;

            String updateQuery =
                "UPDATE products SET price = ? WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(updateQuery);

            ps.setDouble(1, newPrice);
            ps.setInt(2, updateId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("\nProduct Price Updated Successfully!");

                for (Product3 p : productList) {

                    if (p.getProductId() == updateId) {

                        p.setPrice(newPrice);
                        break;
                    }
                }

                priceMap.put(updateId, newPrice);

            } else {
                System.out.println("Product ID Not Found");
            }

            System.out.println("\n--- Final Product List ---");

            System.out.println("ID\tName\t\tPrice\tStock");

            for (Product3 p : productList) {
                p.display();
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}