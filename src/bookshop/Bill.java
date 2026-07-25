package bookshop;

public class Bill {

    // Attributes
    private int billId;
    private Customer customer;
    private Book book;
    private int quantity;
    private double totalAmount;

    // Default Constructor
    public Bill() {

    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    // Parameterized Constructor
    public Bill(int billId, Customer customer, Book book, int quantity, double totalAmount) {

        this.billId = billId;
        this.customer = customer;
        this.book = book;
        this.quantity = quantity;
        this.totalAmount = totalAmount;

    }

    // Display Bill
    public void displayBill() {

        System.out.println("\n========== BILL ==========");

        System.out.println("Bill ID : " + billId);
        System.out.println("Customer : " + customer.getCustomerName());
        System.out.println("Phone Number : " + customer.getPhoneNumber());
        System.out.println("Book : " + book.getTitle());
        System.out.println("Quantity : " + quantity);
        System.out.println("Total Amount : " + totalAmount);

        System.out.println("==========================");

    }
}