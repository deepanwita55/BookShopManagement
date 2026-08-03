package bookshop;

import java.util.ArrayList;

public class BookStore {


    private ArrayList<Book> bookList;

    
    public BookStore() {
        bookList = new ArrayList<>();
    }

    
    public void addBook(Book book) {

        bookList.add(book);

        System.out.println("Book added successfully.");

    }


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

    
    public Book searchBook(int bookId) {

        for (Book book : bookList) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    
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

    
    public boolean deleteBook(int bookId) {

        Book book = searchBook(bookId);

        if (book != null) {
            bookList.remove(book);
            return true;
        }

        return false;
    }

    
    public boolean buyBook(int bookId, int quantity) {

        Book book = searchBook(bookId);

        if (book != null && book.getQuantity() >= quantity) {

            book.setQuantity(book.getQuantity() - quantity);

            return true;
        }

        return false;
    }
}
