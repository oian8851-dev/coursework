
package librarysystem;

import java.time.LocalDate;
public class LibraryDemo {
    public static void main(String[] args) {
       Library library = new Library("Community Knowledge Hub");
 
       Book b1 = new Book("ISBN-00.1", "How to make a killing ", "OSAKA", 2009);
       Book b2 = new Book("ISBN-00.2", "This year", "IAN", 2005);
       Book b3 = new Book("ISBN-00.3", "JAVA", "KASAGGA");
 
       Member m1 = new Member("M001", "Rose Nancy", "Nancy@example.com");
       Member m2 = new Member("M002", "Ian Oscar", "OScar@example.com");
 
       library.addBook(b1);
       library.addBook(b2);
       library.addBook(b3);
       library.addMember(m1);
       library.addMember(m2);
 
       System.out.println(" INITIAL LIBRARY STATE ");
       System.out.println(library);
 
       boolean loan1 = library.lendBook("ISBN-001", "M001", LocalDate.of(2026, 6, 10), LocalDate.of(2026, 6, 24));
       boolean loan2 = library.lendBook("ISBN-002", "M002", LocalDate.of(2026, 6, 10), LocalDate.of(2026, 6, 20));
       boolean rejected = library.lendBook("ISBN-001", "M002", LocalDate.of(2026, 6, 11), LocalDate.of(2026, 6, 25));
 
       System.out.println("Loan 1 approved? " + loan1);
       System.out.println("Loan 2 approved? " + loan2);
       System.out.println("Rejected duplicate loan for ISBN-001? " + (!rejected));
 
       System.out.println("\n AFTER LENDING ");
       System.out.println(library);
 
       boolean returned = library.returnBook("ISBN-001", LocalDate.of(2026, 6, 15));
       boolean loanAfterReturn = library.lendBook("ISBN-001", "M002", LocalDate.of(2026, 6, 16), LocalDate.of(2026, 6, 30));
 
       System.out.println("Returned ISBN-001? " + returned);
       System.out.println("Loan after return approved? " + loanAfterReturn);
 
       System.out.println("\n FINAL LIBRARY STATE ");
       System.out.println(library);
   }
}
