package ArraysTest;
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    
    public Library() {
        books = new ArrayList<>();
    }

   
    public void addBook(Book book) {
        books.add(book);
    }
    public boolean removeBook(int bookID) {
        for (Book book: books) {
            if (book.getbookid() == bookID) {
                books.remove(book);
                return true;
            }
        }
        return false;
    }
    public Book searchBook(int bookID) {
        for (Book book : books) {
            if (book.getbookid() == bookID) {
                return book;
            }
        }
        return null;
    }
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
          }
     }
}