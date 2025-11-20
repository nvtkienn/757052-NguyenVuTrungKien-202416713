package hust.soict.dsai.aims.cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
    private int qtyOrdered = 0;
    public int getQtyOrdered() {
		return this.qtyOrdered;
	}
    public void addDigitalVideoDisc(DigitalVideoDisc disc) {
        if (qtyOrdered >= MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is already full.");
        } else {
            itemsOrdered[qtyOrdered] = disc;
            qtyOrdered += 1;
            System.out.println("The disc has been successfully added to the cart!");
            if (qtyOrdered == MAX_NUMBERS_ORDERED) {
                System.out.println("The cart is now full.");
            }
        }
    }
    public void addDigitalVideoDisc(DigitalVideoDisc[] dvdList) {
        for (DigitalVideoDisc disc : dvdList) {
            if (qtyOrdered >= MAX_NUMBERS_ORDERED) {
                System.out.println("The cart is full. Cannot add more discs.");
                return;
            }
            itemsOrdered[qtyOrdered] = disc;
            qtyOrdered++;
            System.out.println("Added disc: " + disc.getTitle());
        }
        System.out.println("All possible discs from the list have been added.");
    }

    public void addDigitalVideoDisc(DigitalVideoDisc disc1, DigitalVideoDisc disc2) {
        if (qtyOrdered >= MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is full. Cannot add any more discs.");
            return;
        }

        itemsOrdered[qtyOrdered] = disc1;
        qtyOrdered++;
        System.out.println("Added disc: " + disc1.getTitle());

        if (qtyOrdered < MAX_NUMBERS_ORDERED) {
            itemsOrdered[qtyOrdered] = disc2;
            qtyOrdered++;
            System.out.println("Added disc: " + disc2.getTitle());
        } else {
            System.out.println("The cart became full before adding the second disc.");
        }

        if (qtyOrdered == MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is now full.");
        }
    }

    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        int idx = -1;
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i] == disc) {
                idx = i;
                break;
            }
        }

        if (idx != -1) {
            for (int i = idx; i < qtyOrdered - 1; i++) {
                itemsOrdered[i] = itemsOrdered[i + 1];
            }
            itemsOrdered[qtyOrdered - 1] = null;
            qtyOrdered--;
            System.out.println("The disc has been removed.");
        } else {
            System.out.println("Cannot find the targeted disc in the cart.");
        }
    }

    public void removeDVDbyNumber(int number) {
        if (number <= 0 || number > this.qtyOrdered) {
            System.out.println("Invalid cart number. Please try again.");
            return; 
        }
        int idx = number - 1;

        System.out.println("Successfully removed '" + itemsOrdered[idx].getTitle() + "' from the cart.");

        for (int i = idx; i < this.qtyOrdered - 1; i++) {
            itemsOrdered[i] = itemsOrdered[i + 1];
        }
        
        itemsOrdered[this.qtyOrdered - 1] = null;
        this.qtyOrdered--;
    }
    public float totalCost() {
        float total = 0;
        for (int i = 0; i < qtyOrdered; i++) {
            total += itemsOrdered[i].getCost();
        }
        return total;
    }
    
    public void printCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < qtyOrdered; i++) {
            System.out.println((i + 1) + ". " + itemsOrdered[i]); 
        }
        if (qtyOrdered == 0) {
            System.out.println("The cart is empty.");
        }
        System.out.println("Total cost: " + totalCost() + "$");
        System.out.println("***************************************************");
    }
    public void searchByID(String id) {
        boolean found = false;
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i].getId().equals(id)) {
                System.out.println("Found match by ID:");
                System.out.println(itemsOrdered[i].toString());
                found = true;
                break; 
            }
        }
        if (!found) {
            System.out.println("No DVD found with ID: " + id);
        }
    }
    public void searchByTitle(String title) {
        boolean found = false;
        System.out.println("Search results for title: '" + title + "'");
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i].isMatch(title)) {
                System.out.println(itemsOrdered[i].toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No DVDs found matching that title.");
        }
    }
}
