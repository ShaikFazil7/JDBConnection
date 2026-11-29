public class Student {
    private  int student_id;
    private String student_name;
    private int age;
    private String department;
    private String city;
    public Student(int student_id,String student_name,int age,String department,String city)
    {
        this.student_id=student_id;
        this.student_name=student_name;
        this.age=age;
        this.department=department;
        this.city=city;
    }

    public int getStudentId()
    {
        return student_id;
    }

    public void setStudentId(int student_id)

    {
        this.student_id=student_id;
    }

    public String getStudentName()
    {
        return student_name;
    }
    public void setStudentName(String student_name)
    {
        this.student_name=student_name;
    }
    public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    
    {
        this.age=age;
    }
    public String getDepartment()
    {
        return department;
    }
    public void setDepartment(String department)
    
    {
        this.department=department;
    }
    public String getCity()
    {
        return city;
    }
    public void setCity(String city)
    
    {
        this.city=city;
    }
}
