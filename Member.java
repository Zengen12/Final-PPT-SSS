
package Admin;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class Member extends User {
    private int memberId; 
    private String fullName; 
    private String sssNumber; 
    private String email; 
    private String contactNumber; 
    
    private List<Contribution> contribution = new ArrayList();
    private List<LoanApplication> loanApplications = new ArrayList(); 
    
    public Member (int memberId,String fullName,String sssNumber,String email, String contactNumber, String username, String password){
        super (username,password);
        this.memberId = memberId; 
        this.fullName = fullName; 
        this.sssNumber = sssNumber; 
        this.email = email; 
        this.contactNumber = contactNumber; 
        
    }
    public void viewProile (){
        System.out.println("ID: " + memberId); 
        System.out.println("Name: " + fullName);
         System.out.println("SSS Number: " + sssNumber);
          System.out.println("Email: " + email);
           System.out.println("Contact: " + contactNumber);
    }
    public List<Contribution> viewContribution(){
        return contribution; 
    }
    public LoanApplication applyLoan(int loanId, String loanType, BigDecimal amount, String date){
     LoanApplication loan = new LoanApplication (loanId, loanType, amount,date);
     LoanApplication.add(loan);
     return loan; 
    }
     @Override
    public String getRole() { return "Member"; }

    @Override
    public void showDashboard(MainFrame frame) { frame.showMember(this); }
    
    public int getMemberId(){
        return memberId;
    }
    public String getFullname(){
        return fullName; 
    }
    public String getSSSNumber (){
        return sssNumber; 
    }
    public String getEmail() {
        return email;
    }
    public String getContactNumber(){
        return contactNumber;
    }
    public List<LoanApplication> getLoadnApplications(){
        return loanApplications; 
    }
}
