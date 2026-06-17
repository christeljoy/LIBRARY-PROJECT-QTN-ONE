/**
 * LibraryDemo — demonstrates the library system.
 *
 * Scenario:
 *   2 members, 3 books.
 *   Normal lend → rejected duplicate lend → successful return → re-lend.
 *
 * Design notes printed below:
 *   Association   — Loan references Book and Member (uses them, does not own).
 *   Aggregation   — Library holds Books/Members (they can exist independently).
 *   Composition   — Member owns its Loan list (loans have no meaning without a member).
 *   Multiplicity "1..*" — one or more; e.g. a Library must have 1..* Books.
 */
public class LibraryDemo {

    public static void main(String[] args) {

        // ── Setup ──────────────────────────────────────────────────────────
        Library library = new Library();

        // Books — two constructors demonstrated
        Book b1 = new Book("978-0-13-468599-1", "Effective Java");            // constructor 1
        Book b2 = new Book("978-0-59-651798-1", "Clean Code", "R. Martin");   // constructor 2
        Book b3 = new Book("978-0-13-235088-4", "The Pragmatic Programmer", "Hunt & Thomas");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Members
        Member alice = new Member("M001", "Alice Nakamura");
        Member bob   = new Member("M002", "Bob Ssemakula");

        library.registerMember(alice);
        library.registerMember(bob);

        // ── State before any loans ─────────────────────────────────────────
        System.out.println("\n>>> STATE BEFORE ANY LOANS");
        library.printState();

        // ── Normal lends ───────────────────────────────────────────────────
        library.lendBook("978-0-13-468599-1", "M001", 14);  // Alice borrows Effective Java
        library.lendBook("978-0-59-651798-1", "M002", 7);   // Bob borrows Clean Code

        // ── Rejection: book already on loan ───────────────────────────────
        library.lendBook("978-0-13-468599-1", "M002", 14);  // Bob tries same book → REJECTED

        // ── State mid-session ──────────────────────────────────────────────
        System.out.println("\n>>> STATE AFTER INITIAL LOANS");
        library.printState();

        // ── Return and re-lend ─────────────────────────────────────────────
        library.returnBook("978-0-13-468599-1");             // Alice returns Effective Java
        library.lendBook("978-0-13-468599-1", "M002", 10);  // Bob now borrows it successfully

        // ── Final state ────────────────────────────────────────────────────
        System.out.println("\n>>> FINAL STATE");
        library.printState();

        // ── Search demo ────────────────────────────────────────────────────
        System.out.println("--- Search demo ---");
        Book found = library.searchByTitle("pragmatic");
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Not found.");
        }

        // ── Design explanation ─────────────────────────────────────────────
        System.out.println();
        System.out.println("=".repeat(60));
        System.out.println(" DESIGN EXPLANATION");
        System.out.println("=".repeat(60));
        System.out.println("""
Association  : Loan references both Book and Member — it uses
               them but does not own or manage their lifecycle.

Aggregation  : Library ◇── Book and Library ◇── Member.
               Books and Members can exist independently of
               the Library (e.g., moved to another branch).

Composition  : Member ◆── Loan. A Loan is meaningless without
               its Member; if the Member were deleted the loans
               would be deleted too (strong ownership).

Multiplicity : "1..*" means one or more.
               Example from the diagram: Library to Book is 1..*
               — a Library must hold at least one Book, and can
               hold many.
        """);
    }
}
