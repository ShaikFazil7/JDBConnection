import java.util.*;

import dao.CustomerDAO;
import model.Customer;

public class Main15 {

    static CustomerDAO dao = new CustomerDAO();

    static TreeMap<Integer, Customer> customerMap =
        new TreeMap<>();

    public static void loadCustomers() {

        customerMap = dao.getAllCustomers();

        System.out.println(
            "Customer Records Loaded Successfully!"
        );
    }

    public static void displayCustomers() {

        System.out.println("\n--- ALL CUSTOMERS ---");

        for (Map.Entry<Integer, Customer> entry :
                customerMap.entrySet()) {

            System.out.println(entry.getValue());
        }
    }

    public static void searchCustomer(int id) {

        System.out.println("\n--- SEARCH CUSTOMER ---");

        if (customerMap.containsKey(id)) {

            System.out.println(
                customerMap.get(id)
            );

        } else {

            System.out.println("Customer Not Found!");
        }
    }

    public static void displayFirstCustomer() {

        System.out.println("\n--- FIRST CUSTOMER ---");

        if (!customerMap.isEmpty()) {

            int firstId = customerMap.firstKey();

            System.out.println(
                customerMap.get(firstId)
            );

        } else {

            System.out.println("No Customers Available");
        }
    }

    public static void displayLastCustomer() {

        System.out.println("\n--- LAST CUSTOMER ---");

        if (!customerMap.isEmpty()) {

            int lastId = customerMap.lastKey();

            System.out.println(
                customerMap.get(lastId)
            );

        } else {

            System.out.println("No Customers Available");
        }
    }

    public static void updatePhone(
            int id, String newPhone) {

        if (!customerMap.containsKey(id)) {

            System.out.println("Customer Not Found!");
            return;
        }

        boolean updated =
            dao.updatePhoneNumber(id, newPhone);

        if (updated) {

            // Update corresponding TreeMap object
            Customer c = customerMap.get(id);

            c.setPhoneNumber(newPhone);

            System.out.println(
                "Phone Number Updated Successfully!"
            );

        } else {

            System.out.println("Update Failed!");
        }
    }

    public static void displayTotalCustomers() {

        System.out.println(
            "\nTotal Customers: " + customerMap.size()
        );
    }

    public static void addCustomer(Customer c) {

        if (customerMap.containsKey(c.getCustomerId())) {

            System.out.println(
                "Customer ID Already Exists!"
            );

            return;
        }

        boolean inserted = dao.addCustomer(c);

        if (inserted) {

            customerMap.put(c.getCustomerId(), c);

            System.out.println(
                "Customer Added Successfully!"
            );

        } else {

            System.out.println("Insert Failed!");
        }
    }

    public static void main(String[] args) {

        loadCustomers();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println(
                "\n===== CUSTOMER CONTACT DIRECTORY ====="
            );

            System.out.println("1. Display All Customers");
            System.out.println("2. Search Customer");
            System.out.println("3. Display First Customer");
            System.out.println("4. Display Last Customer");
            System.out.println("5. Update Phone Number");
            System.out.println("6. Display Total Customers");
            System.out.println("7. Add New Customer");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    displayCustomers();
                    break;

                case 2:

                    System.out.print("Enter Customer ID: ");

                    int id = sc.nextInt();

                    searchCustomer(id);
                    break;

                case 3:

                    displayFirstCustomer();
                    break;

                case 4:

                    displayLastCustomer();
                    break;

                case 5:

                    System.out.print("Enter Customer ID: ");

                    int updateId = sc.nextInt();

                    System.out.print("Enter New Phone Number: ");

                    String phone = sc.next();

                    updatePhone(updateId, phone);
                    break;

                case 6:

                    displayTotalCustomers();
                    break;

                case 7:

                    System.out.print("Enter Customer ID: ");

                    int customerId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");

                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");

                    String phoneNumber = sc.nextLine();

                    System.out.print("Enter City: ");

                    String city = sc.nextLine();

                    Customer c = new Customer(
                        customerId,
                        name,
                        phoneNumber,
                        city
                    );

                    addCustomer(c);
                    break;

                case 0:

                    System.out.println(
                        "Exiting Application..."
                    );

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

    }
}