package johncarlo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminPanel extends JFrame {

    JTable memberTable, contributionTable, loanTable;

    DefaultTableModel memberModel;
    DefaultTableModel contributionModel;
    DefaultTableModel loanModel;

    public AdminPanel() {

        setTitle("SSS Admin Panel");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25, 55, 110));
        header.setPreferredSize(new Dimension(1000, 75));
        header.setBorder(
            BorderFactory.createEmptyBorder(10, 30, 10, 30)
        );

        JLabel title = new JLabel("Admin Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Tahoma", Font.BOLD, 24));

        JButton logout = new JButton("Logout");
        logout.setFont(new Font("Arial", Font.BOLD, 16));
        logout.setBackground(Color.WHITE);
        logout.setForeground(Color.BLACK);
        logout.setFocusPainted(false);
        logout.setPreferredSize(new Dimension(100, 40));

        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        header.add(title, BorderLayout.WEST);
        header.add(logout, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Manage Members", members());
        tabs.addTab("Manage Contributions", contributions());
        tabs.addTab("Review Loans", loans());

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel members() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {
            "ID", "Full Name", "SS Number",
            "Email", "Contact"
        };

        memberModel = new DefaultTableModel(columns, 0);
        memberTable = new JTable(memberModel);
        memberTable.setRowHeight(35);

        panel.add(new JScrollPane(memberTable),
                  BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton add = new JButton("Add Member");
        JButton delete = new JButton("Delete Member");

        buttons.add(add);
        buttons.add(delete);

        panel.add(buttons, BorderLayout.SOUTH);

        add.addActionListener(e -> {

            JTextField name = new JTextField();
            JTextField ss = new JTextField();
            JTextField email = new JTextField();
            JTextField contact = new JTextField();

            Object[] fields = {
                "Full Name:", name,
                "SS Number:", ss,
                "Email:", email,
                "Contact:", contact
            };

            int result = JOptionPane.showConfirmDialog(
                this, fields, "Add Member",
                JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {
                memberModel.addRow(new Object[]{
                    memberModel.getRowCount() + 1,
                    name.getText(),
                    ss.getText(),
                    email.getText(),
                    contact.getText()
                });
            }
        });

        delete.addActionListener(e -> {
            int row = memberTable.getSelectedRow();

            if (row >= 0) {
                memberModel.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Select a member first.");
            }
        });

        return panel;
    }

    private JPanel contributions() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {
            "Member", "Contribution ID",
            "Month", "Amount", "Status"
        };

        contributionModel = new DefaultTableModel(columns, 0);
        contributionTable = new JTable(contributionModel);
        contributionTable.setRowHeight(35);

        panel.add(new JScrollPane(contributionTable),
                  BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton add = new JButton("Add Contribution");
        JButton paid = new JButton("Mark as Paid");

        buttons.add(add);
        buttons.add(paid);

        panel.add(buttons, BorderLayout.SOUTH);

        add.addActionListener(e -> {

            JTextField member = new JTextField();
            JTextField month = new JTextField();
            JTextField amount = new JTextField();

            Object[] fields = {
                "Member:", member,
                "Month:", month,
                "Amount:", amount
            };

            int result = JOptionPane.showConfirmDialog(
                this, fields, "Add Contribution",
                JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {
                contributionModel.addRow(new Object[]{
                    member.getText(),
                    contributionModel.getRowCount() + 1,
                    month.getText(),
                    amount.getText(),
                    "Unpaid"
                });
            }
        });

        paid.addActionListener(e -> {

            int row = contributionTable.getSelectedRow();

            if (row >= 0) {
                contributionModel.setValueAt("Paid", row, 4);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Select a contribution first.");
            }
        });

        return panel;
    }

    private JPanel loans() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {
            "Member", "Loan ID", "Type",
            "Amount", "Date", "Status"
        };

        loanModel = new DefaultTableModel(columns, 0);
        loanTable = new JTable(loanModel);
        loanTable.setRowHeight(35);

        panel.add(new JScrollPane(loanTable),
                  BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton approve = new JButton("Approve");
        JButton reject = new JButton("Reject");

        buttons.add(approve);
        buttons.add(reject);

        panel.add(buttons, BorderLayout.SOUTH);

        approve.addActionListener(e -> {

            int row = loanTable.getSelectedRow();

            if (row >= 0) {
                loanModel.setValueAt("Approved", row, 5);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Select a loan first.");
            }
        });

        reject.addActionListener(e -> {

            int row = loanTable.getSelectedRow();

            if (row >= 0) {
                loanModel.setValueAt("Rejected", row, 5);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Select a loan first.");
            }
        });

        return panel;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AdminPanel().setVisible(true);
        });
    }
}