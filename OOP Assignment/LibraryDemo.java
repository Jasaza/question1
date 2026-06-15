import java.util.List;

public class LibraryDemo {
    public static void main(String[] args) {
        // Create a library
        Library library = new Library();
        
        // Create books
        Book book1 = new Book("978-0-123456-47-2", "The Java Handbook", "John Doe");
        Book book2 = new Book("978-0-987654-32-1", "Object-Oriented Programming", "Jane Smith");
        Book book3 = new Book("978-0-555666-77-8", "Data Structures in Java", "Bob Johnson");
        
        
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        
        Member member1 = new Member("M001", "Alice Johnson");
        Member member2 = new Member("M002", "Bob Smith");
        
       
        library.registerMember(member1);
        library.registerMember(member2);
        
        System.out.println("=== Library State Initially ===");
        System.out.println(library);
        printLibraryStatus(library);
        
        // Perform lending operations
        System.out.println("\n=== Lending Operations ===");
        
        // Lend book1 to member1
        library.lendBook(book1, member1);
        
        // Try to lend the same book to member2 (should be rejected)
        library.lendBook(book1, member2);
        
        // Lend book2 to member1
        library.lendBook(book2, member1);
        
        // Lend book3 to member2
        library.lendBook(book3, member2);
        
        System.out.println("\n=== Library State After Lending ===");
        System.out.println(library);
        printLibraryStatus(library);
        
        // Perform return operations
        System.out.println("\n=== Return Operations ===");
        
        // Return book1 from member1
        library.returnBook(book1, member1);
        
        // Try to return book1 from member2 (should fail as member2 doesn't have it)
        library.returnBook(book1, member2);
        
        System.out.println("\n=== Library State After Returns ===");
        System.out.println(library);
        printLibraryStatus(library);
    }
    
    // Helper method to print detailed library status
    private static void printLibraryStatus(Library library) {
        System.out.println("\nBooks:");
        for (Book book : library.getBooks()) {
            System.out.println("  " + book);
        }
        
        System.out.println("\nMembers:");
        for (Member member : library.getMembers()) {
            System.out.println("  " + member);
            if (!member.getLoans().isEmpty()) {
                System.out.println("    Loans:");
                for (Loan loan : member.getLoans()) {
                    System.out.println("      " + loan);
                }
            }
        }
    }
}