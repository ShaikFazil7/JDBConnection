import java.util.*;

import dao.StudentDAO;
import model.Student;
import model.StudentMarks;

public class Main14 {

    static StudentDAO dao = new StudentDAO();

    static ArrayList<Student> studentList =
        new ArrayList<>();

    static ArrayList<StudentMarks> marksList =
        new ArrayList<>();

    static HashSet<String> departments =
        new HashSet<>();

    static HashMap<Integer, String> studentMap =
        new HashMap<>();

    static TreeSet<Integer> uniqueMarks =
        new TreeSet<>();

    public static void loadData() {

        studentList = dao.getAllStudents();

        marksList = dao.getAllMarks();

        departments.clear();
        studentMap.clear();
        uniqueMarks.clear();

        for (Student s : studentList) {

            departments.add(s.getDepartment());

            studentMap.put(
                s.getStudentId(),
                s.getStudentName()
            );
        }

        for (StudentMarks sm : marksList) {

            uniqueMarks.add(sm.getMarks());
        }
    }

    public static void displayStudents() {

        System.out.println("\n--- ALL STUDENTS ---");

        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    public static void searchStudent(int id) {

        System.out.println("\n--- SEARCH STUDENT ---");

        if (studentMap.containsKey(id)) {

            System.out.println(
                "Student Found: " + studentMap.get(id)
            );

        } else {

            System.out.println("Student Not Found");
        }
    }

    public static void displayDepartments() {

        System.out.println("\n--- DEPARTMENTS ---");

        for (String dept : departments) {

            System.out.println(dept);
        }
    }

    public static void displayUniqueMarks() {

        System.out.println("\n--- UNIQUE SORTED MARKS ---");

        for (Integer mark : uniqueMarks) {

            System.out.println(mark);
        }
    }
    public static void calculateAverage() {

        System.out.println("\n--- AVERAGE MARKS ---");

        if (marksList.isEmpty()) {

            System.out.println("No marks available");
            return;
        }

        double average = marksList.stream()
            .mapToInt(StudentMarks::getMarks)
            .average()
            .orElse(0.0);

        System.out.println(
            "Average Marks: " + average
        );
    }

    public static void displayAbove80() {

        System.out.println("\n--- STUDENTS ABOVE 80 ---");

        for (StudentMarks sm : marksList) {

            if (sm.getMarks() > 80) {

                String name =
                    studentMap.get(sm.getStudentId());

                System.out.println(
                    "Student: " + name +
                    " | Subject: " + sm.getSubject() +
                    " | Marks: " + sm.getMarks()
                );
            }
        }
    }

    public static void updateStudentMarks(
            int markId, int newMarks) {

        boolean updated =
            dao.updateMarks(markId, newMarks);

        if (updated) {

            for (StudentMarks sm : marksList) {

                if (sm.getMarkId() == markId) {

                    sm.setMarks(newMarks);
                    break;
                }
            }

            uniqueMarks.clear();

            for (StudentMarks sm : marksList) {

                uniqueMarks.add(sm.getMarks());
            }

            System.out.println(
                "Marks Updated Successfully!"
            );

        } else {

            System.out.println("Update Failed!");
        }
    }

    public static void deleteStudent(int id) {

        boolean deleted = dao.deleteStudent(id);

        if (deleted) {

            studentList.removeIf(
                s -> s.getStudentId() == id
            );

            studentMap.remove(id);

            marksList.removeIf(
                sm -> sm.getStudentId() == id
            );

            departments.clear();

            for (Student s : studentList) {

                departments.add(s.getDepartment());
            }

            uniqueMarks.clear();

            for (StudentMarks sm : marksList) {

                uniqueMarks.add(sm.getMarks());
            }

            System.out.println(
                "Student Deleted Successfully!"
            );

        } else {

            System.out.println("Delete Failed!");
        }
    }

    public static void generateReport() {

        System.out.println(" STUDENT ACADEMIC REPORT");

        for (Student s : studentList) {

            System.out.println("\nStudent ID: "
                + s.getStudentId());

            System.out.println("Name: "
                + s.getStudentName());

            System.out.println("Department: "
                + s.getDepartment());

            System.out.println("Age: "
                + s.getAge());

            int total = 0;
            int count = 0;

            System.out.println("Subject-wise Marks:");

            for (StudentMarks sm : marksList) {

                if (sm.getStudentId() == s.getStudentId()) {

                    System.out.println(
                        sm.getSubject() + " : " +
                        sm.getMarks()
                    );

                    total += sm.getMarks();
                    count++;
                }
            }

            if (count > 0) {

                double average = (double) total / count;

                System.out.println("Total Marks: " + total);

                System.out.println(
                    "Average Marks: " + average
                );

                System.out.println(
                    "Result: " +
                    (average >= 40 ? "Pass" : "Fail")
                );

            } else {

                System.out.println("No marks available");
            }
        }

    }

    public static void main(String[] args) {

        loadData();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== STUDENT ACADEMIC MANAGEMENT =====");

            System.out.println("1. Display All Students");
            System.out.println("2. Search Student");
            System.out.println("3. Display Departments");
            System.out.println("4. Display Unique Marks");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Students Above 80");
            System.out.println("7. Update Student Marks");
            System.out.println("8. Delete Student");
            System.out.println("9. Add Student");
            System.out.println("10. Generate Academic Report");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayStudents();
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    searchStudent(id);
                    break;

                case 3:
                    displayDepartments();
                    break;

                case 4:
                    displayUniqueMarks();
                    break;

                case 5:
                    calculateAverage();
                    break;

                case 6:
                    displayAbove80();
                    break;

                case 7:
                    System.out.print("Enter Mark ID: ");
                    int markId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();

                    if (newMarks < 0 || newMarks > 100) {
                        System.out.println("Invalid marks!");
                        break;
                    }

                    updateStudentMarks(markId, newMarks);
                    break;

                case 8:
                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

                    deleteStudent(deleteId);
                    break;

                case 9:

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    Student s = new Student(
                        0, name, dept, age
                    );

                    if (dao.addStudent(s)) {

                        System.out.println(
                            "Student Added Successfully!"
                        );

                        loadData();

                    } else {

                        System.out.println("Insert Failed!");
                    }

                    break;

                case 10:
                    generateReport();
                    break;

                case 0:
                    System.out.println("Exiting Application...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

    }
}