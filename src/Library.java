import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class managing Library operations.
 * Handles adding/removing books, members, borrowing/returning, and File I/O.
 */
public class Library {
    private List<Book> books;
    private List<Member> members;
    private final double FINE_PER_DAY = 1.0;
    private final int LOAN_PERIOD_DAYS = 14;

    /**
     * Constructor initializes empty lists for books and members.
     */
    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    // --- Book Operations ---

    public void addBook(Book book) {
        // Validate uniqueness of ISBN
        for (Book b : books) {
            if (b.getIsbn().equals(book.getIsbn())) {
                System.out.println("Error: A book with ISBN " + book.getIsbn() + " already exists.");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    public void removeBook(String isbn) {
        boolean removed = books.removeIf(b -> b.getIsbn().equals(isbn));
        if (removed) {
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("Error: Book with ISBN " + isbn + " not found.");
        }
    }

    public void displayAllBooks() {
        System.out.println("\n--- All Books ---");
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        for (Book book : books) {
            System.out.println(book.toString());
        }
    }

    public void displayAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        boolean found = false;
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println(book.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books are currently available.");
        }
    }

    public void searchBookByTitle(String title) {
        System.out.println("\n--- Search Results for Title: '" + title + "' ---");
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(book.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No books found matching the title.");
    }

    public void searchBookByAuthor(String author) {
        System.out.println("\n--- Search Results for Author: '" + author + "' ---");
        boolean found = false;
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(book.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No books found matching the author.");
    }

    // --- Member Operations ---

    public void registerMember(Member member) {
        // Validate unique Member ID
        for (Member m : members) {
            if (m.getMemberId().equals(member.getMemberId())) {
                System.out.println("Error: Member ID " + member.getMemberId() + " already exists.");
                return;
            }
        }
        members.add(member);
        System.out.println("Member registered successfully: " + member.getName());
    }

    // --- Borrow and Return Workflows ---

    public void borrowBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Error: Member not found.");
            return;
        }

        Book book = findBook(isbn);
        if (book == null) {
            System.out.println("Error: Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Error: Book is currently not available for borrowing.");
            return;
        }

        // Process borrowing
        book.setAvailable(false);
        LocalDate dueDate = LocalDate.now().plusDays(LOAN_PERIOD_DAYS);
        book.setDueDate(dueDate);
        member.addBorrowedBook(book);

        System.out.printf("Success! Book '%s' borrowed by %s. Due Date: %s%n", 
                book.getTitle(), member.getName(), dueDate);
    }

    public void returnBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Error: Member not found.");
            return;
        }

        Book book = findBook(isbn);
        if (book == null) {
            System.out.println("Error: Book not found.");
            return;
        }

        // Verify member actually borrowed this book
        if (!member.getBorrowedBooks().contains(book)) {
            System.out.println("Error: This book was not borrowed by member " + member.getName() + ".");
            return;
        }

        // Process return and Fine Calculation (Bonus)
        LocalDate returnDate = LocalDate.now();
        LocalDate dueDate = book.getDueDate();
        
        if (dueDate != null && returnDate.isAfter(dueDate)) {
            long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
            double fine = daysLate * FINE_PER_DAY;
            member.addFine(fine);
            System.out.printf("Book returned late by %d days. Fine applied: $%.2f%n", daysLate, fine);
        }

        book.setAvailable(true);
        book.setDueDate(null);
        member.removeBorrowedBook(book);

        System.out.println("Success! Book returned: " + book.getTitle());
    }

    // --- Reports & Stats ---

    public void generateStatistics() {
        System.out.println("\n--- Library Statistics ---");
        System.out.println("Total Books: " + books.size());
        
        long availableBooks = books.stream().filter(Book::isAvailable).count();
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + (books.size() - availableBooks));
        
        System.out.println("Total Registered Members: " + members.size());
        
        double totalFines = members.stream().mapToDouble(Member::getTotalFines).sum();
        System.out.printf("Total Outstanding Fines: $%.2f%n", totalFines);
    }

    // --- Helper Methods ---

    private Book findBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    private Member findMember(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    // --- File I/O (Bonus) ---

    public void saveData(String booksFile, String membersFile) {
        // Save Books
        try (PrintWriter writer = new PrintWriter(new FileWriter(booksFile))) {
            for (Book book : books) {
                writer.println(book.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving books data: " + e.getMessage());
        }

        // Save Members
        try (PrintWriter writer = new PrintWriter(new FileWriter(membersFile))) {
            for (Member member : members) {
                writer.println(member.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving members data: " + e.getMessage());
        }
        System.out.println("Data saved successfully to files.");
    }

    public void loadData(String booksFile, String membersFile) {
        // Load Books
        File bf = new File(booksFile);
        if (bf.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(bf))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length >= 6) {
                        Book book = new Book(parts[0], parts[1], parts[2], parts[3]);
                        book.setAvailable(Boolean.parseBoolean(parts[4]));
                        if (!parts[5].equals("null")) {
                            book.setDueDate(LocalDate.parse(parts[5]));
                        }
                        books.add(book);
                    }
                }
            } catch (Exception e) {
                System.out.println("Error loading books data: " + e.getMessage());
            }
        }

        // Load Members
        File mf = new File(membersFile);
        if (mf.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(mf))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length >= 5) {
                        Member member = new Member(parts[0], parts[1], parts[2]);
                        member.addFine(Double.parseDouble(parts[3]));
                        // Link borrowed books based on ISBNs saved in member data
                        String[] borrowedIsbns = parts[4].split(";");
                        for (String isbn : borrowedIsbns) {
                            if (!isbn.isEmpty()) {
                                Book b = findBook(isbn);
                                if (b != null) {
                                    member.addBorrowedBook(b);
                                }
                            }
                        }
                        members.add(member);
                    }
                }
            } catch (Exception e) {
                System.out.println("Error loading members data: " + e.getMessage());
            }
        }
        System.out.println("Data loaded successfully.");
    }
}
