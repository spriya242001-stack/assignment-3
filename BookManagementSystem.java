package ArraysTest;
import java.util.Scanner;

public class BookManagementSystem {
    public static void main(String[] args) {
        Library l = new Library();
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Library System Menu:");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = s.nextInt();
            s.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookID = s.nextInt();
                    s.nextLine(); 
                    System.out.print("Enter Title: ");
                    String title = s.nextLine();
                    System.out.print("Enter Author: ");
                    String author = s.nextLine();
                    System.out.print("Enter Availability (true/false): ");
                    boolean isAvailable = s.nextBoolean();
                    s.nextLine();

                    Book book = new Book(bookID, title, author, isAvailable);
                    l.addBook(book);
                    System.out.println("Book added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Book ID to remove: ");
                    bookID = s.nextInt();
                    s.nextLine();

                    if (l.removeBook(bookID)) {
                        System.out.println("Book removed successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    bookID = s.nextInt();
                    s.nextLine();

                    Book foundBook = l.searchBook(bookID);
                    if (foundBook != null) {
                        System.out.println("Book found: " + foundBook);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    l.displayBooks();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    s.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
         }
     }

}