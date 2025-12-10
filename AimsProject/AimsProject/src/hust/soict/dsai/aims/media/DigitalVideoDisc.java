package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {
	private String director;
	private int length;
	private static int nbDigitalVideoDiscs=0;
	public DigitalVideoDisc(String title) {
		super();
		this.setTitle(title);
		nbDigitalVideoDiscs++; 
        this.setId(nbDigitalVideoDiscs);
	}
	public DigitalVideoDisc(String title, String category, float cost) {
		super();
		this.setTitle(title);
		this.setCategory(category);
		this.setCost(cost);
		nbDigitalVideoDiscs++; 
        this.setId(nbDigitalVideoDiscs); 
	}
	public DigitalVideoDisc(String title, String category, String director, float cost) {
		super();
		this.setTitle(title);
		this.setCategory(category);
		this.director = director;
		this.setCost(cost);
		nbDigitalVideoDiscs++; 
        this.setId(nbDigitalVideoDiscs); 
	}
	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super();
		this.setTitle(title);
		this.setCategory(category);
		this.director = director;
		this.length = length;
		this.setCost(cost);
		nbDigitalVideoDiscs++; 
        this.setId(nbDigitalVideoDiscs); 
	}
	public String getDirector() {
		return director;
	}
	public int getLength() {
		return length;
	}
    public static int getNbDigitalVideoDiscs() {
        return nbDigitalVideoDiscs;
    }
	@Override
    public String toString() {
        String categoryStr = (this.getCategory() != null) ? this.getCategory() : "N/A";
		String titleStr = this.getTitle(); 
        String directorStr = (this.director != null) ? this.director : "N/A";
        String lengthStr = (this.length > 0) ? String.valueOf(this.length) : "N/A";

        return "DVD - " + titleStr +  " - " + categoryStr + " - " + directorStr + " - " + lengthStr + ": " + this.getCost() + "$";
    }
	public boolean isMatch(String title) {
        if (this.getTitle() == null || title == null) {
            return false;
        }
        return this.getTitle().equalsIgnoreCase(title);
    }
	@Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing DVD: " + this.getTitle());
            System.out.println("DVD length: " + this.getLength());
        } else {
            throw new PlayerException("DVD length is invalid");
        }
	}
	@Override 
    public String getPlayInfo(){
        return "";
    }
}

