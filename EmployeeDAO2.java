import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO2 {

    public void insertEmployee(Employee e) {

        String query =
            "INSERT INTO employees3 VALUES (?, ?, ?, ?, ?)";

        String employeeType = e.getClass().getSimpleName();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setDouble(3, e.getSalary());
            ps.setInt(4, e.getDepartment().getDepartmentId());
            ps.setString(5, employeeType);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee added successfully!");
            }


        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    public void displayDepartmentWise() {

        String query =
            "SELECT d.departmentName, e.employeeId, " +
            "e.employeeName, e.salary, e.employeeType " +
            "FROM employees3 e " +
            "INNER JOIN departments3 d " +
            "ON e.departmentId = d.departmentId " +
            "ORDER BY d.departmentId";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Employees Department Wise -----");

            while (rs.next()) {

                System.out.println("Department: " +
                    rs.getString("departmentName"));

                System.out.println("Employee ID: " +
                    rs.getInt("employeeId"));

                System.out.println("Employee Name: " +
                    rs.getString("employeeName"));

                System.out.println("Salary: " +
                    rs.getDouble("salary"));

                System.out.println("Employee Type: " +
                    rs.getString("employeeType"));

            }

           
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void searchEmployee(int employeeId) {

        String query =
            "SELECT e.employeeId, e.employeeName, " +
            "e.salary, e.employeeType, d.departmentName " +
            "FROM employees3 e " +
            "INNER JOIN departments3 d " +
            "ON e.departmentId = d.departmentId " +
            "WHERE e.employeeId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Employee Found -----");

                System.out.println("Employee ID: " +
                    rs.getInt("employeeId"));

                System.out.println("Employee Name: " +
                    rs.getString("employeeName"));

                System.out.println("Salary: " +
                    rs.getDouble("salary"));

                System.out.println("Employee Type: " +
                    rs.getString("employeeType"));

                System.out.println("Department: " +
                    rs.getString("departmentName"));

            } else {

                System.out.println("Employee not found!");
            }

          
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayEmployeeDepartment() {

        String query =
            "SELECT e.employeeName, d.departmentName " +
            "FROM employees3 e " +
            "INNER JOIN departments3 d " +
            "ON e.departmentId = d.departmentId";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println(
                "\n----- Employee and Department Details -----"
            );

            while (rs.next()) {

                System.out.println("Employee Name: " +
                    rs.getString("employeeName"));

                System.out.println("Department Name: " +
                    rs.getString("departmentName"));

            }

          

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}