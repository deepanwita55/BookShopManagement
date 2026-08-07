import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookshopGUI extends JFrame {

private Bookstore store = new Bookstore();


private JTextField txtId, txtTitle, txtAuthor, txtPrice, txtQuantity;
private JTable bookTable;
private DefaultTableModel tableModel;


private JPanel inputPanel, buttonPanel;
private Font currentFont = new Font("SansSerif", Font.PLAIN, 14);
private Color currentBgColor = new Color(245, 245, 245);
private Color currentFgColor = Color.BLACK;

public BookshopGUI() {
setTitle("Book Shop Management System");
setSize(1000, 650);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);
setLayout(new BorderLayout(10, 10));

createMenuBar();

inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
inputPanel.setBorder(BorderFactory.createTitledBorder("Book Details"));

inputPanel.add(new JLabel("Book ID:"));
txtId = new JTextField();
inputPanel.add(txtId);

inputPanel.add(new JLabel("Title:"));
txtTitle = new JTextField();
inputPanel.add(txtTitle);

inputPanel.add(new JLabel("Author:"));
txtAuthor = new JTextField();
inputPanel.add(txtAuthor);

inputPanel.add(new JLabel("Price:"));
txtPrice = new JTextField();
inputPanel.add(txtPrice);

inputPanel.add(new JLabel("Quantity:"));
txtQuantity = new JTextField();
inputPanel.add(txtQuantity);

add(inputPanel, BorderLayout.NORTH);
String[] columnNames = {"Book ID", "Title", "Author", "Price", "Quantity"};
tableModel = new DefaultTableModel(columnNames, 0);
bookTable = new JTable(tableModel);
JScrollPane scrollPane = new JScrollPane(bookTable);
add(scrollPane, BorderLayout.CENTER);
buttonPanel = new JPanel(new FlowLayout());

JButton btnAdd = new JButton("Add Book");
JButton btnSearch = new JButton("Search Book");
JButton btnShowAll = new JButton("Show All Books");
JButton btnUpdate = new JButton("Update Book");
JButton btnDelete = new JButton("Delete Book");
JButton btnBuy = new JButton("Buy Book");
JButton btnSalesReport = new JButton("Sales Report");

buttonPanel.add(btnAdd);
buttonPanel.add(btnSearch);
buttonPanel.add(btnShowAll);
buttonPanel.add(btnUpdate);
buttonPanel.add(btnDelete);
buttonPanel.add(btnBuy);
buttonPanel.add(btnSalesReport);

add(buttonPanel, BorderLayout.SOUTH);


btnAdd.addActionListener(e -> {
try {
int id = Integer.parseInt(txtId.getText().trim());
String title = txtTitle.getText().trim();
String author = txtAuthor.getText().trim();
double price = Double.parseDouble(txtPrice.getText().trim());
int quantity = Integer.parseInt(txtQuantity.getText().trim());

if (store.searchBook(id) != null) {
    JOptionPane.showMessageDialog(this, "Book ID already exists!");
    return;
}

Book book = new Book(id, title, author, price, quantity);
store.addBook(book);
refreshTable();
clearInputFields();
JOptionPane.showMessageDialog(this, "Book added successfully.");
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, "Please enter valid numerical values for ID, Price, and Quantity.");
}
});

btnSearch.addActionListener(e -> {
String[] options = {"Search by Author Name", "Search by Book Title", "Search by Book ID"};
int choice = JOptionPane.showOptionDialog(
    this, "How would you like to search?", "Search Options",
    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]
);

if (choice == 0) {
String author = JOptionPane.showInputDialog(this, "Enter Author Name (e.g., Humayun, Tagore, Ray):");
if (author != null && !author.trim().isEmpty()) {
    List<Book> foundBooks = store.searchByAuthor(author.trim());
    if (!foundBooks.isEmpty()) {
        populateTableWithList(foundBooks);
        JOptionPane.showMessageDialog(this, foundBooks.size() + " book(s) found by author: " + author);
    } else {
        JOptionPane.showMessageDialog(this, "No books found for author: " + author);
    }
}
} else if (choice == 1) {
String title = JOptionPane.showInputDialog(this, "Enter Book Title (e.g., Himu, Feluda, Harry):");
if (title != null && !title.trim().isEmpty()) {
    List<Book> foundBooks = store.searchByTitle(title.trim());
    if (!foundBooks.isEmpty()) {
        populateTableWithList(foundBooks);
        JOptionPane.showMessageDialog(this, foundBooks.size() + " book(s) found matching title: " + title);
    } else {
        JOptionPane.showMessageDialog(this, "No books found matching title: " + title);
    }
 }
 } else if (choice == 2) {
  try {
    String idStr = JOptionPane.showInputDialog(this, "Enter Book ID to Search:");
    if (idStr != null && !idStr.trim().isEmpty()) {
        int id = Integer.parseInt(idStr.trim());
        Book book = store.searchBook(id);
    if (book != null) {
            txtId.setText(String.valueOf(book.getBookId()));
            txtTitle.setText(book.getTitle());
            txtAuthor.setText(book.getAuthor());
            txtPrice.setText(String.valueOf(book.getPrice()));
            txtQuantity.setText(String.valueOf(book.getQuantity()));
            JOptionPane.showMessageDialog(this, "Book found and details populated into input fields.");
        } else {
            JOptionPane.showMessageDialog(this, "Book ID not found.");
        }
    }
 } catch (NumberFormatException ex) {
     JOptionPane.showMessageDialog(this, "Invalid Book ID input.");
  }
 }
  });

 btnShowAll.addActionListener(e -> refreshTable());

 btnUpdate.addActionListener(e -> {
 try {
     int id = Integer.parseInt(txtId.getText().trim());
  String title = txtTitle.getText().trim();
String author = txtAuthor.getText().trim();
double price = Double.parseDouble(txtPrice.getText().trim());
int quantity = Integer.parseInt(txtQuantity.getText().trim());

boolean updated = store.updateBook(id, title, author, price, quantity);
if (updated) {
    refreshTable();
    clearInputFields();
    JOptionPane.showMessageDialog(this, "Book updated successfully.");
} else {
    JOptionPane.showMessageDialog(this, "Book ID not found.");
}
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, "Please fill out all fields properly.");
}
});

btnDelete.addActionListener(e -> {
try {
String idStr = JOptionPane.showInputDialog(this, "Enter Book ID to Delete:");
if (idStr != null && !idStr.trim().isEmpty()) {
    int id = Integer.parseInt(idStr.trim());
    boolean deleted = store.deleteBook(id);
    if (deleted) {
        refreshTable();
        clearInputFields();
        JOptionPane.showMessageDialog(this, "Book deleted successfully.");
    } else {
        JOptionPane.showMessageDialog(this, "Book not found.");
    }
}
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, "Invalid ID input.");
}
});

btnBuy.addActionListener(e -> {
try {
String idStr = JOptionPane.showInputDialog(this, "Enter Book ID to Buy:");
if (idStr == null || idStr.trim().isEmpty()) return;
int buyId = Integer.parseInt(idStr.trim());

Book book = store.searchBook(buyId);
if (book == null) {
    JOptionPane.showMessageDialog(this, "Book not found.");
    return;
}

String qtyStr = JOptionPane.showInputDialog(this, "Enter Quantity to Buy:");
if (qtyStr == null || qtyStr.trim().isEmpty()) return;
int buyQuantity = Integer.parseInt(qtyStr.trim());

if (store.buyBook(buyId, buyQuantity)) {
    int customerId = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Customer ID:"));
    String customerName = JOptionPane.showInputDialog(this, "Enter Customer Name:");
    String phoneNumber = JOptionPane.showInputDialog(this, "Enter Phone Number:");

    Customer customer = new Customer(customerId, customerName, phoneNumber);
    double totalAmount = book.getPrice() * buyQuantity;

    int billId = store.getSalesHistory().size() + 1;
    Bill bill = new Bill(billId, customer, book, buyQuantity, totalAmount);


    store.recordSale(bill);

    refreshTable();
    JOptionPane.showMessageDialog(this, bill.getFormattedBill(), "Purchase Successful - Receipt", JOptionPane.INFORMATION_MESSAGE);
} else {
    JOptionPane.showMessageDialog(this, "Book not available or insufficient quantity.");
}
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, "Invalid input value provided.");
}
});

btnSalesReport.addActionListener(e -> openSalesReportDialog());

refreshTable();
applyTheme(getContentPane(), currentBgColor, currentFgColor, currentFont);
}

private void openSalesReportDialog() {
JDialog reportDialog = new JDialog(this, "Sales History & Revenue Report", true);
reportDialog.setSize(800, 450);
reportDialog.setLocationRelativeTo(this);
reportDialog.setLayout(new BorderLayout(10, 10));

String[] columns = {"Bill ID", "Customer Name", "Phone", "Book Title", "Qty Sold", "Total Amount ($)"};
DefaultTableModel reportModel = new DefaultTableModel(columns, 0);

for (Bill bill : store.getSalesHistory()) {
reportModel.addRow(new Object[]{
    bill.getBillId(),
    bill.getCustomer().getName(),
    bill.getCustomer().getPhoneNumber(),
    bill.getBook().getTitle(),
    bill.getQuantity(),
    String.format("%.2f", bill.getTotalAmount())
});
}

JTable reportTable = new JTable(reportModel);
reportTable.setFont(currentFont);
reportTable.setRowHeight(25);


JPanel summaryPanel = new JPanel(new GridLayout(1, 2, 10, 10));
summaryPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
summaryPanel.setBackground(new Color(230, 240, 250));

JLabel lblBooksSold = new JLabel("Total Books Sold: " + store.getTotalBooksSold());
lblBooksSold.setFont(new Font("SansSerif", Font.BOLD, 15));

JLabel lblTotalRevenue = new JLabel("Total Revenue Earned: $" + String.format("%.2f", store.getTotalRevenue()));
lblTotalRevenue.setFont(new Font("SansSerif", Font.BOLD, 15));
lblTotalRevenue.setForeground(new Color(0, 120, 0));

summaryPanel.add(lblBooksSold);
summaryPanel.add(lblTotalRevenue);

reportDialog.add(new JScrollPane(reportTable), BorderLayout.CENTER);
reportDialog.add(summaryPanel, BorderLayout.SOUTH);

reportDialog.setVisible(true);
}

private void createMenuBar() {
JMenuBar menuBar = new JMenuBar();
JMenu appearanceMenu = new JMenu("Appearance / Settings");

JMenuItem itemColor = new JMenuItem("Change Background Color");
itemColor.addActionListener(e -> {
Color chosenColor = JColorChooser.showDialog(this, "Select Background Color", currentBgColor);
if (chosenColor != null) {
currentBgColor = chosenColor;
applyTheme(getContentPane(), currentBgColor, currentFgColor, currentFont);
}
});

JMenuItem itemFont = new JMenuItem("Change Font Style & Size");
itemFont.addActionListener(e -> openFontSelectionDialog());

JMenuItem itemToggleDark = new JMenuItem("Toggle Dark / Light Mode");
itemToggleDark.addActionListener(e -> {
if (currentBgColor.getRGB() == Color.DARK_GRAY.getRGB()) {
currentBgColor = new Color(245, 245, 245);
currentFgColor = Color.BLACK;
} else {
currentBgColor = Color.DARK_GRAY;
currentFgColor = Color.WHITE;
}
applyTheme(getContentPane(), currentBgColor, currentFgColor, currentFont);
});

appearanceMenu.add(itemColor);
appearanceMenu.add(itemFont);
appearanceMenu.addSeparator();
appearanceMenu.add(itemToggleDark);

menuBar.add(appearanceMenu);
setJMenuBar(menuBar);
}

private void openFontSelectionDialog() {
String[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
String chosenFont = (String) JOptionPane.showInputDialog(
this, "Select Font Family:", "Font Chooser",
JOptionPane.PLAIN_MESSAGE, null, fonts, currentFont.getFamily());

if (chosenFont != null) {
String sizeStr = JOptionPane.showInputDialog(this, "Enter Font Size (e.g. 12, 14, 16, 18):", String.valueOf(currentFont.getSize()));
try {
int size = Integer.parseInt(sizeStr);
currentFont = new Font(chosenFont, Font.PLAIN, size);
applyTheme(getContentPane(), currentBgColor, currentFgColor, currentFont);
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, "Invalid font size!");
}
}
}

private void applyTheme(Container container, Color bg, Color fg, Font font) {
if (bg != null) container.setBackground(bg);

for (Component comp : container.getComponents()) {
if (font != null) {
comp.setFont(font);
}

if (comp instanceof JPanel) {
comp.setBackground(bg);
applyTheme((Container) comp, bg, fg, font);
} else if (comp instanceof JLabel || comp instanceof JButton) {
if (fg != null) comp.setForeground(fg);
} else if (comp instanceof JTable) {
JTable table = (JTable) comp;
table.setFont(font);
table.setRowHeight(font.getSize() + 10);
table.getTableHeader().setFont(font.deriveFont(Font.BOLD));
} else if (comp instanceof JScrollPane) {
applyTheme((Container) comp, bg, fg, font);
}
}
repaint();
revalidate();
}

private void refreshTable() {
populateTableWithList(store.getBookList());
}

private void populateTableWithList(List<Book> list) {
tableModel.setRowCount(0);
for (Book b : list) {
tableModel.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(), b.getPrice(), b.getQuantity()});
}
}

private void clearInputFields() {
txtId.setText("");
txtTitle.setText("");
txtAuthor.setText("");
txtPrice.setText("");
txtQuantity.setText("");
}

public static void main(String[] args) {
SwingUtilities.invokeLater(() -> new BookshopGUI().setVisible(true));
}
}
