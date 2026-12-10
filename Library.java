/**
 * 
 * @author Audrey Kelley
 * @email akelley@mtu.edu
 * 12/10/2026
 * 
 * 
 * 
 * 
 */



import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class Library {

    private List<Book> books;

    //creats an empty library with no books

    public Library() {
        this.books = new ArrayList<>();
    }

    /**Creats a library using a book provides
     * 
     * @param books inital list of the books
     */
    
    
    public Library(List<Book> books) {
        if (books == null) {
            this.books = new ArrayList<>();
        }
        else {
            this.books = new ArrayList<>(books);
        }
    }

    /**
     * read the book records for the file and loads it into the library
     * 
     * @param filename path to the file and loads into the library
     * @throws FileNotFoundException if the file cant be opened
     */

    public void loadBooks(String filename) throws FileNotFoundException {
        List<Book> loadedBooks = new ArrayList<>();
        Scanner scanner = new Scanner(new File(filename));

        if (scanner.hasNextLine()) {
            String countLine = scanner.nextLine().trim();
            int count = Integer.parseInt(countLine);

            for (int i = 0; i < count && scanner.hasNextLine(); i++) {
                String idLine = scanner.nextLine().trim();
                while (idLine.isEmpty() && scanner.hasNextLine()) {
                    idLine = scanner.nextLine().trim();
                }
                if (idLine.isEmpty() || !scanner.hasNextLine()){
                    break;
                }

                int id = Integer.parseInt(idLine);
                String title = scanner.nextLine().trim();
                String author = "";
                if (scanner.hasNextLine()) {
                    author = scanner.nextLine().trim();
                }

                String keywordLine = "";
                if (scanner.hasNextLine()) {
                    keywordLine = scanner.nextLine().trim();
                }

                List<String> keywords = new ArrayList<>();
                if (!keywordLine.isEmpty()) {
                    String[] parts = keywordLine.split(",");
                    for (int j = 0; j < parts.length; j++) {
                        String cleaned = parts[j].trim();
                        if (!cleaned.isEmpty()) {
                            keywords.add(cleaned);
                        }
                    }
                }

                loadedBooks.add(new Book(title,author,id,keywords));

            }
        }

        scanner.close();
        this.books = loadedBooks;
    }

    /**
     * @return a copy of the books lsit
     */

    public List<Book> getAllBooks(){
        return new ArrayList<>(this.books);
    }

    public void removeBook(Book book){
        this.books.remove(book);
    }

    /**
     * Returns the book with the given id, or null if nothing is found
     * @param id unique identifer
     * @return matching book or null
     * 
     */
    public Book getBookById(int id) {
        for (int i = 0; i < this.books.size(); i++) {
            Book current = this.books.get(i);
            if (current.getId() == id) {
                return current;
            }
        }
        return null;
    }

    /**
     * 
     * @return lists of unique keywords
     */

    public List<String> getAllKeywords() {
        List<String> uniqueKeywords = new ArrayList<>();
        for (int i = 0; i<this.books.size(); i++) {
            List<String> bookKeywords = this.books.get(i).getKeywords();
            for (int j = 0; j< bookKeywords.size(); j++) {
                String keyword = bookKeywords.get(j);
                if (!uniqueKeywords.contains(keyword)) {
                    uniqueKeywords.add(keyword);
                }
            }
        }
        return uniqueKeywords;
    }


    /**
     * returns all books by author
     * 
     * @param author full name of author
     * @return list of matching books
     */
    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> matches = new ArrayList<>();
        if (author == null) {
            return matches;
        }

        String target = author.trim();
        for (int i = 0; i < this.books.size(); i++) {
            Book current = this.books.get(i);
            if (current.getAuthor() != null && current.getAuthor().trim().equalsIgnoreCase(target)) {
                matches.add(current);
            }
        }
        return matches;
    }


    /** returns all book with specific keywords
     * @param keyword keyword to search for
     * @return list of matching books
     * 
     */
    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> matches = new ArrayList<>();
        if (keyword == null) {
            return matches;
        }

        String target = keyword.trim();
        for (int i = 0; i < this.books.size(); i++) {
            Book current = this.books.get(i);
            List<String> bookKeywords = current.getKeywords();

                for (int j = 0; j < bookKeywords.size(); j++) {
                    if (bookKeywords.get(j).equalsIgnoreCase(target)) {
                        matches.add(current);
                        break;
                    }
                }
        }
        return matches;
    }

    /**
     * 
     * @param titleLike substring to match inside the book titles
     * @return list of matrchign books
     * 
     */


    public List<Book> getAllBooksWithTitleLike(String titleLike) {
        List<Book> matches = new ArrayList<>();
        if (titleLike == null) {
            return matches;
        }

        String target = titleLike.trim().toLowerCase();
        for (int i = 0; i < this.books.size(); i++) {
            Book current = this.books.get(i);
            if (current.getTitle() != null && current.getTitle().toLowerCase().contains(target)) {
                matches.add(current);
            }
        }

        return matches;
    }
}