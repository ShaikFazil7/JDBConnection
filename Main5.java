public class Main5 {

    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();

        Book b1 = new Book(
            101, "Java Programming", "James Gosling", 5
        );

        Book b2 = new Book(
            102, "Python Programming", "Guido van Rossum", 3
        );

        Book b3 = new Book(
            103, "Database Management", "Korth", 8
        );

        dao.addBook(b1);
        dao.addBook(b2);
        dao.addBook(b3);

        LibraryMember s1 = new StudentMember(
            201, "Rahul"
        );

        LibraryMember f1 = new FacultyMember(
            202, "Priya"
        );

        dao.registerMember(s1);
        dao.registerMember(f1);

        System.out.println("\n----- Member Details -----");

        s1.displayMember();
        f1.displayMember();

        dao.displayBooks();

        dao.searchBook(101);

        dao.issueBook(101);

        dao.returnBook(102);

        dao.displayAvailableBooks();

        System.out.println("\nFinal Book Details:");

        dao.displayBooks();
    }
}