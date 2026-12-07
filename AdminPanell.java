package johncarlo;

import javax.swing.JOptionPane;

public class AdminPanell extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminPanell.class.getName());

    public AdminPanell() {
        initComponents();
        
        setTitle("SSS Admin DashBoard");
        setSize(1110,700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        lblTitle.setText("Admin Dashboard - admin");
        
        lblTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 25));
        
        lblTitle.setForeground(new java.awt.Color(23, 23, 23));
        
        tabAdmin.setBackground(java.awt.Color.WHITE);
        
        tblMembers.setModel(SSSData.members);
        
        tblContributions.setModel(SSSData.contributions);
        
        tblLoans.setModel(SSSData.loans);
        
        tblMembers.setRowHeight(40);
        
        tblContributions.setRowHeight(40);
        
        tblLoans.setRowHeight(40);
        
        styleButton(btnLogout);
        styleButton(btnAddMember);
        styleButton(btnAddContribution);
        styleButton(btnApprove);
        
        btnDeleteMember.setBackground(java.awt.Color.WHITE);
        
        btnMarkAsPaid.setBackground(java.awt.Color.WHITE);
        
        btnReject.setBackground(java.awt.Color.WHITE);
    }
    
    private void styleButton(javax.swing.JButton btn){
        btn.setBackground(new java.awt.Color(52, 120, 246));
        
        btn.setForeground(java.awt.Color.WHITE);
        btn.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        tabAdmin = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblMembers = new javax.swing.JTable();
        btnAddMember = new javax.swing.JButton();
        btnDeleteMember = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblContributions = new javax.swing.JTable();
        btnAddContribution = new javax.swing.JButton();
        btnMarkAsPaid = new javax.swing.JButton();
        pnlMainn = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblLoans = new javax.swing.JTable();
        btnApprove = new javax.swing.JButton();
        btnReject = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTabbedPane1.setMaximumSize(new java.awt.Dimension(4, 4));
        jTabbedPane1.setMinimumSize(new java.awt.Dimension(4, 4));
        jTabbedPane1.setPreferredSize(new java.awt.Dimension(593, 478));

        tblMembers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Full Name", "SS Number", "Email", "Contact"
            }
        ));
        jScrollPane2.setViewportView(tblMembers);
        if (tblMembers.getColumnModel().getColumnCount() > 0) {
            tblMembers.getColumnModel().getColumn(0).setHeaderValue("ID");
            tblMembers.getColumnModel().getColumn(1).setHeaderValue("Full Name");
            tblMembers.getColumnModel().getColumn(2).setHeaderValue("SS Number");
            tblMembers.getColumnModel().getColumn(3).setHeaderValue("Email");
            tblMembers.getColumnModel().getColumn(4).setHeaderValue("Contact");
        }

        btnAddMember.setText("Add Member");
        btnAddMember.addActionListener(this::btnAddMemberActionPerformed);

        btnDeleteMember.setText("Delete Member");
        btnDeleteMember.addActionListener(this::btnDeleteMemberActionPerformed);

        javax.swing.GroupLayout tabAdminLayout = new javax.swing.GroupLayout(tabAdmin);
        tabAdmin.setLayout(tabAdminLayout);
        tabAdminLayout.setHorizontalGroup(
            tabAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabAdminLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(tabAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1007, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(tabAdminLayout.createSequentialGroup()
                        .addComponent(btnAddMember)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDeleteMember)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        tabAdminLayout.setVerticalGroup(
            tabAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tabAdminLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(tabAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddMember)
                    .addComponent(btnDeleteMember))
                .addGap(46, 46, 46))
        );

        jTabbedPane1.addTab("Manage Members", tabAdmin);

        tblContributions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Member", "Contribution ID", "Month", "Amount", "Status"
            }
        ));
        jScrollPane3.setViewportView(tblContributions);

        btnAddContribution.setText("Add Contribution");
        btnAddContribution.addActionListener(this::btnAddContributionActionPerformed);

        btnMarkAsPaid.setText("Mark as Paid");
        btnMarkAsPaid.addActionListener(this::btnMarkAsPaidActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(btnAddContribution)
                        .addGap(18, 18, 18)
                        .addComponent(btnMarkAsPaid)
                        .addContainerGap(780, Short.MAX_VALUE))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddContribution)
                    .addComponent(btnMarkAsPaid))
                .addGap(58, 58, 58))
        );

        jTabbedPane1.addTab("Manage Contributions", jPanel5);

        tblLoans.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Member", "Loan ID", "Type", "Amount", "Date", "Status"
            }
        ));
        jScrollPane4.setViewportView(tblLoans);

        btnApprove.setText("Approve");
        btnApprove.addActionListener(this::btnApproveActionPerformed);

        btnReject.setText("Reject");
        btnReject.addActionListener(this::btnRejectActionPerformed);

        javax.swing.GroupLayout pnlMainnLayout = new javax.swing.GroupLayout(pnlMainn);
        pnlMainn.setLayout(pnlMainnLayout);
        pnlMainnLayout.setHorizontalGroup(
            pnlMainnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainnLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(pnlMainnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 1009, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlMainnLayout.createSequentialGroup()
                        .addComponent(btnApprove)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReject)))
                .addGap(0, 15, Short.MAX_VALUE))
        );
        pnlMainnLayout.setVerticalGroup(
            pnlMainnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainnLayout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlMainnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnApprove)
                    .addComponent(btnReject))
                .addGap(54, 54, 54))
        );

        jTabbedPane1.addTab("Review Loans", pnlMainn);

        jPanel1.setBackground(java.awt.Color.blue);

        lblTitle.setBackground(new java.awt.Color(51, 51, 255));
        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Admin DashBoard - admin");
        lblTitle.setMaximumSize(new java.awt.Dimension(4, 4));
        lblTitle.setMinimumSize(new java.awt.Dimension(4, 4));
        lblTitle.setPreferredSize(new java.awt.Dimension(188, 17));

        btnLogout.setText("Logout");
        btnLogout.setMaximumSize(new java.awt.Dimension(4, 4));
        btnLogout.setMinimumSize(new java.awt.Dimension(4, 4));
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 502, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 425, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 6, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 577, Short.MAX_VALUE)
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteMemberActionPerformed
        int row = tblMembers.getSelectedRow();
        
        if (row >= 0){
            
    SSSData.members.removeRow(row);
    
    JOptionPane.showMessageDialog(this, "Member Deleted!");
    
        }else{
            
    JOptionPane.showMessageDialog(this, "Please select a member!");
        }
    }//GEN-LAST:event_btnDeleteMemberActionPerformed

    private void btnAddMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddMemberActionPerformed
        
        String name = JOptionPane.showInputDialog(this, "Enter Full Name:");
        
         if (name == null || name.trim().isEmpty()) {
        return;
    }

    String ss = JOptionPane.showInputDialog(this, "Enter SS Number:");

    String email = JOptionPane.showInputDialog(this, "Enter Email:");

    String contact = JOptionPane.showInputDialog(this, "Enter Contact Number:");

    if (ss == null || email == null || contact == null) {
        return;
    }

    SSSData.members.addRow(new Object[]{
        SSSData.members.getRowCount() + 1, name, ss, email, contact});

    JOptionPane.showMessageDialog(this, "Member Added Successfully!");

    }//GEN-LAST:event_btnAddMemberActionPerformed

    private void btnAddContributionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddContributionActionPerformed
        
        String member = JOptionPane.showInputDialog(this, "Enter Member Name:");
        
        if (member == null || member.trim().isEmpty()){
            return;
        }
        
        String month = JOptionPane.showInputDialog(this, "Enter Month:");
        
        String amount = JOptionPane.showInputDialog(this, "Enter Amount:");
        
        if (month == null || amount == null){
            return;
        }
        
        try {
            double value = Double.parseDouble(amount);
            
            if (value <= 0){
                throw new NumberFormatException();
            }
            
        SSSData.contributions.addRow(new Object[]{
            member,
        
        SSSData.contributions.getRowCount() + 1, month, String.format("%.2f", value), "Unpaid"});
        
        JOptionPane.showMessageDialog(this, "Contribution Added!");

        } catch (NumberFormatException e){
            
        JOptionPane.showMessageDialog(this, "Enter a valid amount!");
        }
    }//GEN-LAST:event_btnAddContributionActionPerformed

    private void btnMarkAsPaidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMarkAsPaidActionPerformed
        
        int row = tblContributions.getSelectedRow();
        
        if (row >= 0){
      
    SSSData.contributions.setValueAt("Paid", row, 4);
    
    JOptionPane.showMessageDialog(this, "Contribution Marked as Paid!");
    
        }else{
            
    JOptionPane.showMessageDialog(this, "Select a contribution first!");
        }
    }//GEN-LAST:event_btnMarkAsPaidActionPerformed

    private void btnApproveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApproveActionPerformed
        
        int row = tblLoans.getSelectedRow();
        
        if (row >= 0){
            
    SSSData.loans.setValueAt("Approved", row, 5);
    
    JOptionPane.showMessageDialog(this, "Loan Approved!");
    
        }else{
            
    JOptionPane.showMessageDialog(this, "Select a loan!");
        }
    }//GEN-LAST:event_btnApproveActionPerformed

    private void btnRejectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRejectActionPerformed
        
        int row = tblLoans.getSelectedRow();
        
        if (row >= 0){
            
    SSSData.loans.setValueAt("Rejected", row, 5);
    
    JOptionPane.showMessageDialog(this, "Loan Rejected!");
    
        }else{
    JOptionPane.showMessageDialog(this, "Select a loan!");
        }
    }//GEN-LAST:event_btnRejectActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    public static void main(String args[]) {
  
        java.awt.EventQueue.invokeLater(() -> new AdminPanell().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddContribution;
    private javax.swing.JButton btnAddMember;
    private javax.swing.JButton btnApprove;
    private javax.swing.JButton btnDeleteMember;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMarkAsPaid;
    private javax.swing.JButton btnReject;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlMainn;
    private javax.swing.JPanel tabAdmin;
    private javax.swing.JTable tblContributions;
    private javax.swing.JTable tblLoans;
    private javax.swing.JTable tblMembers;
    // End of variables declaration//GEN-END:variables
}
