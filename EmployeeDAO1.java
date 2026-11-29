import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO1 {

    public void insertEmployee(Employee1 e) {

        String query = "INSERT INTO employee4 VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee inserted successfully!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void searchEmployee(int employeeId) {

        String query = "SELECT * FROM employee4 WHERE employeeId = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Employee Details -----");

                System.out.println("Employee ID: " +
                    rs.getInt("employeeId"));

                System.out.println("Employee Name: " +
                    rs.getString("employeeName"));

                System.out.println("Designation: " +
                    rs.getString("designation"));

                System.out.println("Salary: " +
                    rs.getDouble("salary"));

                System.out.println("Department: " +
                    rs.getString("department"));

            } else {
                System.out.println("Employee not found!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void updateSalary(int employeeId, double newSalary) {

        String query = "UPDATE employee4 SET salary = ? WHERE employeeId = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void updateSalary(int employeeId, double percentage,
                             boolean isPercentage) {

        if (!isPercentage) {
            System.out.println("Invalid update method!");
            return;
        }

        String query = "UPDATE employee4 SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary incremented by "
                    + percentage + "% successfully!");
            } else {
                System.out.println("Employee not found!");
            }
        } catch (Exception ex) {
           System.out.println("ERROR!!!!!");
        }
    }
}