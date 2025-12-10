package hust.soict.dsai.aims.cart;
import java.util.Collections;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import hust.soict.dsai.aims.exception.LimitExceededException;

public class Cart {
    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();
    public static final int MAX_NUMBERS_ORDERED = 20;
    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
        }
    public void addMedia(Media media) throws LimitExceededException {
        if (!itemsOrdered.contains(media)) {
            itemsOrdered.add(media);
            System.out.println("The media has been added to the cart: " + media.getTitle());
        } else {
            System.out.println("The media " + media.getTitle() + " is already in the cart.");
        }
        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            throw new LimitExceededException("ERROR: The number of media has reached its limit (" + MAX_NUMBERS_ORDERED + ")");
        } 
    }
    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("The media has been removed from the cart: " + media.getTitle());
        } else {
            System.out.println("The media is not in the cart.");
        }
    }
    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }
    public void printCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).toString()); 
        }
        if (itemsOrdered.size() == 0) {
            System.out.println("The cart is empty.");
        }
        System.out.println("Total cost: " + totalCost() + "$");
        System.out.println("***************************************************");
    }
    public void searchByID(int id) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println("Found match by ID:");
                System.out.println(media.toString());
                found = true;
                break; 
            }
        }
        if (!found) {
            System.out.println("No media found with ID: " + id);
        }
    }
    public void searchByTitle(String title) {
        boolean found = false;
        System.out.println("Search results for title: '" + title + "'");
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                System.out.println(media.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No media found matching that title.");
        }
    }
    public void sortMediaByTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
        System.out.println("Cart sorted by title (then cost).");
    }
    public void sortMediaByCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
        System.out.println("Cart sorted by cost (then title).");
    }
    public Media searchMedia(String title) {
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }
    public void emptyCart() {
        itemsOrdered.clear();
    }
    public int numberDVDsInCart() {
        int count = 0;
        for (Media media : itemsOrdered) {
            if (media instanceof DigitalVideoDisc) {
                count++;
            }
        }
        return count;
    }
}