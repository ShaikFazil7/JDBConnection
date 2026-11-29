import java.util.ArrayList;

public class Main11 {

    public static void main(String[] args) {

        StudentDAO1 dao = new StudentDAO1();

        ArrayList<Students1> list = dao.getAllStudents();

        dao.displayStudents(list);

        dao.searchStudent(101, list);

        dao.displayDepartment("Computer Science", list);

        dao.updateMarks(101, 95.5, list);

        dao.displayStudents(list);

        Students1 s6 = new Students1(
            106, "Vijay", "Computer Science", 21, 87.5
        );

        dao.insertStudent(s6, list);

        dao.displayTotalStudents(list);

        dao.deleteStudent(104, list);

        dao.displayStudents(list);

        dao.displayTotalStudents(list);
    }
}