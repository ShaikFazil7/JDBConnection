public class StudentMember extends LibraryMember {

    public StudentMember(int memberId, String memberName) {

        super(memberId, memberName, "Student");
    }

    @Override
    public int calculateBorrowLimit() {

        return 3;
    }
}