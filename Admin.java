
package Admin;
import java.util.ArrayList;
import java.util.List; 

public class Admin extends User {
    private int adminId; 
    private String username; 
    private String password; 
    
    private List<Member> members = new ArrayList<>(); 
    private List<Contribution> contribution = new ArrayList<>();
    private List<LoanApplication>loanApplications = new ArrayList<>(); 
    
    public Admin(int adminId, String username,String password){
        super(username,password);
        this.adminId = adminId; 
       
        
    }
    
    public void manageMembers(){
        
    }
    public void manageContributions(){
        
    }
    public void reviewLoan(LoanApplication loan, boolean approve ){
        loan.setStatus(approve ? "Approve" : "Rejected"); 
    }
    @Override
    public String getRole() { return "Admin"; }

    @Override
    public void showDashboard(MainFrame frame) { frame.showAdmin(this); }
    
    public int getAdminId() {
        return adminId;
    }
    public String getUsername(){
        return username;
    }
    public List<Member> getMembers(){
        return members;
    }
    public List<Contribution> getContribution(){
        return contribution;
    }
    public List<LoanApplication> getLoanApplications() {
        return loanApplications;
    }
    
    
    }


