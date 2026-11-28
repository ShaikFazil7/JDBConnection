import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "root";

        return DriverManager.getConnection(url, username, password);
    }
}