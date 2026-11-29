import java.sql.*;
import java.util.*;

public class OrderManagement {

    public static void main(String[] args) {

        LinkedHashMap<Integer, Order2> orderMap =
            new LinkedHashMap<>();

        LinkedList<Order2> pendingOrders =
            new LinkedList<>();

        String url = "jdbc:mysql://localhost:3306/order_db";
        String username = "root";
        String password = "root";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            String selectQuery = "SELECT * FROM orders";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            while (rs.next()) {

                int id = rs.getInt("order_id");
                String customer = rs.getString("customer_name");
                String product = rs.getString("product_name");
                double amount = rs.getDouble("total_amount");
                String status = rs.getString("order_status");

                Order2 order = new Order2(
                    id, customer, product, amount, status
                );

                orderMap.put(id, order);

                if (status.equalsIgnoreCase("Pending")) {

                    pendingOrders.add(order);
                }
            }

            System.out.println("\n--- All Orders ---");

            System.out.println(
                "ID\tCustomer\tProduct\tAmount\tStatus"
            );

            for (Order2 o : orderMap.values()) {
                o.display();
            }

            System.out.println("\n--- Pending Orders ---");

            for (Order2 o : pendingOrders) {
                o.display();
            }

            if (!pendingOrders.isEmpty()) {

                Order2 processedOrder = pendingOrders.removeFirst();

                System.out.println(
                    "\n--- Processing First Pending Order ---"
                );

                processedOrder.display();

                String updateQuery =
                    "UPDATE orders SET order_status = ? WHERE order_id = ?";

                PreparedStatement ps =
                    con.prepareStatement(updateQuery);

                ps.setString(1, "Completed");
                ps.setInt(2, processedOrder.getOrderId());

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    processedOrder.setOrderStatus("Completed");

                    orderMap.put(
                        processedOrder.getOrderId(),
                        processedOrder
                    );

                    System.out.println(
                        "\nOrder Processed Successfully!"
                    );

                } else {

                    pendingOrders.addFirst(processedOrder);

                    System.out.println(
                        "Order Processing Failed!"
                    );
                }


            } else {

                System.out.println("\nNo Pending Orders Available!");
            }

            System.out.println("\n--- Updated All Orders ---");

            System.out.println(
                "ID\tCustomer\tProduct\tAmount\tStatus"
            );

            for (Order2 o : orderMap.values()) {
                o.display();
            }

            System.out.println("\n--- Remaining Pending Orders ---");

            if (pendingOrders.isEmpty()) {

                System.out.println("No Pending Orders");

            } else {

                for (Order2 o : pendingOrders) {
                    o.display();
                }
            }

        } catch (Exception e) {

            System.out.println("ERROR: " + e.getMessage());
        }
    }
}