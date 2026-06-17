
package librarysystem;


public class Book {
     private String isbn;
   private String title;
   private String author;
   private int publicationYear;
 
   public Book(String isbn, String title, String author) {
       this(isbn, title, author, java.time.LocalDate.now().getYear());
   }

   public Book (String isbn, String title, String author, int publicationYear) {
       setIsbn (isbn);
       setTitle (title);
       setAuthor (author);
       setPublicationYear (publicationYear);
   }
 
   public String getIsbn() {
       return isbn;
   }
 
   public void setIsbn(String isbn) {
       if (isbn == null || isbn.isBlank()) {
           throw new IllegalArgumentException("ISBN cannot be empty.");
       }
       this.isbn = isbn.trim();
   }
 
   public String getTitle() {
       return title;
   }
 
   public void setTitle(String title) {
       if (title == null || title.isBlank()) {
           throw new IllegalArgumentException("Title cannot be empty.");
       }
       this.title = title.trim();
   }
 
   public String getAuthor() {
       return author;
   }
 
   public void setAuthor(String author) {
       if (author == null || author.isBlank()) {
           throw new IllegalArgumentException("Author cannot be empty.");
       }
       this.author = author.trim();
   }
 
   public int getPublicationYear() {
       return publicationYear;
   }
 
   public void setPublicationYear(int publicationYear) {
       if (publicationYear < 0) {
           throw new IllegalArgumentException("Publication year cannot be a negative.");
       }
       this.publicationYear = publicationYear;
   }
 
   public String toString() {
       return "Book{isbn='" + isbn + "', title='" + title + "', author='" + author
               + "', publicationYear=" + publicationYear + "}";
   }
}
