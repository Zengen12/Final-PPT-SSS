package sss_loginsystem;

import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class MemberPanel extends JFrame {

    private final Color NAVY = new Color(15, 44, 94);
    private final Color BLUE_ACCENT = new Color(24, 100, 171);
    private final Color BG_LIGHT = new Color(245, 247, 250);
    private DefaultTableModel profileTableModel;
    private JLabel welcomeLabel;
    private String fullName;
    private String userId;
    private String sssNumber;
    private String email;
    private String mobile;
    private String dob;

    public MemberPanel(String userId, String fullName, String sssNumber, String email, String mobile, String dob) {
        setTitle("MemberPanel");
        setSize(950, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_LIGHT);
        this.userId = userId;
        this.fullName = fullName;
        this.sssNumber = sssNumber;
        this.email = email;
        this.mobile = mobile;
        this.dob = dob;
        // 1. Top Header Bar
        add(createHeader(), BorderLayout.NORTH);

        // 2. Main Content with Tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Tahoma", Font.BOLD, 13));
        tabs.setBackground(Color.WHITE);
        tabs.setBorder(new EmptyBorder(15, 25, 25, 25));

        tabs.addTab("My Profile", createProfileTab());
        tabs.addTab("My Contributions", createContributionsTab());
        tabs.addTab("Apply for Loan", createLoanTab());

        // Start on "Apply for Loan" (index 2) or change to 0 for "My Profile"
        tabs.setSelectedIndex(0);

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel welcomeLabel = new JLabel("Welcome: " + fullName);
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Tahoma", Font.BOLD, 18));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(Color.WHITE);
        logoutBtn.setForeground(Color.BLACK);
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Logged out!");
            dispose();
        });

        header.add(welcomeLabel, BorderLayout.WEST);
        header.add(logoutBtn, BorderLayout.EAST);
        return header;
    }

    private JPanel createProfileTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 10, 20, 10));

        String[][] profileData = {
            {"User ID", userId},
            {"Full Name", fullName},
            {"SS Number", sssNumber},
            {"Email", email},
            {"Contact Number", mobile},
            {"Date of Birth", dob}
        };
        String[] columns = {"Field", "Details"};

        profileTableModel = new DefaultTableModel(profileData, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(profileTableModel);
        table.setRowHeight(36);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setTableHeader(null);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(600, 200));

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wrapper.setBackground(Color.WHITE);
        wrapper.add(scroll);

        panel.add(wrapper, BorderLayout.NORTH);
        return panel;
    }

    private void openEditProfileDialog() {
        String currentName = String.valueOf(profileTableModel.getValueAt(1, 1));
        String currentEmail = String.valueOf(profileTableModel.getValueAt(3, 1));
        String currentContact = String.valueOf(profileTableModel.getValueAt(4, 1));

        JTextField nameField = new JTextField(currentName, 24);
        JTextField emailField = new JTextField(currentEmail, 24);
        JTextField contactField = new JTextField(currentContact, 24);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Contact Number:"));
        formPanel.add(contactField);

        while (true) {
            int result = JOptionPane.showConfirmDialog(
                    this,
                    formPanel,
                    "Edit Profile",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            String updatedName = nameField.getText().trim();
            String updatedEmail = emailField.getText().trim();
            String updatedContact = contactField.getText().trim();

            if (updatedName.isEmpty() || updatedEmail.isEmpty() || updatedContact.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Full Name, Email, and Contact Number cannot be empty.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            profileTableModel.setValueAt(updatedName, 1, 1);
            profileTableModel.setValueAt(updatedEmail, 3, 1);
            profileTableModel.setValueAt(updatedContact, 4, 1);
            welcomeLabel.setText("Welcome, " + updatedName);
            return;
        }
    }

    private JPanel createContributionsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 10, 20, 10));

        String[] cols = {"Contribution ID", "Month", "Amount", "Status"};

        JTable table = new JTable(new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        table.setRowHeight(30);
        table.getTableHeader().setReorderingAllowed(false);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createLoanTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 10, 20, 10));

        // Top Form Row: Loan Type, Amount, Submit Button
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        formPanel.setBackground(Color.WHITE);

        JPanel typeGroup = new JPanel(new GridLayout(2, 1, 0, 4));
        typeGroup.setBackground(Color.WHITE);
        JComboBox<String> loanTypeBox = new JComboBox<>(new String[]{
            "Salary Loan", "Emergency Loan", "Multi-Purpose Loan"
        });
        loanTypeBox.setPreferredSize(new Dimension(220, 35));
        typeGroup.add(new JLabel("Loan Type"));
        typeGroup.add(loanTypeBox);

        JPanel amountGroup = new JPanel(new GridLayout(2, 1, 0, 4));
        amountGroup.setBackground(Color.WHITE);
        JTextField amountField = new JTextField("5000.00");
        amountField.setPreferredSize(new Dimension(180, 35));
        amountGroup.add(new JLabel("Amount"));
        amountGroup.add(amountField);

        JButton submitBtn = new JButton("Submit Application");
        submitBtn.setBackground(BLUE_ACCENT);
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setPreferredSize(new Dimension(160, 35));

        // Table below form
        String[] cols = {"Loan ID", "Type", "Amount", "Date", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable loanTable = new JTable(tableModel);
        loanTable.setRowHeight(32);

        submitBtn.addActionListener(e -> {
            String type = (String) loanTypeBox.getSelectedItem();
            String amountText = amountField.getText().trim();
            try {
                double amount = Double.parseDouble(amountText);
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Enter a valid amount greater than 0.");
                    return;
                }
                int nextId = tableModel.getRowCount() + 1;
                String formattedAmount = String.format("%.2f", amount);
                String today = LocalDate.now().toString();

                tableModel.addRow(new Object[]{nextId, type, formattedAmount, today, "Pending"});
                JOptionPane.showMessageDialog(this, "Loan application submitted!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for Amount.");
            }
        });

        // Align button near bottom of inputs
        JPanel btnWrapper = new JPanel(new BorderLayout());
        btnWrapper.setBackground(Color.WHITE);
        btnWrapper.add(new JLabel(" "), BorderLayout.NORTH);
        btnWrapper.add(submitBtn, BorderLayout.SOUTH);

        formPanel.add(typeGroup);
        formPanel.add(amountGroup);
        formPanel.add(btnWrapper);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(loanTable), BorderLayout.CENTER);
        return panel;
    }

    private static double loanRate(String loanType) {
        switch (loanType) {
            case "Emergency Loan ":
                return .050;
            case "Multi-purpose Loan":
                return 0.80;
            default:
                return 1.00;
        }
    }

}
