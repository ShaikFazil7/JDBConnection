public class Employee3 {

    private int employeeId;
    private String employeeName;
    private double salary;
    private Department department;

    public Employee3(int employeeId, String employeeName,
                    double salary, Department department) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Department getDepartment() 
    {
        return department;
    }

    public void setDepartment(Department department) 
    {
        this.department = department;
    }

    public double calculateBonus() {
        return salary * 0.05;
    }

    public void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);

        System.out.println("Department: " + department.getDepartmentName());

        System.out.println("Bonus: " + calculateBonus());
    }
}