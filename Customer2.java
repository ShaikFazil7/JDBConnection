
public class Customer2 {

    private int customerId;
    private String customerName;
    private String phoneNumber;
    private String city;

    public Customer2(int customerId,
                    String customerName,
                    String phoneNumber,
                    String city) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.city = city;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {

        return "Customer ID: " + customerId +" | Name: " + customerName + " | Phone: " + phoneNumber + " | City: " + city;
    }
}