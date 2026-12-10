import java.util.ArrayList;
import java.util.List;

/**
 *  SHows one book with its id, tital, author and its genres
 * @author Audrey Kelley
 * 
 */

public class Book {

    private String title;
    private String author;
    private int id;
    private List<String> keywords;


    //Makes an epmty book with all the values but its empty so it 
    //can be the baseline for what i have to fill

    public Book () {
        this.title = "";
        this.author = "";
        this.id = 0;
        this.keywords = new ArrayList<>();
    }

    /**
     * 
     * @param title the book title
     * @param author the book author
     * @param id the books id
     * @param keywords the liist of the books genres
     * 
     */

    public Book(String title, String author, int id, List<String> keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        if (keywords == null) {
            this.keywords = new ArrayList<>();
        } else {
            this.keywords = new ArrayList<>(keywords);
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<String> getKeywords() {
        return new ArrayList<>(keywords);
    }

    public void setKeywords(List<String> keywords) {
        if (keywords == null) {
            this.keywords = new ArrayList<>();
        } else {
            this.keywords = new ArrayList<>(keywords);
        }
    }
}