import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class AdminDashboardFrame extends JFrame {

    // Color Palette matching the UI
    private static final Color NAVY_HEADER = new Color(18, 46, 99);
    private static final Color BG_LIGHT_GRAY = new Color(241, 244, 249);
    private static final Color TAB_ACTIVE_BLUE = new Color(28, 100, 184);
    private static final Color TEXT_DARK = new Color(33, 37, 41);
    private static final Color TEXT_MUTED = new Color(108, 117, 125);
    private static final Color BORDER_GRAY = new Color(222, 226, 230);
    private static final Color STATUS_PENDING = new Color(194, 146, 56);

    private JTable loanTable;
    private DefaultTableModel tableModel;

    public AdminDashboardFrame() {
        setTitle("Admin Dashboard - admin");
        setSize(960, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Top Navy Header Bar
        add(createHeaderPanel(), BorderLayout.NORTH);

        // 2. Main Content Area (White top section + Light Gray bottom background)
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BG_LIGHT_GRAY);

        JPanel whiteCardSection = new JPanel(new BorderLayout());
        whiteCardSection.setBackground(Color.WHITE);
        whiteCardSection.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_GRAY));

        // Tabs Bar
        whiteCardSection.add(createTabsPanel(), BorderLayout.NORTH);

        // Center Table & Action Buttons
        whiteCardSection.add(createReviewLoansBody(), BorderLayout.CENTER);

        mainContainer.add(whiteCardSection, BorderLayout.NORTH);
        add(mainContainer, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY_HEADER);
        header.setPreferredSize(new Dimension(0, 68));
        header.setBorder(new EmptyBorder(14, 24, 14, 24));

        JLabel titleLabel = new JLabel("Admin Dashboard - admin");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

        RoundedButton logoutBtn = new RoundedButton("Logout", Color.WHITE, TEXT_DARK, null, 8);
        logoutBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        logoutBtn.setPreferredSize(new Dimension(86, 36));
        logoutBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Logging out..."));

        header.add(titleLabel, BorderLayout.WEST);
        header.add(logoutBtn, BorderLayout.EAST);
        return header;
    }

    private JPanel createTabsPanel() {
        JPanel tabWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 28, 0));
        tabWrapper.setBackground(Color.WHITE);
        tabWrapper.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(16, 16, 0, 16),
                new MatteBorder(0, 0, 1, 0, BORDER_GRAY)
        ));

        tabWrapper.add(createTabLabel("Manage Members", false));
        tabWrapper.add(createTabLabel("Manage Contributions", false));
        tabWrapper.add(createTabLabel("Review Loans", true));

        return tabWrapper;
    }

    private JLabel createTabLabel(String text, boolean isActive) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (isActive) {
            label.setForeground(TAB_ACTIVE_BLUE);
            label.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 0, 3, 0, TAB_ACTIVE_BLUE),
                    new EmptyBorder(8, 12, 10, 12)
            ));
        } else {
            label.setForeground(TEXT_MUTED);
            label.setBorder(new EmptyBorder(8, 4, 13, 4));
        }
        return label;
    }

    private JPanel createReviewLoansBody() {
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Color.WHITE);
        body.setBorder(new EmptyBorder(24, 24, 24, 24));

        // --- Table Container with Rounded Border ---
        String[] columns = {"Member", "Loan ID", "Type", "Amount", "Date", "Status"};
        Object[][] data = {
                {"Juan Dela Cruz", "1", "Salary Loan", "5000.00", "2026-11-20", "Pending"}
        };

        tableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        loanTable = new JTable(tableModel);
        loanTable.setRowHeight(44);
        loanTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        loanTable.setForeground(TEXT_DARK);
        loanTable.setShowVerticalLines(false);
        loanTable.setShowHorizontalLines(true);
        loanTable.setGridColor(BORDER_GRAY);
        loanTable.setSelectionBackground(new Color(235, 243, 255));
        loanTable.setSelectionForeground(TEXT_DARK);
        loanTable.setFillsViewportHeight(true);

        // Table Header Styling
        JTableHeader tableHeader = loanTable.getTableHeader();
        tableHeader.setPreferredSize(new Dimension(0, 40));
        tableHeader.setBackground(Color.WHITE);
        tableHeader.setReorderingAllowed(false);
        tableHeader.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                lbl.setBackground(Color.WHITE);
                lbl.setForeground(TEXT_DARK);
                lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        new MatteBorder(0, 0, 1, 0, BORDER_GRAY),
                        new EmptyBorder(0, 14, 0, 14)
                ));
                return lbl;
            }
        });

        // Table Cell Padding & Custom Status Color
        loanTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                lbl.setBorder(new EmptyBorder(0, 14, 0, 14));
                if (column == 5) { // Status Column
                    String status = value != null ? value.toString() : "";
                    if ("Pending".equalsIgnoreCase(status)) {
                        lbl.setForeground(STATUS_PENDING);
                    } else if ("Approved".equalsIgnoreCase(status)) {
                        lbl.setForeground(new Color(25, 135, 84));
                    } else if ("Rejected".equalsIgnoreCase(status)) {
                        lbl.setForeground(new Color(220, 53, 69));
                    }
                } else {
                    lbl.setForeground(TEXT_DARK);
                }
                return lbl;
            }
        });

        // Adjust Column Widths to match proportions
        int[] colWidths = {190, 90, 150, 110, 130, 130};
        for (int i = 0; i < colWidths.length; i++) {
            loanTable.getColumnModel().getColumn(i).setPreferredWidth(colWidths[i]);
        }

        // Wrap table in a rounded-border container aligned left
        JPanel tableBox = new JPanel(new BorderLayout());
        tableBox.setBackground(Color.WHITE);
        tableBox.setBorder(new RoundedBorder(BORDER_GRAY, 8));
        tableBox.setMaximumSize(new Dimension(820, 88));
        tableBox.setPreferredSize(new Dimension(820, 88));
        tableBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        tableBox.add(tableHeader, BorderLayout.NORTH);
        tableBox.add(loanTable, BorderLayout.CENTER);

        body.add(tableBox);
        body.add(Box.createVerticalStrut(18));

        // --- Action Buttons Row ---
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonRow.setBackground(Color.WHITE);
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        RoundedButton approveBtn = new RoundedButton("Approve", TAB_ACTIVE_BLUE, Color.WHITE, null, 8);
        approveBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        approveBtn.setPreferredSize(new Dimension(94, 38));

        RoundedButton rejectBtn = new RoundedButton("Reject", Color.WHITE, TEXT_DARK, BORDER_GRAY, 8);
        rejectBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        rejectBtn.setPreferredSize(new Dimension(82, 38));

        // Interactive button behavior
        approveBtn.addActionListener(e -> updateLoanStatus("Approved"));
        rejectBtn.addActionListener(e -> updateLoanStatus("Rejected"));

        buttonRow.add(approveBtn);
        buttonRow.add(Box.createHorizontalStrut(10));
        buttonRow.add(rejectBtn);

        body.add(buttonRow);
        return body;
    }

    private void updateLoanStatus(String newStatus) {
        int selectedRow = loanTable.getSelectedRow();
        if (selectedRow == -1) {
            selectedRow = 0; // Default to first row if none clicked
        }
        tableModel.setValueAt(newStatus, selectedRow, 5);
    }

    // Custom Rounded Button for modern flat UI look
    static class RoundedButton extends JButton {
        private final Color bgColor;
        private final Color borderColor;
        private final int radius;

        public RoundedButton(String text, Color bgColor, Color fgColor, Color borderColor, int radius) {
            super(text);
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            this.radius = radius;
            setForeground(fgColor);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color fill = getModel().isPressed() ? bgColor.darker()
                    : (getModel().isRollover() ? blend(bgColor, Color.BLACK, 0.05f) : bgColor);

            g2.setColor(fill);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));

            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
            }
            g2.dispose();
            super.paintComponent(g);
        }

        private Color blend(Color c1, Color c2, float ratio) {
            float ir = 1.0f - ratio;
            return new Color(
                    (int) (c1.getRed() * ir + c2.getRed() * ratio),
                    (int) (c1.getGreen() * ir + c2.getGreen() * ratio),
                    (int) (c1.getBlue() * ir + c2.getBlue() * ratio)
            );
        }
    }

    // Custom Rounded Border for the Table Container
    static class RoundedBorder extends AbstractBorder {
        private final Color color;
        private final int radius;

        public RoundedBorder(Color color, int radius) {
            this.color = color;
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.draw(new RoundRectangle2D.Float(x, y, width - 1, height - 1, radius, radius));
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(1, 1, 1, 1);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AdminDashboardFrame().setVisible(true);
        });
    }
}
