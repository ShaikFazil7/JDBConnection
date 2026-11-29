public interface ProductOperations {

    void addProduct(Product p);

    void viewProducts();

    void searchProduct(int productId);

    void updateProduct(Product p);

    void deleteProduct(int productId);

    void displayLowStockProducts();
}