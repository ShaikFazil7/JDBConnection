public class Student2 {

    private int studentId;
    private String studentName;
    private String department;
    private int age;

    public Student2(int studentId, String studentName, String department,int age) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {

        return "ID: " + studentId +" | Name: " + studentName +" | Department: " + department + " | Age: " + age;
    }
}