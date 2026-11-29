public class Main2 {

    public static void main(String[] args) {

        EmployeeDAO1 dao = new EmployeeDAO1();

        Employee1 e1 = new Employee1(
            101, "Rahul", "Developer", 40000, "IT"
        );

        Employee1 e2 = new Employee1(
            102, "Priya", "Manager", 60000, "HR"
        );

        Employee1 e3 = new Employee1(
            103, "Arjun", "Tester", 35000, "QA"
        );

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        dao.searchEmployee(101);

        dao.updateSalary(101, 45000);

        dao.updateSalary(102, 10, true);

        System.out.println("\nAfter Salary Update:");

        dao.searchEmployee(101);
        dao.searchEmployee(102);
    }
}