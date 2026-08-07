public class Bill {
    private int billId;
    private Customer customer;
    private Book book;
    private int quantity;
    private double totalAmount;

    public Bill(int billId, Customer customer, Book book, int quantity, double totalAmount) {
        this.billId = billId;
        this.customer = customer;
        this.book = book;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    public int getBillId() { return billId; }
    public Customer getCustomer() { return customer; }
    public Book getBook() { return book; }
    public int getQuantity() { return quantity; }
    public double getTotalAmount() { return totalAmount; }

    public String getFormattedBill() {
        return "=======================================\n" +
                "             BOOKSHOP RECEIPT          \n" +
                "=======================================\n" +
                "Bill ID        : " + billId + "\n" +
                "Customer ID    : " + customer.getCustomerId() + "\n" +
                "Customer Name  : " + customer.getName() + "\n" +
                "Phone Number   : " + customer.getPhoneNumber() + "\n" +
                "---------------------------------------\n" +
                "Book Title     : " + book.getTitle() + "\n" +
                "Author         : " + book.getAuthor() + "\n" +
                "Unit Price     : $" + String.format("%.2f", book.getPrice()) + "\n" +
                "Quantity Bought: " + quantity + "\n" +
                "---------------------------------------\n" +
                "TOTAL AMOUNT   : $" + String.format("%.2f", totalAmount) + "\n" +
                "=======================================";
    }
}
