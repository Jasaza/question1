import java.util.ArrayList;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private List<Loan> loans;

    // Constructor
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.loans = new ArrayList<>();
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    // Return a copy to preserve encapsulation – external code cannot modify internal list
    public List<Loan> getLoans() {
        return new ArrayList<>(loans);
    }

    // Add a loan to the member
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    // Remove a loan from the member
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    @Override
    public String toString() {
        return "Member[ID=" + memberId + ", Name=" + name + ", Active Loans=" + loans.size() + "]";
    }
}
