import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a library member.
 * A member can hold many loans simultaneously.
 */
public class Member {

    private String     memberId;
    private String     name;
    private List<Loan> loans;      // active loans held by this member

    // Constructor
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name     = name;
        this.loans    = new ArrayList<>();
    }

    // ── Getters ────────────────────────────────────────────────────────────
    public String          getMemberId() { return memberId; }
    public String          getName()     { return name; }
    public List<Loan>      getLoans()    { return Collections.unmodifiableList(loans); }

    // ── Loan management ────────────────────────────────────────────────────
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    /** Removes the loan for the given book ISBN (if present). */
    public void removeLoan(String isbn) {
        loans.removeIf(l -> l.getBook().getIsbn().equals(isbn));
    }

    // ── toString ───────────────────────────────────────────────────────────
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Member[ID=%s, Name=%s, ActiveLoans=%d]",
                memberId, name, loans.size()));
        for (Loan l : loans) {
            sb.append("\n    ").append(l);
        }
        return sb.toString();
    }
}
