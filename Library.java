import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Library holds the full collection of books and members.
 *
 * Relationship justification:
 *   - Library ◇── Book   : AGGREGATION — books exist independently of the
 *     library (they could be moved to another branch).
 *   - Library ◇── Member : AGGREGATION — members exist independently of the
 *     library (a person still exists if unregistered).
 *
 * "1..*" means "one or more" — for example, a Library must have at least
 * one Book registered to be operational, but can hold many.
 */
public class Library {

    private List<Book>   books;
    private List<Member> members;

    // Constructor
    public Library() {
        this.books   = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    // ── Book management ────────────────────────────────────────────────────

    public void addBook(Book book) {
        books.add(book);
        System.out.println("[Library] Book added: " + book.getTitle());
    }

    /** Linear search by title (case-insensitive substring match). */
    public Book searchByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                return b;
            }
        }
        return null;
    }

    /** Find book by ISBN. Returns null if not found. */
    private Book findBookByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) return b;
        }
        return null;
    }

    // ── Member management ──────────────────────────────────────────────────

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("[Library] Member registered: " + member.getName());
    }

    /** Find member by ID. Returns null if not found. */
    private Member findMemberById(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) return m;
        }
        return null;
    }

    // ── Core operations ────────────────────────────────────────────────────

    /**
     * Lends a book to a member.
     * Enforces: a book may be on at most ONE active loan at a time.
     *
     * @param isbn       ISBN of the book to lend
     * @param memberId   ID of the member borrowing the book
     * @param daysOnLoan number of days before the book is due
     */
    public void lendBook(String isbn, String memberId, int daysOnLoan) {
        System.out.println("\n[Library] Attempting to lend ISBN=" + isbn
                + " to member=" + memberId + " ...");

        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("  ERROR: Book with ISBN " + isbn + " not found.");
            return;
        }

        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("  ERROR: Member with ID " + memberId + " not found.");
            return;
        }

        // ── Business rule enforcement ──────────────────────────────────────
        if (!book.isAvailable()) {
            System.out.println("  REJECTED: \"" + book.getTitle()
                    + "\" is already on loan. Cannot lend to " + member.getName() + ".");
            return;
        }

        LocalDate dueDate = LocalDate.now().plusDays(daysOnLoan);
        Loan loan = new Loan(book, member, dueDate);

        book.setAvailable(false);
        member.addLoan(loan);

        System.out.println("  SUCCESS: \"" + book.getTitle()
                + "\" lent to " + member.getName() + ". Due: " + dueDate);
    }

    /**
     * Returns a book to the library.
     *
     * @param isbn ISBN of the book being returned
     */
    public void returnBook(String isbn) {
        System.out.println("\n[Library] Returning ISBN=" + isbn + " ...");

        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("  ERROR: Book with ISBN " + isbn + " not found.");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("  WARNING: Book \"" + book.getTitle()
                    + "\" is not currently on loan.");
            return;
        }

        // Remove loan from the member who holds it
        for (Member m : members) {
            m.removeLoan(isbn);
        }

        book.setAvailable(true);
        System.out.println("  SUCCESS: \"" + book.getTitle() + "\" returned and now available.");
    }

    // ── State reporting ────────────────────────────────────────────────────

    public void printState() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" LIBRARY STATE");
        System.out.println("=".repeat(60));

        System.out.println("\n--- Books (" + books.size() + ") ---");
        for (Book b : books) System.out.println("  " + b);

        System.out.println("\n--- Members (" + members.size() + ") ---");
        for (Member m : members) System.out.println("  " + m);

        System.out.println("=".repeat(60) + "\n");
    }
}
