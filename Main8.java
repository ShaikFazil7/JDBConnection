public class Main8 {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Department d1 = new Department(1, "Development");
        Department d2 = new Department(2, "Testing");
        Department d3 = new Department(3, "Management");

        Employee e1 = new Developer(
            101, "Rahul", 50000, d1
        );

        Employee e2 = new Tester(
            102, "Priya", 40000, d2
        );

        Employee e3 = new Manager(
            103, "Arun", 80000, d3
        );

        Employee e4 = new Developer(
            104, "Kiran", 60000, d1
        );

        Employee e5 = new Tester(
            105, "Sneha", 45000, d2
        );

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);
        dao.insertEmployee(e4);
        dao.insertEmployee(e5);

        dao.displayDepartmentWise();

        dao.searchEmployee(101);

        dao.displayEmployeeDepartment();

        System.out.println("\n----- Employee Bonus Details -----");

        Employee[] employees = {e1, e2, e3, e4, e5};

        for (Employee e : employees) {

            System.out.println("\nEmployee Name: " +
                e.getEmployeeName());

            System.out.println("Employee Type: " +
                e.getClass().getSimpleName());

            System.out.println("Salary: " + e.getSalary());

            System.out.println("Bonus: " +
                e.calculateBonus());
        }
    }
}