
package librarysystem;

import java.time.LocalDate;
public class Loan {
    private Book book;
   private Member member;
   private LocalDate loanDate;
   private LocalDate dueDate;
   private LocalDate returnDate;
 
   public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
       if (book == null || member == null || loanDate == null || dueDate == null) {
           throw new IllegalArgumentException("Loan details must not be null.");
       }
       if (dueDate.isBefore(loanDate)) {
           throw new IllegalArgumentException("Due date cannot be before loan date.");
       }
       this.book = book;
       this.member = member;
       this.loanDate = loanDate;
       this.dueDate = dueDate;
   }
 
   public Book getBook() {
       return book;
   }
 
   public Member getMember() {
       return member;
   }
 
   public LocalDate getLoanDate() {
       return loanDate;
   }
 
   public LocalDate getDueDate() {
       return dueDate;
   }
 
   public LocalDate getReturnDate() {
       return returnDate;
   }
 
   public boolean isActive() {
       return returnDate == null;
   }
 
   public void close(LocalDate returnDate) {
       if (returnDate == null) {
           throw new IllegalArgumentException("Return date cannot be null.");
       }
       if (returnDate.isBefore(loanDate)) {
           throw new IllegalArgumentException("Return date cannot be before loan date.");
       }
       this.returnDate = returnDate;
   }
 
   @Override
   public String toString() {
       return "Loan{book='" + book.getTitle() + "', member='" + member.getFullName() + "', loanDate=" + loanDate
               + ", dueDate=" + dueDate + ", returnDate=" + (returnDate == null ? "NOT RETURNED" : returnDate) + "}";
   }
}
