
package librarysystem;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Library {
    private String name;
    private List<Book> books;
   private List<Member> members;
   private List<Loan> loans;
 
   public Library(String name) {
       if (name == null || name.isBlank()) {
           throw new IllegalArgumentException("Library name cannot be blank.");
       }
       this.name = name.trim();
       this.books = new ArrayList<>();
       this.members = new ArrayList<>();
       this.loans = new ArrayList<>();
   }
 
   public void addBook(Book book) {
       if (book == null) {
           throw new IllegalArgumentException("Book cannot be null.");
       }
       books.add(book);
   }
 
   public void addMember(Member member) {
       if (member == null) {
           throw new IllegalArgumentException("Member cannot be null.");
       }
       members.add(member);
   }
 
   public Book findBookByIsbn(String isbn) {
       for (Book book : books) {
           if (book.getIsbn().equalsIgnoreCase(isbn)) {
               return book;
           }
       }
       return null;
   }
 
   public Member findMemberById(String memberId) {
       for (Member member : members) {
           if (member.getMemberId().equalsIgnoreCase(memberId)) {
               return member;
           }
       }
       return null;
   }
 
   public boolean hasActiveLoan(Book book) {
       for (Loan loan : loans) {
           if (loan.getBook().getIsbn().equalsIgnoreCase(book.getIsbn()) && loan.isActive()) {
               return true;
           }
       }
       return false;
   }
 
   public boolean lendBook(String isbn, String memberId, LocalDate loanDate, LocalDate dueDate) {
       Book book = findBookByIsbn(isbn);
       Member member = findMemberById(memberId);
 
       if (book == null || member == null) {
           return false;
       }
       if (hasActiveLoan(book)) {
           return false;
       }
 
       loans.add(new Loan(book, member, loanDate, dueDate));
       return true;
   }
 
   public boolean returnBook(String isbn, LocalDate returnDate) {
       for (Loan loan : loans) {
           if (loan.getBook().getIsbn().equalsIgnoreCase(isbn) && loan.isActive()) {
               loan.close(returnDate);
               return true;
           }
       }
       return false;
   }
 
   public List<Book> getBooks() {
       return books;
   }
 
   public List<Member> getMembers() {
       return members;
   }
 
   public List<Loan> getLoans() {
       return loans;
   }
 
   public String toString() {
       StringBuilder builder = new StringBuilder();
       builder.append("Library: ").append(name).append(System.lineSeparator());
       builder.append("Books:").append(System.lineSeparator());
       for (Book book : books) {
           builder.append("  - ").append(book).append(System.lineSeparator());
       }
       builder.append("Members:").append(System.lineSeparator());
       for (Member member : members) {
           builder.append("  - ").append(member).append(System.lineSeparator());
       }
       builder.append("Loans:").append(System.lineSeparator());
       if (loans.isEmpty()) {
           builder.append("  - No loans recorded").append(System.lineSeparator());
       } else {
           for (Loan loan : loans) {
               builder.append("  - ").append(loan).append(System.lineSeparator());
           }
       }
       return builder.toString();
   }
}
