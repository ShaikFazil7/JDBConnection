import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankAccountDAO {

    public void insertAccount(BankAccount b, String accountType) {

        String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, b.getAccountId());
            ps.setString(2, b.getCustomerName());
            ps.setString(3, accountType);
            ps.setDouble(4, b.getBalance());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Account created successfully!");
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayAccount(int accountId) {

        String query = "SELECT * FROM bank_accounts WHERE accountId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Account Details -----");

                System.out.println("Account ID: " +
                    rs.getInt("accountId"));

                System.out.println("Customer Name: " +
                    rs.getString("customerName"));

                System.out.println("Account Type: " +
                    rs.getString("accountType"));

                System.out.println("Balance: " +
                    rs.getDouble("balance"));

            } else {

                System.out.println("Account not found!");
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deposit(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Amount deposited successfully!");

            } else {

                System.out.println("Account not found!");
            }

        

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void withdraw(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ? AND balance >= ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Amount withdrawn successfully!");

            } else {

                System.out.println("Account not found or insufficient balance!");
            }

    
        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}