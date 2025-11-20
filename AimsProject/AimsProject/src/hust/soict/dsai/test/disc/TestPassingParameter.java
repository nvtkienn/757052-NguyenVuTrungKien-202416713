package hust.soict.dsai.test.disc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class TestPassingParameter {

	public static void main(String[] args) {
		DigitalVideoDisc jungleDVD = new DigitalVideoDisc("Jungle");
		DigitalVideoDisc cinderellaDVD = new DigitalVideoDisc("Cinderella");
		DigitalVideoDisc[] dvds = new DigitalVideoDisc[] {jungleDVD, cinderellaDVD};
		swap(jungleDVD,cinderellaDVD);
		System.out.println("jungle dvd title:" + jungleDVD.getTitle());
		System.out.println("cinderella dvd title:" + cinderellaDVD.getTitle());

		System.out.println("Real, updated swap. Before swap:");
        System.out.println("Array[0] (jungleDVD): " + dvds[0].getTitle());
        System.out.println("Array[1] (cinderellaDVD): " + dvds[1].getTitle());
		realswap(dvds, 0, 1);
        System.out.println("\nAfter Swap");
        System.out.println("Array[0]: " + dvds[0].getTitle()); 
        System.out.println("Array[1]: " + dvds[1].getTitle()); 
	}

	public static void realswap(DigitalVideoDisc[] dvds, int index1, int index2) {
        if (dvds == null || index1 < 0 || index2 < 0 || index1 >= dvds.length || index2 >= dvds.length) {
            return;
        }
        DigitalVideoDisc tmp = dvds[index1];
        dvds[index1] = dvds[index2];
        dvds[index2] = tmp;
    }
	public static void swap(Object o1, Object o2) {
		Object tmp = o1;
		o1=o2;
		o2=tmp;
	}
	
	public static void changeTitle(DigitalVideoDisc dvd, String title) {
		String oldTitle = dvd.getTitle();
		dvd.setTitle(title);
		dvd = new DigitalVideoDisc(oldTitle);
	}
}

