import java.io.FileNotFoundException;
import java.util.List;

/**
 * 
 * this is just testing the codes to see if it wqorks
 * 
 * @author Audrey Kelley
 * @email akelley@mtu.edu
 */

public class LibraryTester {
    public static void main(String[] args) {
        Library library = new Library();

        try {
            library.loadBooks("librarybooks.txt");
            System.out.println("Loaded books: " + library.getAllBooks().size());

            Book firstBook = library.getBookById(1);
            if (firstBook!= null) {
                System.out.println( "ID 1: " + firstBook.getTitle() + " by " + firstBook.getAuthor());
            }

            List<String> keywords = library.getAllKeywords();
            System.out.println("Unique keywords count: "+ keywords.size());

            List<Book> herbertBooks = library.getAllBooksByAuthor("frank herbert");
            System.out.println("Books by Frank Herbert: " + herbertBooks.size());

            List<Book> sciFiBooks = library.getAllBooksWithKeyword("science fiction");
            System.out.println("Books with 'science fiction': " + sciFiBooks.size());

            List<Book> duneMatches = library.getAllBooksWithTitleLike("dune");
            System.out.println("Books with 'dune' in title: " + duneMatches.size());

            if (firstBook != null) {
                library.removeBook(firstBook);
                System.out.println("Count after removing ID 1: "
                        + library.getAllBooks().size());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find librarybooks.txt: " + e.getMessage());
        }
    }

}