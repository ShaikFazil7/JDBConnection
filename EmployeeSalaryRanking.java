import java.sql.*;
import java.util.*;

public class EmployeeSalaryRanking {

    public static void main(String[] args) {

        TreeMap<Integer, Double> salaryMap = new TreeMap<>();

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "root";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            String selectQuery = "SELECT * FROM employees";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            while (rs.next()) {

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                // Store employee ID and salary in TreeMap
                salaryMap.put(id, salary);
            }
            System.out.println("\n--- Employee Salaries ---");

            System.out.println("Employee ID\tSalary");

            for (Map.Entry<Integer, Double> entry :
                    salaryMap.entrySet()) {

                System.out.println(
                    entry.getKey() + "\t\t" + entry.getValue()
                );
            }

            int searchId = 103;

            System.out.println("\n--- Search Employee Salary ---");

            if (salaryMap.containsKey(searchId)) {

                System.out.println(
                    "Employee ID: " + searchId
                );

                System.out.println(
                    "Salary: ₹" + salaryMap.get(searchId)
                );

            } else {

                System.out.println("Employee Not Found");
            }

            double highestSalary = Collections.max(
                salaryMap.values()
            );

            double lowestSalary = Collections.min(
                salaryMap.values()
            );

            System.out.println("\n--- Highest and Lowest Salary ---");

            System.out.println(
                "Highest Salary: ₹" + highestSalary
            );

            System.out.println(
                "Lowest Salary: ₹" + lowestSalary
            );

            double totalSalary = 0;

            for (double salary : salaryMap.values()) {

                totalSalary += salary;
            }

            double averageSalary =
                totalSalary / salaryMap.size();

            System.out.println("\n--- Average Salary ---");

            System.out.println(
                "Average Salary: ₹" + averageSalary
            );

            System.out.println(
                "\n--- Employees Earning Above ₹50000 ---"
            );

            for (Map.Entry<Integer, Double> entry :
                    salaryMap.entrySet()) {

                if (entry.getValue() > 50000) {

                    System.out.println(
                        "Employee ID: " + entry.getKey()
                        + " Salary: ₹" + entry.getValue()
                    );
                }
            }

            int updateId = 102;
            double newSalary = 52000;

            String updateQuery =
                "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps =
                con.prepareStatement(updateQuery);

            ps.setDouble(1, newSalary);
            ps.setInt(2, updateId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "\nEmployee Salary Updated Successfully!"
                );

                salaryMap.put(updateId, newSalary);

            } else {

                System.out.println("Employee ID Not Found");
            }

            System.out.println(
                "\n--- Final Employee Salary Records ---"
            );

            System.out.println("Employee ID\tSalary");

            for (Map.Entry<Integer, Double> entry :
                    salaryMap.entrySet()) {

                System.out.println(
                    entry.getKey() + "\t\t" + entry.getValue()
                );
            }


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}