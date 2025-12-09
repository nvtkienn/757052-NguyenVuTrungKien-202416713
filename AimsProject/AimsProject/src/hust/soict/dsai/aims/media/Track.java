package hust.soict.dsai.aims.media;

public class Track implements Playable {
    private String title;
    private int length;
    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }
    public String getTitle(){
        return title;
    }
    public int getLength(){
        return length;
    }
    @Override
    public void play() {
        System.out.println("Playing Track: " + this.getTitle());
        System.out.println("Track length: " + this.getLength());
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Track)) {
            return false;
        }
        Track otherTrack = (Track) o;
        boolean isTitleEqual = (this.title != null) ? this.title.equals(otherTrack.title) : otherTrack.title == null;
        boolean isLengthEqual = (this.length == otherTrack.length);
        return isTitleEqual && isLengthEqual;
    }
    @Override 
    public String getPlayInfo(){
        return "";
    }
}
