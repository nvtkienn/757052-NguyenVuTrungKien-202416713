package hust.soict.dsai.aims.screen;
import javax.swing.*;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.store.Store;

public class AddBookToStoreScreen extends AddItemsToStoreScreen {
    private JTextField tfAuthors;
    public AddBookToStoreScreen(Store store, Cart cart) {
        super(store, cart);
        setTitle("Add book to store");
    }
    @Override
    protected void addSpecificFields(JPanel center) {
        center.add(new JLabel("Authors:"));
        tfAuthors = new JTextField();
        center.add(tfAuthors);
    }
    @Override
    protected void addItemToStore() {
        Book book = new Book(getTitle(), getTitle(), getDefaultCloseOperation());
        book.setTitle(tfTitle.getText());
        book.setCategory(tfCategory.getText());
        try {
            book.setCost(Float.parseFloat(tfCost.getText()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String authorsText = tfAuthors.getText();
        if (authorsText != null && !authorsText.isEmpty()) {
            String[] authors = authorsText.split(",");
            for (String author : authors) {
                book.addAuthor(author.trim());
            }
        }
        store.addMedia(book);
        JOptionPane.showMessageDialog(this, "Book added successfully");
        tfTitle.setText("");
        tfCategory.setText("");
        tfCost.setText("");
        tfAuthors.setText("");
    }
}