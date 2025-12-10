package hust.soict.dsai.aims.media;
import java.util.ArrayList;
import java.util.List;
public class Book extends Media {
    private List<String> authors = new ArrayList<String>();
    public Book(String title, String category, float cost) {
        super(title, category, cost);
    }
    public Book() {
        //TODO Auto-generated constructor stub
    }
    public void addAuthor (String authorName){
        if (!authors.contains(authorName)) {
        authors.add(authorName);
        System.out.println("Author" + authorName + "added.");
    } else {
        System.out.println("Author '" + authorName + "' is already in the list.");
    }
    }
    public void removeAuthor (String authorName){
        if (authors.contains(authorName)) {
        authors.remove(authorName);
        System.out.println("Author" + authorName + "removed.");
    } else {
        System.out.println("Author '" + authorName + "' is not in the list.");
    }
}   
    @Override
    public String toString() {
        return "Book - " + this.getTitle() +" - " + this.getCategory() + ": " + this.getCost() + "$";
    }
}
