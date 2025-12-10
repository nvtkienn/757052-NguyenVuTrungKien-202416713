package hust.soict.dsai.test.store;
import hust.soict.dsai.aims.store.*;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
public class StoreTest {
    public static void main(String[] args) {
        Store myStore = new Store();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 89, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation", "John Musker", 90, 18.99f);
        myStore.addMedia(dvd1);
        myStore.addMedia(dvd2);
        myStore.addMedia(dvd3);
        myStore.addMedia(dvd1); 
        myStore.printStore();
        myStore.removeMedia(dvd2);
        myStore.printStore();
        myStore.removeMedia(dvd2);
        myStore.removeMedia(dvd3);
        myStore.printStore();
    }
}


