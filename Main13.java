import java.util.HashSet;

public class Main13 {

    public static void main(String[] args) {

        ProductDAO1 dao = new ProductDAO1();

        HashSet<String> categories = dao.getAllCategories();

        dao.displayCategories(categories);

        dao.searchCategory("Electronics", categories);

        dao.searchCategory("Sports", categories);

        dao.addCategory("Sports", categories);

        dao.displayCategories(categories);

        dao.displayTotalCategories(categories);

        dao.removeCategory("Stationery", categories);

        dao.displayCategories(categories);

        dao.displayTotalCategories(categories);
    }
}