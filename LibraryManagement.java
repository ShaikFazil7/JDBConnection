import java.sql.*;
import java.util.*;

public class LibraryManagement {

    public static void main(String[] args) {

        // Create ArrayList and HashSet
        ArrayList<Book1> bookList = new ArrayList<>();

        HashSet<String> authorSet = new HashSet<>();

        String url = "jdbc:mysql://localhost:3306/library_db";
        String username = "root";
        String password = "root";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            String selectQuery = "SELECT * FROM books";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            while (rs.next()) {

                int id = rs.getInt("book_id");
                String name = rs.getString("book_name");
                String author = rs.getString("author");
                String category = rs.getString("category");
                int copies = rs.getInt("available_copies");

                Book1 b = new Book1(
                    id, name, author, category, copies
                );

                bookList.add(b);

                authorSet.add(author);
            }

            System.out.println("\n--- All Library Books ---");

            System.out.println(
                "ID\tBook Name\tAuthor\tCategory\tCopies"
            );

            for (Book1 b : bookList) {
                b.display();
            }

            System.out.println("\n--- Unique Authors ---");

            for (String author : authorSet) {
                System.out.println(author);
            }

            int searchId = 103;

            System.out.println("\n--- Search Book ---");

            boolean found = false;

            for (Book1 b : bookList) {

                if (b.getBookId() == searchId) {

                    b.display();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Book Not Found");
            }

            String searchCategory = "Programming";

            System.out.println(
                "\n--- Books in " + searchCategory + " Category ---"
            );

            for (Book1 b : bookList) {

                if (b.getCategory().equalsIgnoreCase(searchCategory)) {

                    b.display();
                }
            }

            int updateId = 101;
            int newCopies = 15;

            String updateQuery =
                "UPDATE books SET available_copies = ? WHERE book_id = ?";

            PreparedStatement ps =
                con.prepareStatement(updateQuery);

            ps.setInt(1, newCopies);
            ps.setInt(2, updateId);

            int updateRows = ps.executeUpdate();

            if (updateRows > 0) {

                System.out.println(
                    "\nBook Copies Updated Successfully!"
                );

                for (Book1 b : bookList) {

                    if (b.getBookId() == updateId) {

                        b.setAvailableCopies(newCopies);
                        break;
                    }
                }

            } else {

                System.out.println("Book ID Not Found");
            }

            int newId = 106;
            String newName = "Effective Java";
            String newAuthor = "Joshua Bloch";
            String newCategory = "Programming";
            int newAvailableCopies = 6;

            String insertQuery =
                "INSERT INTO books VALUES (?, ?, ?, ?, ?)";

            PreparedStatement insertPs =
                con.prepareStatement(insertQuery);

            insertPs.setInt(1, newId);
            insertPs.setString(2, newName);
            insertPs.setString(3, newAuthor);
            insertPs.setString(4, newCategory);
            insertPs.setInt(5, newAvailableCopies);

            int insertRows = insertPs.executeUpdate();

            if (insertRows > 0) {

                System.out.println(
                    "\nNew Book Inserted Successfully!"
                );

                Book1 newBook = new Book1(newId, newName, newAuthor, newCategory, newAvailableCopies);

                bookList.add(newBook);

                authorSet.add(newAuthor);
            }

            int deleteId = 104;

            String deleteQuery =
                "DELETE FROM books WHERE book_id = ?";

            PreparedStatement deletePs =
                con.prepareStatement(deleteQuery);

            deletePs.setInt(1, deleteId);

            int deleteRows = deletePs.executeUpdate();

            if (deleteRows > 0) {

                System.out.println(
                    "\nBook Deleted Successfully!"
                );

                bookList.removeIf(
                    b -> b.getBookId() == deleteId
                );

            } else {

                System.out.println("Book ID Not Found");
            }

            System.out.println("\n--- Final Book List ---");

            System.out.println(
                "ID\tBook Name\tAuthor\tCategory\tCopies"
            );

            for (Book1 b : bookList) {
                b.display();
            }

            System.out.println("\n--- Final Unique Authors ---");

            for (String author : authorSet) {
                System.out.println(author);
            }

        } catch (Exception e) {

          System.out.println("ERROR!!!!");      
          }
    }
}