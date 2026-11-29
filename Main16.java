import java.util.*;

import dao.StudentDAO;

public class Main16 {

    static StudentDAO dao = new StudentDAO();

    static LinkedHashSet<String> studentNames =
        new LinkedHashSet<>();

    public static void loadStudents() {

        studentNames = dao.getAllStudentNames();

        System.out.println(
            "Student Names Loaded Successfully!"
        );
    }

    public static void displayStudents() {

        System.out.println("\n--- ALL STUDENT NAMES ---");

        if (studentNames.isEmpty()) {

            System.out.println("No Students Available");
            return;
        }

        for (String name : studentNames) {

            System.out.println(name);
        }
    }

    public static void searchStudent(String name) {

        System.out.println("\n--- SEARCH STUDENT ---");

        if (studentNames.contains(name)) {

            System.out.println(
                "Student Found: " + name
            );

        } else {

            System.out.println("Student Not Found!");
        }
    }

    public static void addStudent(
            String name, String department) {

        if (studentNames.contains(name)) {

            System.out.println(
                "Student Name Already Exists!"
            );

            return;
        }

        boolean inserted =
            dao.addStudentName(name, department);

        if (inserted) {

            studentNames.add(name);

            System.out.println(
                "Student Added Successfully!"
            );

        } else {

            System.out.println("Insert Failed!");
        }
    }

    public static void removeStudent(String name) {

        if (studentNames.remove(name)) {

            System.out.println(
                "Student Removed Successfully!"
            );

        } else {

            System.out.println("Student Not Found!");
        }
    }

    public static void displayTotalStudents() {

        System.out.println(
            "\nTotal Unique Students: " +
            studentNames.size()
        );
    }

    public static void main(String[] args) {

        loadStudents();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println(
                "\n===== STUDENT NAME MANAGEMENT ====="
            );

            System.out.println("1. Display All Students");
            System.out.println("2. Search Student");
            System.out.println("3. Add New Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Display Total Unique Students");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    displayStudents();
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");

                    String searchName = sc.nextLine();

                    searchStudent(searchName);
                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");

                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");

                    String department = sc.nextLine();

                    addStudent(name, department);
                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");

                    String removeName = sc.nextLine();

                    removeStudent(removeName);
                    break;

                case 5:

                    displayTotalStudents();
                    break;

                case 0:

                    System.out.println(
                        "Exiting Application..."
                    );

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

    }
}