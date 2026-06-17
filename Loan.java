import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents an active loan — connects one Member to one Book.
 * Records the borrow date and due date.
 */
public class Loan {

    private static int idCounter = 1;          // simple auto-increment

    private int       loanId;
    private Book      book;
    private Member    member;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    // Constructor
    public Loan(Book book, Member member, LocalDate dueDate) {
        this.loanId     = idCounter++;
        this.book       = book;
        this.member     = member;
        this.borrowDate = LocalDate.now();
        this.dueDate    = dueDate;
    }

    // ── Getters ────────────────────────────────────────────────────────────
    public int       getLoanId()     { return loanId; }
    public Book      getBook()       { return book; }
    public Member    getMember()     { return member; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate()    { return dueDate; }

    // ── toString ───────────────────────────────────────────────────────────
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        return String.format(
            "Loan[#%d | Book=\"%s\" | Member=%s | Borrowed=%s | Due=%s]",
            loanId,
            book.getTitle(),
            member.getName(),
            borrowDate.format(fmt),
            dueDate.format(fmt));
    }
}
