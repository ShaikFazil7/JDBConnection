import java.sql.*;
import java.util.Scanner;
public class BankAccounts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/bank_management";
        String username = "root";
        String password = "root";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");
            int choice;
            do {
                System.out.println("\n1.Create Account");
                System.out.println("2.Display All Accounts");
                System.out.println("3.Search Account");
                System.out.println("4.Deposit Money");
                System.out.println("5.Withdraw Money");
                System.out.println("6.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        PreparedStatement ps = con.prepareStatement("INSERT INTO bank_accounts VALUES(?,?,?,?)");
                        System.out.print("Enter Account ID: ");
                        ps.setInt(1, sc.nextInt());
                        sc.nextLine();
                        System.out.print("Enter Customer Name: ");
                        ps.setString(2, sc.nextLine());
                        System.out.print("Enter Account Type: ");
                        ps.setString(3, sc.nextLine());
                        System.out.print("Enter Balance: ");
                        ps.setDouble(4, sc.nextDouble());
                        ps.executeUpdate();
                        System.out.println("Account Created Successfully!");
                        break;
                    case 2:
                        PreparedStatement ps2 = con.prepareStatement("SELECT * FROM bank_accounts");
                        ResultSet rs = ps2.executeQuery();
                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt(1));
                            System.out.println("Name: " + rs.getString(2));
                            System.out.println("Type: " + rs.getString(3));
                            System.out.println("Balance: " + rs.getDouble(4));
                        }
                        break;
                    case 3:
                        PreparedStatement ps3 = con.prepareStatement("SELECT * FROM bank_accounts WHERE account_id=?");
                        System.out.print("Enter Account ID: ");
                        ps3.setInt(1, sc.nextInt());
                        ResultSet rs2 = ps3.executeQuery();
                        if (rs2.next()) {
                            System.out.println("Name: " + rs2.getString(2));
                            System.out.println("Type: " + rs2.getString(3));
                            System.out.println("Balance: " + rs2.getDouble(4));
                        }
                        else {
                            System.out.println("Account Not Found!"); }
                        break;
                    case 4:
                    case 5:
                        System.out.print("Enter Account ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();
                        PreparedStatement ps4 = con.prepareStatement(
                            "SELECT balance FROM bank_accounts WHERE account_id=?");
                        ps4.setInt(1, id);
                        ResultSet rs3 = ps4.executeQuery();
                        if (rs3.next()) {
                            double balance = rs3.getDouble(1);
                            if (amount <= 0) {  System.out.println("Enter a valid amount!"); }
                            else if (choice == 5 && amount > balance) {
                                System.out.println("Insufficient Balance!");
                            }
                            else {
                                double newBalance;
                                if (choice == 4)
                                    newBalance = balance + amount;
                                else
                                    newBalance = balance - amount;
                                PreparedStatement ps5 = con.prepareStatement( "UPDATE bank_accounts SET balance=? WHERE account_id=?");
                                ps5.setDouble(1, newBalance);
                                ps5.setInt(2, id);
                                ps5.executeUpdate();
                                System.out.println("Transaction Successful!");
                                System.out.println("Updated Balance: " + newBalance);
                            }
                        }
                        else { System.out.println("Account Not Found!");  }
                        break;
                    case 6:
                        System.out.println("Program Exited!");
                        break;
                    default:
                        System.out.println("Invalid Choice!"); }
            } while (choice != 6);
        } catch (Exception e) { System.out.println("ERROR!!!!!");  }}}
