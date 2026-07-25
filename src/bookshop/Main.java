    package bookshop;

    import java.util.Scanner;

    public class Main {

    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    BookStore store = new BookStore();

    int choice;

    do {

    System.out.println("\n========== BOOK SHOP MANAGEMENT ==========");
    System.out.println("1. Add Book");
    System.out.println("2. View Books");
    System.out.println("3. Search Book");
    System.out.println("4. Update Book");
    System.out.println("5. Delete Book");
    System.out.println("6. Buy Book");
    System.out.println("7. Exit");
    System.out.print("Enter your choice: ");

    choice = input.nextInt();

    switch (choice) {

    case 1:

        System.out.print("Enter Book ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Book Title: ");
        String title = input.nextLine();

        System.out.print("Enter Author Name: ");
        String author = input.nextLine();

        System.out.print("Enter Book Price: ");
        double price = input.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = input.nextInt();

        Book newBook = new Book(id, title, author, price, quantity);

        store.addBook(newBook);

        break;

    case 2:

        System.out.println("\n========== BOOK LIST ==========");

        store.viewBooks();

        break;

    case 3:

        System.out.print("Enter Book ID to Search: ");
        int searchId = input.nextInt();

        Book foundBook = store.searchBook(searchId);

        if (foundBook != null) {

            System.out.println("\nBook Found:");
            foundBook.displayBook();

        } else {

            System.out.println("Book not found.");

        }

        break;

    case 4:

        System.out.print("Enter Book ID to Update: ");
        int updateId = input.nextInt();
        input.nextLine();

        System.out.print("Enter New Book Title: ");
        String newTitle = input.nextLine();

        System.out.print("Enter New Author Name: ");
        String newAuthor = input.nextLine();

        System.out.print("Enter New Price: ");
        double newPrice = input.nextDouble();

        System.out.print("Enter New Quantity: ");
        int newQuantity = input.nextInt();

        boolean updated = store.updateBook(updateId, newTitle, newAuthor, newPrice, newQuantity);

        if (updated) {
            System.out.println("Book updated successfully.");
        } else {
            System.out.println("Book not found.");
        }

        break;
    case 5:

        System.out.print("Enter Book ID to Delete: ");
        int deleteId = input.nextInt();

        boolean deleted = store.deleteBook(deleteId);

        if (deleted) {
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found.");
        }

        break;
    case 6:

        System.out.print("Enter Book ID to Buy: ");
        int buyId = input.nextInt();

        System.out.print("Enter Quantity: ");
        int buyQuantity = input.nextInt();

        Book book = store.searchBook(buyId);

        if (book != null) {

            boolean bought = store.buyBook(buyId, buyQuantity);

            if (bought) {

                input.nextLine();

                System.out.print("Enter Customer ID: ");
                int customerId = input.nextInt();
                input.nextLine();

                System.out.print("Enter Customer Name: ");
                String customerName = input.nextLine();

                System.out.print("Enter Phone Number: ");
                String phoneNumber = input.nextLine();

                Customer customer = new Customer(customerId, customerName, phoneNumber);

                double totalAmount = book.getPrice() * buyQuantity;

                Bill bill = new Bill(1, customer, book, buyQuantity, totalAmount);

                System.out.println("\nBook purchased successfully.");
                bill.displayBill();

            } else {

                System.out.println("Book not available or insufficient quantity.");

            }

        } else {

            System.out.println("Book not found.");

        }

        break;

    case 7:
        System.out.println("Thank You!");
        break;

    default:
        System.out.println("Invalid Choice!");

    }

    } while (choice != 7);

    input.close();
    }
    }