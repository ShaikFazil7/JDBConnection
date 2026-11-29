import java.util.HashMap;

public class Main12 {

    public static void main(String[] args) {

        EmployeeDAO3 dao = new EmployeeDAO3();

        HashMap<Integer, Employees> map = dao.getAllEmployees();

        dao.displayEmployees(map);

        dao.searchEmployee(101, map);

        dao.checkEmployee(102, map);

        dao.displayDepartment("Development", map);

        dao.updateSalary(101, 55000, map);

        dao.displayEmployees(map);

        Employees e6 = new Employees(
            106, "Vijay", "Development", 65000
        );

        dao.insertEmployee(e6, map);
        dao.displayTotalEmployees(map);

        dao.deleteEmployee(104, map);

        dao.displayEmployees(map);

        dao.displayTotalEmployees(map);
    }
}