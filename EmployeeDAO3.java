import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class EmployeeDAO3 {

    // SELECT - Retrieve all employees into HashMap
    public HashMap<Integer, Employees> getAllEmployees() {

        HashMap<Integer, Employees> map = new HashMap<>();

        String query = "SELECT * FROM employeess";

        try {

            Connection con = DBConnection12.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employees e = new Employees(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                map.put(e.getEmployeeId(), e);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return map;
    }

    public void insertEmployee(Employees e, HashMap<Integer, Employees> map) {

        String query =
            "INSERT INTO employeess VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection12.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                map.put(e.getEmployeeId(), e);

                System.out.println("Employee added successfully!");
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    public void displayEmployees(
            HashMap<Integer, Employees> map) {

        System.out.println("\n----- All Employee Details -----");

        if (map.isEmpty()) {

            System.out.println("No employees available!");
            return;
        }

        for (Map.Entry<Integer, Employees> entry : map.entrySet()) {

            System.out.println("Key: " + entry.getKey());

            Employees e = entry.getValue();

            e.displayDetails();

        }
    }

    public void searchEmployee(int employeeId, HashMap<Integer, Employees> map) {

        Employees e = map.get(employeeId);

        if (e != null) {

            System.out.println("\n----- Employee Found -----");

            e.displayDetails();

        } else {

            System.out.println("Employee not found!");
        }
    }

    public void checkEmployee(int employeeId,
                              HashMap<Integer, Employees> map) {

        if (map.containsKey(employeeId)) {

            System.out.println("Employee ID " + employeeId +
                               " exists!");

        } else {

            System.out.println("Employee ID " + employeeId +
                               " does not exist!");
        }
    }

    public void updateSalary(int employeeId, double salary,
                             HashMap<Integer, Employees> map) {

        String query =
            "UPDATE employeess SET salary = ? WHERE employee_id = ?";

        try {

            Connection con = DBConnection12.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                Employees e = map.get(employeeId);

                if (e != null) {

                    e.setSalary(salary);
                }

                System.out.println("Employee salary updated successfully!");

            } else {

                System.out.println("Employee ID not found!");
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    public void deleteEmployee(int employeeId,
                               HashMap<Integer, Employees> map) {

        String query =
            "DELETE FROM employeess WHERE employee_id = ?";

        try {

            Connection con = DBConnection12.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                map.remove(employeeId);

                System.out.println("Employee deleted successfully!");

            } else {

                System.out.println("Employee ID not found!");
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    public void displayDepartment(String department,
                                  HashMap<Integer, Employees> map) {

        boolean found = false;

        System.out.println("\n----- " + department + " Department -----");

        for (Employees e : map.values()) {

            if (e.getDepartment().equalsIgnoreCase(department)) {

                e.displayDetails();


                found = true;
            }
        }

        if (!found) {

            System.out.println("No employees found in this department!");
        }
    }

    public void displayTotalEmployees(
            HashMap<Integer, Employees> map) {

        System.out.println("\nTotal Number of Employees: " + map.size()
        );
    }
}