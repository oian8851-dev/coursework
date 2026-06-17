
package librarysystem;


public class Member {
    private String memberId;
   private String fullName;
   private String email;
 
   public Member(String memberId, String fullName, String email) {
       setMemberId(memberId);
       setFullName(fullName);
       setEmail(email);
   }
 
   public String getMemberId() {
       return memberId;
   }
 
   public void setMemberId(String memberId) {
       if (memberId == null || memberId.isBlank()) {
           throw new IllegalArgumentException("Member ID cannot be blank.");
       }
       this.memberId = memberId.trim();
   }
 
   public String getFullName() {
       return fullName;
   }
 
   public void setFullName(String fullName) {
       if (fullName == null || fullName.isBlank()) {
           throw new IllegalArgumentException("Member name cannot be blank.");
       }
       this.fullName = fullName.trim();
   }
 
   public String getEmail() {
       return email;
   }
 
   public void setEmail(String email) {
       if (email == null || email.isBlank()) {
           throw new IllegalArgumentException("Email cannot be blank.");
       }
       this.email = email.trim();
   }
 
   @Override
   public String toString() {
       return "Member{memberId='" + memberId + "', fullName='" + fullName + "', email='" + email + "'}";
   }
}
