
import java.sql.*;

public class EmployeeDAO {

    public void add(Employee e) throws SQLException {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO employee VALUES(?,?,?,?,?)");

        ps.setInt(1, e.id);
        ps.setString(2, e.name);
        ps.setString(3, e.department);
        ps.setDouble(4, e.salary);
        ps.setString(5, e.email);

        int n = ps.executeUpdate();
        System.out.println(n > 0 ? "Employee Added!" : "Failed!");;
    }

    public void view() throws SQLException {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employee");

        while(rs.next())
            System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " + rs.getString(3) + " " +
                rs.getDouble(4) + " " + rs.getString(5));

    }

    public void search(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM employee WHERE emp_id=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next())
            System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " + rs.getString(3) + " " +
                rs.getDouble(4) + " " + rs.getString(5));
        else
            System.out.println("Employee Not Found!");
    }

    public void update(int id, String name, String dept,
                       String email) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employee SET emp_name=?, department=?, email=? WHERE emp_id=?");

        ps.setString(1, name);
        ps.setString(2, dept);
        ps.setString(3, email);
        ps.setInt(4, id);

        System.out.println(ps.executeUpdate() > 0 ?
            "Employee Updated!" : "Employee Not Found!");
    }

    public void updateSalary(int id, double salary)
            throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employee SET salary=? WHERE emp_id=?");

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        System.out.println(ps.executeUpdate() > 0 ? "Salary Updated!" : "Employee Not Found!");
    }

    public void delete(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM employee WHERE emp_id=?");

        ps.setInt(1, id);

        System.out.println(ps.executeUpdate() > 0 ?
            "Employee Deleted!" : "Employee Not Found!");

        ps.close();
        con.close();
    }

    public void department(String dept) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM employee WHERE department=?");

        ps.setString(1, dept);
        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while(rs.next()) {
            found = true;
            System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " + rs.getDouble(4));
        }

        if(!found)
            System.out.println("No Employees Found!");

        rs.close();
        ps.close();
        con.close();
    }

    public void highest() throws SQLException {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT * FROM employee WHERE salary=(SELECT MAX(salary) FROM employee)");

        while(rs.next())
            System.out.println(rs.getString(2) + " " +
                rs.getDouble(4));

    }

    public void average() throws SQLException {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT AVG(salary) FROM employee");

        if(rs.next())
            System.out.println("Average Salary: " + rs.getDouble(1));

    }
}
