package hust.soict.dsai.aims;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.LimitExceededException;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.store.Store;
import java.util.Scanner;
public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws PlayerException, LimitExceededException {
        initStore(); 
        int choice;
        do {
            showMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1: 
                    storeMenuLoop();
                    break;
                case 2: 
                    updateStoreMenu();
                    break;
                case 3: 
                    cartMenuLoop();
                    break;
                case 0: 
                    System.out.println("Exiting Application. Goodbye!");
                    break;
                default: 
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
        scanner.close();
    }
    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3: ");
    }
    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3-4: ");
    }
    public static void mediaDetailsMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2: ");
    }
    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3-4-5: ");
    }
    public static void storeMenuLoop() throws LimitExceededException, PlayerException {
        store.printStore();
        int choice;
        do {
            storeMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1: 
                    seeMediaDetails();
                    break;
                case 2: 
                    addMediaToCartFromStore();
                    break;
                case 3: 
                    playMediaFromStore();
                    break;
                case 4: 
                    cartMenuLoop();
                    break;
                case 0:
                    System.out.println("Back to main menu.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
    public static void seeMediaDetails() throws LimitExceededException, PlayerException {
        System.out.print("Enter the title of the media: ");
        String title = scanner.nextLine();
        Media media = store.searchMedia(title);

        if (media != null) {
            System.out.println(media.toString());
            mediaDetailsMenuLoop(media);
        } else {
            System.out.println("Media not found.");
        }
    }
    public static void mediaDetailsMenuLoop(Media media) throws LimitExceededException, PlayerException {
        int choice;
        do {
            mediaDetailsMenu();
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    cart.addMedia(media);
                    if (media instanceof DigitalVideoDisc) {
                        System.out.println("Number of DVDs in current cart: " + cart.numberDVDsInCart());
                    }
                    break;
                case 2:
                    if (media instanceof Playable) {
                        ((Playable) media).play();
                    } else {
                        System.out.println("This media (" + media.getClass().getSimpleName() + ") cannot be played.");
                    }
                    break;
                case 0:
                    System.out.println("Back to store menu.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
    public static void addMediaToCartFromStore() throws LimitExceededException {
        System.out.print("Enter the title of the media to add: ");
        String title = scanner.nextLine();
        Media media = store.searchMedia(title);
                if (media != null) {
            cart.addMedia(media);
            if (media instanceof DigitalVideoDisc) {
                System.out.println("Number of DVDs in current cart: " + cart.numberDVDsInCart());
            }
        } else {
            System.out.println("Media not found in store.");
        }
    }
    public static void playMediaFromStore() throws PlayerException {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine();
        Media media = store.searchMedia(title);
                if (media != null) {
            if (media instanceof Playable) {
                ((Playable) media).play();
            } else {
                System.out.println("This media cannot be played.");
            }
        } else {
            System.out.println("Media not found.");
        }
    }
    public static void updateStoreMenu() {
        System.out.println("1. Add new media to store");
        System.out.println("2. Remove media from store");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Enter title: ");
            String title = scanner.nextLine();
            System.out.print("Enter category: ");
            String cat = scanner.nextLine();
            System.out.print("Enter cost: ");
            float cost = scanner.nextFloat();
            store.addMedia(new Book(title, cat, cost));
        } else if (choice == 2) {
            System.out.print("Enter title to remove: ");
            String title = scanner.nextLine();
            Media m = store.searchMedia(title);
            if (m != null) {
                store.removeMedia(m);
            } else {
                System.out.println("Media not found.");
            }
        }
    }
    public static void cartMenuLoop() throws PlayerException {
        cart.printCart();
        int choice;
        do {
            cartMenu();
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: 
                    filterCart();
                    break;
                case 2: // Sort
                    sortCart();
                    break;
                case 3: 
                    removeFromCart();
                    break;
                case 4: 
                    playMediaFromCart();
                    break;
                case 5: 
                    System.out.println("Order placed! Thank you for shopping.");
                    cart.emptyCart();
                    break;
                case 0:
                    System.out.println("Back to previous menu.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
    public static void filterCart() {
        System.out.println("1. Filter by ID");
        System.out.println("2. Filter by Title");
        System.out.print("Choose: ");
        int opt = scanner.nextInt();
        scanner.nextLine();
        if (opt == 1) {
            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            cart.searchByID(id);
        } else if (opt == 2) {
            System.out.print("Enter Title: ");
            String title = scanner.nextLine();
            cart.searchByTitle(title);
        }
    }
    public static void sortCart() {
        System.out.println("1. Sort by Title");
        System.out.println("2. Sort by Cost");
        System.out.print("Choose: ");
        int opt = scanner.nextInt();
        scanner.nextLine();
        if (opt == 1) {
            cart.sortMediaByTitle();
        } else if (opt == 2) {
            cart.sortMediaByCost();
        }
        cart.printCart();
    }
    public static void removeFromCart() {
        System.out.print("Enter title to remove: ");
        String title = scanner.nextLine();
        Media m = cart.searchMedia(title);
        if (m != null) {
            cart.removeMedia(m);
        } else {
            System.out.println("Media not found in cart.");
        }
    }
    public static void playMediaFromCart() throws PlayerException {
        System.out.print("Enter title to play: ");
        String title = scanner.nextLine();
        Media m = cart.searchMedia(title);
        if (m != null) {
            if (m instanceof Playable) {
                ((Playable) m).play();
            } else {
                System.out.println("This media cannot be played.");
            }
        } else {
            System.out.println("Media not found in cart.");
        }
    }
    public static void initStore() {
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 121, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin", "Animation", "John Musker", 90, 18.99f));
        store.addMedia(new CompactDisc("Thriller", "Pop", "Michael Jackson", 15.50f));
        store.addMedia(new Book("The Alchemist", "Fiction", 12.50f));
    }
}