import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LibraryDAO {

    public void addBook(Book b) {

        String query = "INSERT INTO books VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBookName());
            ps.setString(3, b.getAuthor());
            ps.setInt(4, b.getAvailableCopies());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book added successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayBooks() {

        String query = "SELECT * FROM books";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Book Details -----");

            while (rs.next()) {

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void registerMember(LibraryMember m) {

        String query = "INSERT INTO members VALUES (?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, m.getMemberId());
            ps.setString(2, m.getMemberName());
            ps.setString(3, m.getMemberType());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Member registered successfully!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void searchBook(int bookId) {

        String query = "SELECT * FROM books WHERE bookId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Book Found -----");

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

            } else {

                System.out.println("Book not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void issueBook(int bookId) {

        String query = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ? AND availableCopies > 0";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Book issued successfully!");

            } else {

                System.out.println("Book not found or no copies available!");
            }

    
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void returnBook(int bookId) {

        String query = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Book returned successfully!");

            } else {

                System.out.println("Book not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayAvailableBooks() {

        String query = "SELECT * FROM books WHERE availableCopies > 0";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Available Books -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

            }

            if (!found) {
                System.out.println("No books currently available!");
            }


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}