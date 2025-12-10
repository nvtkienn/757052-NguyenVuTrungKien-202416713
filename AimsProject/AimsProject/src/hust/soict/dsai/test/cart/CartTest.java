package hust.soict.dsai.test.cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.cart.*;
import hust.soict.dsai.aims.exception.LimitExceededException;
public class CartTest {
    public static void main(String[] args) throws LimitExceededException{
        Cart cart = new Cart();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King","Animation", "Roger Allers", 87, 19.95f);
        cart.addMedia(dvd1);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars","Science Fiction", "George Lucas", 87, 24.95f);
        cart.addMedia(dvd2);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin","Animation", 18.99f);
        cart.addMedia(dvd3);
        cart.printCart();
        cart.searchByID(2);
        cart.searchByID(10);
        cart.searchByTitle("Star Wars");
        cart.searchByTitle("The Lion King");
        cart.searchByTitle("aladdin");
        cart.searchByTitle("Parasite");
    }
}


