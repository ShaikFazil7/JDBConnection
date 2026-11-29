public class Product3 {

    int productId;
    String productName;
    double price;
    int stockQuantity;

    public Product3(int productId, String productName,
                   double price, int stockQuantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void display() {
        System.out.println(productId + "\t" +productName + "\t" +price + "\t" + stockQuantity);
    }
}