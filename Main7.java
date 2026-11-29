public class Main7 {

    public static void main(String[] args) {

        OrderDAO dao = new OrderDAO();

        Customer c1 = new Customer(
            101, "Rahul", "rahul@gmail.com", "9876543210"
        );

        Customer c2 = new Customer(
            102, "Priya", "priya@gmail.com", "9876543211"
        );

        Product1 p1 = new Product1(
            201, "Laptop", 50000
        );

        Product1 p2 = new Product1(
            202, "Mobile", 20000
        );

        dao.insertCustomer(c1);
        dao.insertCustomer(c2);

        dao.insertProduct(p1);
        dao.insertProduct(p2);

        Order o1 = new Order(
            301, c1, p1, 2
        );

        Order o2 = new Order(
            302, c2, p2, 1
        );

        Order o3 = new Order(
            303, c1, p2, 3
        );

        o1.displayOrder();
        o2.displayOrder();
        o3.displayOrder();

        dao.createOrder(o1);
        dao.createOrder(o2);
        dao.createOrder(o3);

        dao.displayOrders();

        dao.searchOrder(301);
    }
}