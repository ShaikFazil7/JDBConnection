public abstract class LibraryMember {

    private int memberId;
    private String memberName;
    private String memberType;

    public LibraryMember(int memberId, String memberName,  String memberType) {

        this.memberId = memberId;
        this.memberName = memberName;
        this.memberType = memberType;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getMemberType() {
        return memberType;
    }

    public abstract int calculateBorrowLimit();

    public void displayMember() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Member Type: " + memberType);
        System.out.println("Borrow Limit: " + calculateBorrowLimit());
    }
}
