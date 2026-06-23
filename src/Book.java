import java.time.LocalDate;

/**
 * Represents a Book in the library.
 * Demonstrates Encapsulation using private fields and public getters/setters.
 */
public class Book {
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private boolean isAvailable;
    private LocalDate dueDate;

    /**
     * Default constructor.
     */
    public Book() {
        this.isAvailable = true;
    }

    /**
     * Overloaded constructor to initialize all major attributes.
     * @param isbn   The ISBN of the book.
     * @param title  The title of the book.
     * @param author The author of the book.
     * @param genre  The genre of the book.
     */
    public Book(String isbn, String title, String author, String genre) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true; // By default, a new book is available
        this.dueDate = null;
    }

    // Getters and Setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn != null && !isbn.trim().isEmpty()) {
            this.isbn = isbn;
        } else {
            throw new IllegalArgumentException("ISBN cannot be empty.");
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

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return String.format("ISBN: %-13s | Title: %-25s | Author: %-20s | Genre: %-15s | Status: %s %s",
                isbn, title, author, genre, 
                (isAvailable ? "Available" : "Borrowed"),
                (dueDate != null ? "(Due: " + dueDate + ")" : ""));
    }

    /**
     * Format for saving to file.
     * @return comma-separated string representation.
     */
    public String toFileString() {
        return isbn + "," + title + "," + author + "," + genre + "," + isAvailable + "," + (dueDate != null ? dueDate.toString() : "null");
    }
}
