import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main application class providing a menu-driven console interface for the Library Management System.
 */
public class LibrarySystem {
    private static final String BOOKS_FILE = "sample_data/books.txt";
    private static final String MEMBERS_FILE = "sample_data/members.txt";

    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=====================================");
        System.out.println("  Welcome to Library Management System  ");
        System.out.println("=====================================");
        
        // Load initial data
        System.out.println("Loading data from files...");
        library.loadData(BOOKS_FILE, MEMBERS_FILE);
        
        boolean running = true;
        
        while (running) {
            printMenu();
            int choice = -1;
            
            try {
                System.out.print("\nEnter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        addBookFlow(library, scanner);
                        break;
                    case 2:
                        System.out.print("Enter ISBN of book to remove: ");
                        String isbnToRemove = scanner.nextLine();
                        library.removeBook(isbnToRemove);
                        break;
                    case 3:
                        registerMemberFlow(library, scanner);
                        break;
                    case 4:
                        System.out.print("Enter Title to search: ");
                        String titleSearch = scanner.nextLine();
                        library.searchBookByTitle(titleSearch);
                        break;
                    case 5:
                        System.out.print("Enter Author to search: ");
                        String authorSearch = scanner.nextLine();
                        library.searchBookByAuthor(authorSearch);
                        break;
                    case 6:
                        library.displayAllBooks();
                        break;
                    case 7:
                        library.displayAvailableBooks();
                        break;
                    case 8:
                        System.out.print("Enter Member ID: ");
                        String memberIdBorrow = scanner.nextLine();
                        System.out.print("Enter Book ISBN to borrow: ");
                        String isbnBorrow = scanner.nextLine();
                        library.borrowBook(memberIdBorrow, isbnBorrow);
                        break;
                    case 9:
                        System.out.print("Enter Member ID: ");
                        String memberIdReturn = scanner.nextLine();
                        System.out.print("Enter Book ISBN to return: ");
                        String isbnReturn = scanner.nextLine();
                        library.returnBook(memberIdReturn, isbnReturn);
                        break;
                    case 10:
                        library.generateStatistics();
                        break;
                    case 0:
                        System.out.println("Saving data...");
                        library.saveData(BOOKS_FILE, MEMBERS_FILE);
                        System.out.println("Exiting System. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a number between 0 and 10.");
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Register Member");
        System.out.println("4. Search Book by Title");
        System.out.println("5. Search Book by Author");
        System.out.println("6. Display All Books");
        System.out.println("7. Display Available Books");
        System.out.println("8. Borrow Book");
        System.out.println("9. Return Book");
        System.out.println("10. Display Library Statistics");
        System.out.println("0. Exit & Save");
    }

    private static void addBookFlow(Library library, Scanner scanner) {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter Genre: ");
        String genre = scanner.nextLine();

        try {
            Book book = new Book(isbn, title, author, genre);
            library.addBook(book);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to add book: " + e.getMessage());
        }
    }

    private static void registerMemberFlow(Library library, Scanner scanner) {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();

        try {
            Member member = new Member(memberId, name, contact);
            library.registerMember(member);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to register member: " + e.getMessage());
        }
    }
}
