public class Main1 {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s1 = new Student( 101, "Rahul", 20, "CSE", "rahul@gmail.com");

        Student s2 = new Student( 102, "Priya", 21, "ECE", "priya@gmail.com" );

        Student s3 = new Student( 103, "Arjun", 22, "IT", "arjun@gmail.com");

        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);

        dao.displayStudents();
    }
}