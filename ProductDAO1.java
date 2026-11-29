import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashSet;

public class ProductDAO1 {

    public HashSet<String> getAllCategories() {

        HashSet<String> categories = new HashSet<>();

        String query = "SELECT * FROM products";

        try {

            Connection con = DBConnection13.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Product2 p = new Product2(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price")
                );

                categories.add(p.getCategory());
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return categories;
    }

    public void displayCategories(HashSet<String> categories) {

        System.out.println("\n----- Unique Product Categories -----");

        if (categories.isEmpty()) {

            System.out.println("No categories available!");
            return;
        }

        for (String category : categories) {

            System.out.println(category);
        }
    }

    public void searchCategory(String category,
                               HashSet<String> categories) {

        if (categories.contains(category)) {

            System.out.println(category + " category exists!");

        } else {

            System.out.println(category + " category does not exist!");
        }
    }

    public void addCategory(String category,
                            HashSet<String> categories) {

        if (categories.add(category)) {

            System.out.println("Category added successfully!");

        } else {

            System.out.println("Category already exists!");
        }
    }

    public void removeCategory(String category,
                               HashSet<String> categories) {

        if (categories.remove(category)) {

            System.out.println("Category removed successfully!");

        } else {

            System.out.println("Category not found!");
        }
    }

    public void displayTotalCategories(HashSet<String> categories) {

        System.out.println(
            "\nTotal Number of Unique Categories: " + categories.size()
        );
    }
}