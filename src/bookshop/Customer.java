package bookshop;

public class Customer {

    // Attributes
    private int customerId;
    private String customerName;
    private String phoneNumber;

    // Default Constructor
    public Customer() {

    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Parameterized Constructor
    public Customer(int customerId, String customerName, String phoneNumber) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;

    }

    // Display Method
    public void displayCustomer() {

        System.out.println("Customer ID : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Phone Number : " + phoneNumber);

    }
}



