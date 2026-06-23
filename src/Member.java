import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Member of the library.
 * Demonstrates Encapsulation and composition (containing a list of Books).
 */
public class Member {
    private String memberId;
    private String name;
    private String contactNumber;
    private List<Book> borrowedBooks;
    private double totalFines;

    /**
     * Default constructor.
     */
    public Member() {
        this.borrowedBooks = new ArrayList<>();
        this.totalFines = 0.0;
    }

    /**
     * Overloaded constructor to initialize member details.
     * @param memberId      The unique ID of the member.
     * @param name          The name of the member.
     * @param contactNumber The contact number of the member.
     */
    public Member(String memberId, String name, String contactNumber) {
        this.memberId = memberId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.borrowedBooks = new ArrayList<>();
        this.totalFines = 0.0;
    }

    // Getters and Setters
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        if (memberId != null && !memberId.trim().isEmpty()) {
            this.memberId = memberId;
        } else {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void addBorrowedBook(Book book) {
        this.borrowedBooks.add(book);
    }

    public void removeBorrowedBook(Book book) {
        this.borrowedBooks.remove(book);
    }

    public double getTotalFines() {
        return totalFines;
    }

    public void addFine(double fineAmount) {
        this.totalFines += fineAmount;
    }

    public void payFines(double amount) {
        this.totalFines -= amount;
        if (this.totalFines < 0) this.totalFines = 0;
    }

    @Override
    public String toString() {
        return String.format("Member ID: %-8s | Name: %-20s | Contact: %-15s | Borrowed: %d | Fines: $%.2f",
                memberId, name, contactNumber, borrowedBooks.size(), totalFines);
    }

    /**
     * Format for saving to file.
     * Only basic info is saved, borrowed books will be inferred or managed by Library if needed.
     * For simplicity, we just save the list of borrowed ISBNs separated by semicolons.
     * @return comma-separated string representation.
     */
    public String toFileString() {
        StringBuilder borrowedIsbns = new StringBuilder();
        for (int i = 0; i < borrowedBooks.size(); i++) {
            borrowedIsbns.append(borrowedBooks.get(i).getIsbn());
            if (i < borrowedBooks.size() - 1) {
                borrowedIsbns.append(";");
            }
        }
        return memberId + "," + name + "," + contactNumber + "," + totalFines + "," + borrowedIsbns.toString();
    }
}
