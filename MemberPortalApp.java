

package com.mycompany.memberportalsystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;






public class MemberPortalApp {

    public static void main(String[] args) {
         SwingUtilities.invokeLater(() -> {
           LoginWindow window =  new LoginWindow();
           window.setVisible(true);
       
       });
        
    }
}

class LoginWindow extends JFrame {
    
    private final Color NAVY = new Color(7,43,89);
    
    
    public  LoginWindow() {
        setTitle("MemberPortalSystem - Login");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
    // Healer 
    
    JPanel header = new JPanel();
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(16, 20, 16, 20));
        JLabel title = new JLabel("Member Portal Login");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.add(title);
        add(header, BorderLayout.NORTH);
        
     // Form
     
     JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(20, 35, 20, 35));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridx = 0;
        
         gbc.gridy = 0;
        form.add(new JLabel("Member Name / Username:"), gbc);
        
        gbc.gridy = 1;
        JTextField userField = new JTextField("Juan Dela Cruz");
        userField.setPreferredSize(new Dimension(240, 34));
        form.add(userField, gbc);
        
        gbc.gridy = 2;
        form.add(new JLabel("Password:"), gbc);
        
      gbc.gridy = 3;
        JPasswordField passField = new JPasswordField("12345");
        passField.setPreferredSize(new Dimension(240, 34));
        form.add(passField, gbc);
        
       gbc.gridy = 4;
        gbc.insets = new Insets(15, 0, 0, 0);
        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(NAVY);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        loginBtn.setPreferredSize(new Dimension(240, 38));
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        
    
    
        

 loginBtn.addActionListener(e -> {
            String name = userField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ilagay ang iyong pangalan.");
            } else {
                new MemberDashboard(name).setVisible(true);
                dispose();
            }
        });

        form.add(loginBtn, gbc);
        add(form, BorderLayout.CENTER);
    }
}

// ==========================================
// 2. MAIN DASHBOARD (KAMUKHA NG LARAWAN)
// ==========================================
class MemberDashboard extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentCards;
    private JLabel tabProfile, tabContributions, tabLoan;
    private final Color NAVY = new Color(7, 43, 89);

    public MemberDashboard(String memberName) {
        setTitle("MemberPanel - My Contributions");
        setSize(860, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Top Navy Header Bar
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel welcomeLabel = new JLabel("Welcome, " + memberName);
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        headerPanel.add(welcomeLabel, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(Color.WHITE);
        logoutBtn.setForeground(new Color(31, 41, 55));
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorder(new EmptyBorder(8, 18, 8, 18));
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> {
            new LoginWindow().setVisible(true);
            dispose();
        });
        headerPanel.add(logoutBtn, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Body Panel
        JPanel bodyPanel = new JPanel(new BorderLayout());
        JPanel panel    =  new JPanel();
        panel.add(new JLabel("Apply for Loan"));
        bodyPanel.setBackground(Color.WHITE);
        bodyPanel.setBorder(new EmptyBorder(15, 25, 25, 25));

        // Navigation Tabs
        JPanel tabBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 0));
        tabBar.setBackground(Color.WHITE);
        tabBar.setBorder(new MatteBorder(0, 0, 1, 0, new Color(229, 231, 235)));

        tabProfile = createTab("My Profile", "PROFILE");
        tabContributions = createTab("My Contributions", "CONTRIBUTIONS");
        tabLoan = createTab("Apply for Loan", "LOAN");

        tabBar.add(tabProfile);
        tabBar.add(tabContributions);
        tabBar.add(tabLoan);
        bodyPanel.add(tabBar, BorderLayout.NORTH);

        // CardLayout para magpalit ng screen kapag pinindot ang tabs
        cardLayout = new CardLayout();
        contentCards = new JPanel(cardLayout);
        contentCards.setBackground(Color.WHITE);
        contentCards.setBorder(new EmptyBorder(20, 0, 0, 0));

        contentCards.add(createProfileView(memberName), "PROFILE");
        contentCards.add(createContributionsView(), "CONTRIBUTIONS");
        contentCards.add(createLoanView(), "LOAN");

        bodyPanel.add(contentCards, BorderLayout.CENTER);
        add(bodyPanel, BorderLayout.CENTER);

        // Default view: My Contributions
        selectTab("CONTRIBUTIONS");
    }
    private JLabel createTab(String text, String cardKey) {
        JLabel label = new JLabel(text);
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectTab(cardKey);
            }
        });
        return label;
    }

    private void selectTab(String activeKey) {
        cardLayout.show(contentCards, activeKey);
        updateTabStyle(tabProfile, activeKey.equals("PROFILE"));
        updateTabStyle(tabContributions, activeKey.equals("CONTRIBUTIONS"));
        updateTabStyle(tabLoan, activeKey.equals("LOAN"));
    }

    private void updateTabStyle(JLabel label, boolean active) {
        if (active) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(NAVY);
            label.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 3, 0, NAVY),
                new EmptyBorder(0, 4, 10, 4)
            ));
        } else {
            label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            label.setForeground(new Color(75, 85, 99));
            label.setBorder(new EmptyBorder(0, 4, 13, 4));
        }
    }

    // TAB 1: My Profile
    private JPanel createProfileView(String memberName) {
        JPanel box = new JPanel(new GridLayout(4, 2, 15, 12));
        box.setBackground(Color.WHITE);
        box.setBorder(new CompoundBorder(
            new LineBorder(new Color(229, 231, 235), 1),
            new EmptyBorder(20, 20, 20, 20)
        ));

        box.add(new JLabel("Full Name:"));
        box.add(new JLabel(memberName));
        box.add(new JLabel("Member ID:"));
        box.add(new JLabel("Status:"));
        box.add(new JLabel("Active"));
        box.add(new JLabel("Total Paid Contributions:"));
        

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrapper.setBackground(Color.WHITE);
        wrapper.add(box);
        return wrapper;
    }

    // TAB 2: My Contributions (Eksaktong table sa screenshot)
    private JPanel createContributionsView() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        String[] columns = {"ID", "Month", "Amount", "Status"};
        

        DefaultTableModel model = new DefaultTableModel(columns,0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(229, 231, 235));

        JTableHeader header = table.getTableHeader();
        header.setBackground(Color.WHITE);
        header.setForeground(new Color(31, 41, 55));
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(0, 40));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(JLabel.LEFT);
        
DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean isSel, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, isSel, hasFocus, row, col);
                setBorder(new EmptyBorder(0, 12, 0, 12));
                if (col == 3 && val != null) {
                    if (val.toString().equalsIgnoreCase("Paid")) {
                        c.setForeground(new Color(46, 125, 50));
                    } else {
                        c.setForeground(new Color(217, 119, 6));
                    }
                } else {
                    c.setForeground(new Color(55, 65, 81));
                }
                return c;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(new Color(229, 231, 235), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setPreferredSize(new Dimension(780, 122));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.add(scrollPane, BorderLayout.NORTH);
        panel.add(topPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createLoanView() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
            new LineBorder(new Color(229, 231, 235), 1),
            new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Loan Amount:"), gbc);
        gbc.gridx = 1;
        JTextField amountField = new JTextField(15);
        form.add(amountField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Payment Term:"), gbc);
        gbc.gridx = 1;
        String[] terms = {"6 Months", "12 Months", "24 Months"};
        JComboBox<String> termBox = new JComboBox<>(terms);
        form.add(termBox, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("Purpose:"), gbc);
        gbc.gridx = 1;
        JTextField purposeField = new JTextField(15);
        form.add(purposeField, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        JButton submitBtn = new JButton("Submit Loan Application");
        submitBtn.setBackground(NAVY);
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.addActionListener(e -> {
            if (amountField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the loan amount.");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Your loan application has been successfully submitted." + amountField.getText() + " (" + termBox.getSelectedItem() + ")!");
                amountField.setText("");
                purposeField.setText("");
            }
        });
        form.add(submitBtn, gbc);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrapper.setBackground(Color.WHITE);
        wrapper.add(form);
        return wrapper;
    }
}
    


        

       