package hust.soict.dsai.aims.media;
import java.util.ArrayList;
import java.util.Iterator;
import hust.soict.dsai.aims.exception.PlayerException;
public class CompactDisc extends Disc implements Playable{
    private String artist;
    private ArrayList<Track> tracks;
    public CompactDisc(String title) {
        super(title);
        this.tracks = new ArrayList<Track>();
    }
    public CompactDisc(String title, String category, String artist, float cost) {
        super(title, category, cost);
        this.artist = artist;
        this.tracks = new ArrayList<Track>();
    }
    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super(title, category, director, cost);
        this.artist = artist;
        this.tracks = new ArrayList<Track>();
    }
    public String getArtist() {
        return artist;
    }
    public void addTrack (Track trackName){
        if (!tracks.contains(trackName)) {
        tracks.add(trackName);
        System.out.println("Track" + trackName + "added.");
    } else {
        System.out.println("Track '" + trackName + "' is already in the list.");
    }
    }
    public void removeTrack (Track trackName){
        if (tracks.contains(trackName)) {
        tracks.remove(trackName);
        System.out.println("Track" + trackName + "removed.");
    } else {
        System.out.println("Track '" + trackName + "' is not in the list.");
    }
    }
    @Override
    public int getLength() {
        int sum = 0;
        for (Track track : tracks) {
            sum += track.getLength();
        }
        return sum;
    }
    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing CD: " + this.getTitle());
            Iterator<Track> iter = tracks.iterator();
            Track nextTrack;
            while (iter.hasNext()) {
                nextTrack = (Track) iter.next();
                nextTrack.play();
            }
        } else {
            throw new PlayerException("ERROR: CD length is invalid");
        }
    }
    @Override
    public String toString() {
        return "CD - " + this.getTitle() +" - " + this.getCategory() +" - " + this.getArtist() +" - " + this.getLength() +": " + this.getCost() + "$";
    }
    @Override 
    public String getPlayInfo(){
        return "";
    }
}