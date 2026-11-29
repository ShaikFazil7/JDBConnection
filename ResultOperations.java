public interface ResultOperations {

    void insertResult(StudentResult s);

    void retrieveResult(int studentId);

    void updateMarks(int resultId, int marks);

}