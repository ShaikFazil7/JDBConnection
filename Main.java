
import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        while(true) {
            try {
                System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Employee Details");
                System.out.println("5. Update Employee Salary");
                System.out.println("6. Delete Employee");
                System.out.println("7. Display by Department");
                System.out.println("8. Highest Paid Employee");
                System.out.println("9. Average Salary");
                System.out.println("10. Exit");

                System.out.print("Enter Your Choice: ");
                int ch = sc.nextInt();

                switch(ch) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        service.add(new Employee(
                            id, name, dept, salary, email));
                        break;

                    case 2:
                        service.view();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        service.search(sc.nextInt());
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        int uid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String n = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String d = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String em = sc.nextLine();

                        service.update(uid, n, d, em);
                        break;

                    case 5:
                        System.out.print("Enter Employee ID: ");
                        int sid = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        double sal = sc.nextDouble();

                        service.updateSalary(sid, sal);
                        break;

                    case 6:
                        System.out.print("Enter Employee ID: ");
                        service.delete(sc.nextInt());
                        break;

                    case 7:
                        sc.nextLine();
                        System.out.print("Enter Department: ");
                        service.department(sc.nextLine());
                        break;

                    case 8:
                        service.highest();
                        break;

                    case 9:
                        service.average();
                        break;

                    case 10:
                        System.out.println("Thank You!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }
            catch(InputMismatchException e) {
                System.out.println("Invalid Input! Enter Correct Value.");
                sc.nextLine();
            }
            catch(SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
            catch(Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
