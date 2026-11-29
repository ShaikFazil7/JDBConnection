public class Book1 {

    int bookId;
    String bookName;
    String author;
    String category;
    int availableCopies;

    public Book1(int bookId, String bookName,
                String author, String category,
                int availableCopies) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.availableCopies = availableCopies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public void display() {

        System.out.println(bookId + "\t" + bookName + "\t" +author + "\t" +category + "\t" + availableCopies
        );
    }
}