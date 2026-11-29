import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO implements ProductOperations {

    @Override
    public void addProduct(Product p) {

        String query = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product added successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void viewProducts() {

        String query = "SELECT * FROM products";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Product Details -----");

            while (rs.next()) {

                System.out.println("Product ID: " +
                    rs.getInt("productId"));

                System.out.println("Product Name: " +
                    rs.getString("productName"));

                System.out.println("Category: " +
                    rs.getString("category"));

                System.out.println("Price: " +
                    rs.getDouble("price"));

                System.out.println("Stock Quantity: " +
                    rs.getInt("stockQuantity"));

            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void searchProduct(int productId) {

        String query = "SELECT * FROM products WHERE productId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Product Found -----");

                System.out.println("Product ID: " +
                    rs.getInt("productId"));

                System.out.println("Product Name: " +
                    rs.getString("productName"));

                System.out.println("Category: " +
                    rs.getString("category"));

                System.out.println("Price: " +
                    rs.getDouble("price"));

                System.out.println("Stock Quantity: " +
                    rs.getInt("stockQuantity"));

            } else {

                System.out.println("Product not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void updateProduct(Product p) {

        String query = "UPDATE products SET productName = ?, category = ?, price = ?, stockQuantity = ? WHERE productId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStockQuantity());
            ps.setInt(5, p.getProductId());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void deleteProduct(int productId) {

        String query = "DELETE FROM products WHERE productId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, productId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void displayLowStockProducts() {

        String query = "SELECT * FROM products WHERE stockQuantity < 10";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Low Stock Products -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID: " +
                    rs.getInt("productId"));

                System.out.println("Product Name: " +
                    rs.getString("productName"));

                System.out.println("Category: " +
                    rs.getString("category"));

                System.out.println("Price: " +
                    rs.getDouble("price"));

                System.out.println("Stock Quantity: " +
                    rs.getInt("stockQuantity"));

            }

            if (!found) {
                System.out.println("No low-stock products found!");
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}