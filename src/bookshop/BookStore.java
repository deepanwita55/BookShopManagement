package bookshop;

import java.util.ArrayList;

public class BookStore {

    // ArrayList to store books
    private ArrayList<Book> bookList;

    // Default Constructor
    public BookStore() {
        bookList = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {

        bookList.add(book);

        System.out.println("Book added successfully.");

    }

    // View All Books
    public void viewBooks() {

        if (bookList.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : bookList) {
            book.displayBook();
            System.out.println("----------------------");
        }
    }

    // Search Book
    public Book searchBook(int bookId) {

        for (Book book : bookList) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // Update Book
    public boolean updateBook(int bookId, String title, String author, double price, int quantity) {

        Book book = searchBook(bookId);

        if (book != null) {

            book.setTitle(title);
            book.setAuthor(author);
            book.setPrice(price);
            book.setQuantity(quantity);

            return true;
        }

        return false;
    }

    // Delete Book
    public boolean deleteBook(int bookId) {

        Book book = searchBook(bookId);

        if (book != null) {
            bookList.remove(book);
            return true;
        }

        return false;
    }

    // Buy Book
    public boolean buyBook(int bookId, int quantity) {

        Book book = searchBook(bookId);

        if (book != null && book.getQuantity() >= quantity) {

            book.setQuantity(book.getQuantity() - quantity);

            return true;
        }

        return false;
    }
}