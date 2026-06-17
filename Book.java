/**
 * Represents a book in the library system.
 * Encapsulates ISBN, title, author and availability status.
 */
public class Book {

    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Constructor 1 — minimal (author unknown or not provided)
    public Book(String isbn, String title) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = "Unknown";
        this.available = true;
    }

    // Constructor 2 — overloaded with author
    public Book(String isbn, String title, String author) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = author;
        this.available = true;
    }

    // ── Getters ────────────────────────────────────────────────────────────
    public String  getIsbn()       { return isbn; }
    public String  getTitle()      { return title; }
    public String  getAuthor()     { return author; }
    public boolean isAvailable()   { return available; }

    // ── Mutators ───────────────────────────────────────────────────────────
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // ── toString ───────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("Book[ISBN=%s, Title=\"%s\", Author=%s, Available=%s]",
                isbn, title, author, available ? "Yes" : "No");
    }
}
