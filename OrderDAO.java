import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderDAO {

    public void insertCustomer(Customer c) {

        String query =
            "INSERT INTO customers2 VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getPhone());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Customer added successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void insertProduct(Product p) {

        String query =
            "INSERT INTO products2 VALUES (?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setDouble(3, p.getPrice());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product added successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void createOrder(Order o) {

        String query =
            "INSERT INTO orders2 VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, o.getOrderId());

            ps.setInt(2,
                o.getCustomer().getCustomerId());

            ps.setInt(3,
                o.getProduct().getProductId());

            ps.setInt(4, o.getQuantity());

            ps.setDouble(5, o.getTotalAmount());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Order created successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayOrders() {

        String query =
            "SELECT o.orderId, c.customerName, " +
            "p.productName, o.quantity, o.totalAmount " +
            "FROM orders2 o " +
            "INNER JOIN customers2 c " +
            "ON o.customerId = c.customerId " +
            "INNER JOIN products2 p " +
            "ON o.productId = p.productId";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- All Order Details -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Order ID: " +
                    rs.getInt("orderId"));

                System.out.println("Customer Name: " +
                    rs.getString("customerName"));

                System.out.println("Product Name: " +
                    rs.getString("productName"));

                System.out.println("Quantity: " +
                    rs.getInt("quantity"));

                System.out.println("Total Amount: " +
                    rs.getDouble("totalAmount"));

            }

            if (!found) {
                System.out.println("No orders found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void searchOrder(int orderId) {

        String query =
            "SELECT o.orderId, c.customerName, " +
            "p.productName, o.quantity, o.totalAmount " +
            "FROM orders2 o " +
            "INNER JOIN customers2 c " +
            "ON o.customerId = c.customerId " +
            "INNER JOIN products2 p " +
            "ON o.productId = p.productId " +
            "WHERE o.orderId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Order Found -----");

                System.out.println("Order ID: " +
                    rs.getInt("orderId"));

                System.out.println("Customer Name: " +
                    rs.getString("customerName"));

                System.out.println("Product Name: " +
                    rs.getString("productName"));

                System.out.println("Quantity: " +
                    rs.getInt("quantity"));

                System.out.println("Total Amount: " +
                    rs.getDouble("totalAmount"));

            } else {

                System.out.println("Order not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}