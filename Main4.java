public class Main4 {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product(
            101, "Laptop", "Electronics", 50000, 5
        );

        Product p2 = new Product(
            102, "Mobile", "Electronics", 20000, 15
        );

        Product p3 = new Product(
            103, "Keyboard", "Accessories", 1500, 8
        );

        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);

        dao.viewProducts();

        dao.searchProduct(101);

        Product p4 = new Product(
            101, "Dell Laptop", "Electronics", 55000, 20
        );

        dao.updateProduct(p4);

        dao.deleteProduct(102);

        dao.displayLowStockProducts();

        System.out.println("\nFinal Product List:");

        dao.viewProducts();
    }
}