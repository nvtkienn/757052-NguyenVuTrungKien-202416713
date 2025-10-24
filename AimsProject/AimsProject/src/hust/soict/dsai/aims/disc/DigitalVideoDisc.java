package hust.soict.dsai.aims.disc;

public class DigitalVideoDisc {
	private String title;
	private String category;
	private String director;
	private int length;
	private float cost;

	private static int nbDigitalVideoDiscs=0;
	private String id;

	public DigitalVideoDisc(String title) {
		super();
		this.title = title;
		nbDigitalVideoDiscs++; 
        this.id = String.valueOf(nbDigitalVideoDiscs); 
	}
	public DigitalVideoDisc(String title, String category, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.cost = cost;
		nbDigitalVideoDiscs++; 
        this.id = String.valueOf(nbDigitalVideoDiscs); 
	}
	public DigitalVideoDisc(String title, String category, String director, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.director = director;
		this.cost = cost;
		nbDigitalVideoDiscs++; 
        this.id = String.valueOf(nbDigitalVideoDiscs); 
	}
	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.director = director;
		this.length = length;
		this.cost = cost;
		nbDigitalVideoDiscs++; 
        this.id = String.valueOf(nbDigitalVideoDiscs); 
	}
	
	public String getTitle() {
		return title;
	}
	public String getCategory() {
		return category;
	}
	public String getDirector() {
		return director;
	}
	public int getLength() {
		return length;
	}
	public float getCost() {
		return cost;
	}
	public String getId() {
        return id;
    }
    public static int getNbDigitalVideoDiscs() {
        return nbDigitalVideoDiscs;
    }
	public void setTitle(String title) {
		this.title = title;
	}
	@Override
    public String toString() {
        String categoryStr = (this.category != null) ? this.category : "N/A";
        String directorStr = (this.director != null) ? this.director : "N/A";
        String lengthStr = (this.length > 0) ? String.valueOf(this.length) : "N/A";

        return "DVD - " + this.title + 
               " - " + categoryStr + 
               " - " + directorStr + 
               " - " + lengthStr + 
               ": " + this.cost + "$";
    }

	public boolean isMatch(String title) {
        // Handle null cases to prevent errors
        if (this.title == null || title == null) {
            return false;
        }
        // Use case-insensitive matching
        return this.title.equalsIgnoreCase(title);
    }
}

