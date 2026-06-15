import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Library {
    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    // Constructor
    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
    }

    // Register a member
    public void registerMember(Member member) {
        members.add(member);
    }

    // Lend a book to a member
    public boolean lendBook(Book book, Member member) {
        // Enforce the rule: one active loan per book
        if (!book.isAvailable()) {
            System.out.println("Loan rejected: '" + book.getTitle() + "' is already on loan.");
            return false;
        }
        
        Loan loan = new Loan(
            member,
            book,
            LocalDate.now(),
            LocalDate.now().plusDays(14) // 2 weeks loan period
        );

        // Add loan to member and library records
        member.addLoan(loan);
        loans.add(loan);
        book.setAvailable(false);

        System.out.println("Book lent successfully to " + member.getName());
        return true;
    }

    // Return a book
    public boolean returnBook(Book book, Member member) {
        Loan activeLoan = null;

        // Find the loan for this book and member
        for (Loan loan : member.getLoans()) {
            if (loan.getBook().equals(book)) {
                activeLoan = loan;
                break;
            }
        }

        if (activeLoan == null) {
            System.out.println("Return failed: no active loan found for this book and member.");
            return false;
        }

        // Remove loan from member and library records
        member.removeLoan(activeLoan);
        loans.remove(activeLoan);
        book.setAvailable(true);
        System.out.println("Book returned successfully.");
        return true;
    }

    // Search for a book by title
    public Book searchBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    // Get all books
    public List<Book> getBooks() {
        return books;
    }

    // Get all members
    public List<Member> getMembers() {
        return members;
    }

    // Get all loans
    public List<Loan> getLoans() {
        return loans;
    }

    @Override
    public String toString() {
        return "Library[Books=" + books.size() + ", Members=" + members.size() + ", Active Loans=" + loans.size() + "]";
    }
}