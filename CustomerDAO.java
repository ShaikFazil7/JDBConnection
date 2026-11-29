
import java.sql.*;
import java.util.TreeMap;

import model.Customer;
import util.DBConnection;

public class CustomerDAO {

    public TreeMap<Integer, Customer> getAllCustomers() {

        TreeMap<Integer, Customer> customers =
            new TreeMap<>();

        String sql = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );

                customers.put(c.getCustomerId(), c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return customers;
    }

    public boolean addCustomer(Customer c) {

        String sql =
            "INSERT INTO customers " +
            "(customer_id, customer_name, phone_number, city) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getPhoneNumber());
            ps.setString(4, c.getCity());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updatePhoneNumber(
            int customerId, String newPhone) {

        String sql =
            "UPDATE customers " +
            "SET phone_number = ? " +
            "WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setString(1, newPhone);
            ps.setInt(2, customerId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}