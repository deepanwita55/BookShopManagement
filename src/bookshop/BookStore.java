import java.util.ArrayList;
import java.util.List;

public class Bookstore {
private List<Book> bookList;
private List<Bill> salesHistory; // Sales History Storage

public Bookstore() {
    this.bookList = new ArrayList<>();
    this.salesHistory = new ArrayList<>();


    bookList.add(new Book(101, "Himu Amader Himu", "Humayun Ahmed", 250.0, 15));
    bookList.add(new Book(102, "Misir Ali Samagra", "Humayun Ahmed", 450.0, 10));
    bookList.add(new Book(103, "Deyal", "Humayun Ahmed", 320.0, 8));
    bookList.add(new Book(104, "Shesher Kobita", "Rabindranath Tagore", 200.0, 12));
    bookList.add(new Book(105, "Gitanjali", "Rabindranath Tagore", 180.0, 20));
    bookList.add(new Book(106, "Feluda Samagra", "Satyajit Ray", 550.0, 7));
    bookList.add(new Book(107, "Professor Shonku", "Satyajit Ray", 380.0, 14));
    bookList.add(new Book(108, "Harry Potter", "J.K. Rowling", 750.0, 5));
}

public void addBook(Book book) {
    bookList.add(book);
}

public Book searchBook(int id) {
    for (Book b : bookList) {
        if (b.getBookId() == id) {
            return b;
        }
    }
    return null;
}

public List<Book> searchByAuthor(String authorName) {
    List<Book> resultList = new ArrayList<>();
    for (Book b : bookList) {
        if (b.getAuthor().toLowerCase().contains(authorName.toLowerCase())) {
            resultList.add(b);
        }
    }
    return resultList;
}

public List<Book> searchByTitle(String title) {
    List<Book> resultList = new ArrayList<>();
    for (Book b : bookList) {
        if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
            resultList.add(b);
        }
    }
    return resultList;
}

public boolean updateBook(int id, String title, String author, double price, int quantity) {
    Book book = searchBook(id);
    if (book != null) {
        book.setTitle(title);
        book.setAuthor(author);
        book.setPrice(price);
        book.setQuantity(quantity);
        return true;
    }
    return false;
}

public boolean deleteBook(int id) {
    Book book = searchBook(id);
    if (book != null) {
        bookList.remove(book);
        return true;
    }
    return false;
}

public boolean buyBook(int buyId, int buyQuantity) {
    Book book = searchBook(buyId);
    if (book != null && buyQuantity > 0 && book.getQuantity() >= buyQuantity) {
        book.setQuantity(book.getQuantity() - buyQuantity);
        return true;
    }
    return false;
}


public void recordSale(Bill bill) {
    salesHistory.add(bill);
}

public List<Bill> getSalesHistory() {
    return salesHistory;
}

public double getTotalRevenue() {
    double total = 0;
    for (Bill bill : salesHistory) {
        total += bill.getTotalAmount();
    }
    return total;
}

public int getTotalBooksSold() {
    int totalQty = 0;
    for (Bill bill : salesHistory) {
        totalQty += bill.getQuantity();
    }
    return totalQty;
}

public List<Book> getBookList() {
    return bookList;
}
}
