public class Order1 {

    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;
    private double totalAmount;

    public Order1(int orderId, Customer customer,
                 Product product, int quantity) {

        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;

        this.totalAmount = product.getPrice() * quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
        calculateTotal();
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        calculateTotal();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    private void calculateTotal() {

        if (product != null) {
            totalAmount = product.getPrice() * quantity;
        }
    }

    public void displayOrder() {

        System.out.println("\n----- Order Details -----");

        System.out.println("Order ID: " + orderId);

        System.out.println("Customer Name: " +
            customer.getCustomerName());

        System.out.println("Product Name: " +
            product.getProductName());

        System.out.println("Quantity: " + quantity);

        System.out.println("Total Amount: " + totalAmount);
    }
}