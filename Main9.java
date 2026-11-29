public class Main9 {

    public static void main(String[] args) {

        ResultDAO dao = new ResultDAO();

        StudentResult s1 = new StudentResult(
            1, 101, "Rahul", "Java", 90, "Pass"
        );

        StudentResult s2 = new StudentResult(
            2, 102, "Priya", "Python", 85, "Pass"
        );

        StudentResult s3 = new StudentResult(
            3, 103, "Arun", "DBMS", 75, "Pass"
        );

        StudentResult s4 = new StudentResult(
            4, 104, "Sneha", "Java", 35, "Fail"
        );

        StudentResult s5 = new StudentResult(
            5, 105, "Kiran", "Python", 95, "Pass"
        );

        dao.insertResult(s1);
        dao.insertResult(s2);
        dao.insertResult(s3);
        dao.insertResult(s4);
        dao.insertResult(s5);

        dao.retrieveResult(101);

        dao.updateMarks(4, 65);

        dao.displayAbove80();

        dao.calculateAverageMarks();

        dao.displayHighestMarks();
    }
}