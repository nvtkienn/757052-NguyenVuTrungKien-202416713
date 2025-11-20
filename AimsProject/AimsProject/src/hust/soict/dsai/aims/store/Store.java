package hust.soict.dsai.aims.store;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
public class Store {
    public static final int MAX_ITEMS_IN_STORE = 10000;
    private DigitalVideoDisc itemsInStore[] = new DigitalVideoDisc[MAX_ITEMS_IN_STORE];
    private int qtyInStore = 0;
    public void addDVD(DigitalVideoDisc disc) {
        if (qtyInStore >= MAX_ITEMS_IN_STORE) {
            System.out.println("The store is full. Cannot add the disc: " + disc.getTitle());
        } else {
            itemsInStore[qtyInStore] = disc;
            qtyInStore++;
            System.out.println("Successfully added '" + disc.getTitle() + "' to the store.");
        }
    }
    public void removeDVD(DigitalVideoDisc disc) {
        int index = -1;
        for (int i = 0; i < qtyInStore; i++) {
            if (itemsInStore[i] == disc) { 
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Error: Could not find the disc '" + disc.getTitle() + "' in the store.");
        } else {
            for (int i = index; i < qtyInStore - 1; i++) {
                itemsInStore[i] = itemsInStore[i + 1];
            }
            itemsInStore[qtyInStore - 1] = null;
            qtyInStore--;
            System.out.println("Successfully removed '" + disc.getTitle() + "' from the store.");
        }
    }
    public void printStore() {
        if (qtyInStore == 0) {
            System.out.println("The store is currently empty.");
        } else {
            for (int i = 0; i < qtyInStore; i++) {
                System.out.println((i + 1) + ". " + itemsInStore[i].toString());
            }
        }

    }
}

