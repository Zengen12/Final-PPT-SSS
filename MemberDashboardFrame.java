import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class MemberDashboardFrame extends JFrame {

    // Color Palette matching the UI
    private static final Color NAVY_HEADER = new Color(18, 46, 99);
    private static final Color BG_LIGHT_GRAY = new Color(241, 244, 249);
    private static final Color TAB_ACTIVE_BLUE = new Color(28, 100, 184);
    private static final Color TEXT_DARK = new Color(33, 37, 41);
    private static final Color TEXT_MUTED = new Color(108, 117, 125);
    private static final Color BORDER_GRAY = new Color(222, 226, 230);

    // Panel container for switching tabs
    private final JPanel contentCardPanel;
    private final CardLayout cardLayout;
    
    // References to tab labels for active state updates
    private JLabel profileTabLabel;
    private JLabel contributionsTabLabel;
    private JLabel loanTabLabel;

    public MemberDashboardFrame() {
        setTitle("Member Panel - My Profile");
        setSize(960, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Top Navy Header Bar
        add(createHeaderPanel(), BorderLayout.NORTH);

        // 2. Main Content Area
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BG_LIGHT_GRAY);

        JPanel whiteCardSection = new JPanel(new BorderLayout());
        whiteCardSection.setBackground(Color.WHITE);
        whiteCardSection.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_GRAY));

        // Tabs Bar
        whiteCardSection.add(createTabsPanel(), BorderLayout.NORTH);

        // CardLayout container for swapping body contents
        cardLayout = new CardLayout();
        contentCardPanel = new JPanel(cardLayout);
        contentCardPanel.setBackground(Color.WHITE);

        // Add bodies for all tabs
        contentCardPanel.add(createMyProfileBody(), "PROFILE");
        contentCardPanel.add(createMyContributionsBody(), "CONTRIBUTIONS");
        contentCardPanel.add(createApplyForLoanBody(), "LOAN");

        whiteCardSection.add(contentCardPanel, BorderLayout.CENTER);

        mainContainer.add(whiteCardSection, BorderLayout.NORTH);
        add(mainContainer, BorderLayout.CENTER);
        
        // Default to My Profile tab active
        switchTab("PROFILE");
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY_HEADER);
        header.setPreferredSize(new Dimension(0, 68));
        header.setBorder(new EmptyBorder(14, 24, 14, 24));

        JLabel titleLabel = new JLabel("Welcome, Juan Dela Cruz");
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

        profileTabLabel = createTabLabel("My Profile", "PROFILE");
        contributionsTabLabel = createTabLabel("My Contributions", "CONTRIBUTIONS");
        loanTabLabel = createTabLabel("Apply for Loan", "LOAN");

        tabWrapper.add(profileTabLabel);
        tabWrapper.add(contributionsTabLabel);
        tabWrapper.add(loanTabLabel);

        return tabWrapper;
    }

    private JLabel createTabLabel(String text, String cardName) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                switchTab(cardName);
            }
        });
        
        return label;
    }

    private void switchTab(String cardName) {
        cardLayout.show(contentCardPanel, cardName);
        
        // Reset styles for all tabs
        updateTabStyles(profileTabLabel, false);
        updateTabStyles(contributionsTabLabel, false);
        updateTabStyles(loanTabLabel, false);

        if (null != cardName) // Highlight active tab
        switch (cardName) {
            case "PROFILE" -> updateTabStyles(profileTabLabel, true);
            case "CONTRIBUTIONS" -> updateTabStyles(contributionsTabLabel, true);
            case "LOAN" -> updateTabStyles(loanTabLabel, true);
            default -> {
            }
        }
    }

    private void updateTabStyles(JLabel label, boolean isActive) {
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
    }

    private JPanel createMyProfileBody() {
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Color.WHITE);
        body.setBorder(new EmptyBorder(24, 24, 24, 24));

        // --- Profile Table Container with Rounded Border ---
        String[] columns = {"Field", "Details"};
        Object[][] data = {
                {"Member ID", "1"},
                {"Full Name", "Juan Dela Cruz"},
                {"SS Number", "33-1234567-8"},
                {"Email", "juan@email.com"},
                {"Contact Number", "09171234567"}
        };

        DefaultTableModel tableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable profileTable = new JTable(tableModel);
        profileTable.setRowHeight(44);
        profileTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        profileTable.setForeground(TEXT_DARK);
        profileTable.setShowVerticalLines(false);
        profileTable.setShowHorizontalLines(true);
        profileTable.setGridColor(BORDER_GRAY);
        profileTable.setSelectionBackground(Color.WHITE); // Keep selection neutral
        profileTable.setSelectionForeground(TEXT_DARK);
        profileTable.setFillsViewportHeight(true);

        // Hide table header since we just want clean key-value rows
        profileTable.setTableHeader(null);

        // Table Cell Padding & Styling
        profileTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                lbl.setBorder(new EmptyBorder(0, 16, 0, 16));
                if (column == 0) {
                    lbl.setForeground(TEXT_MUTED);
                    lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
                } else {
                    lbl.setForeground(TEXT_DARK);
                    lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
                }
                return lbl;
            }
        });

        // Adjust Column Widths
        profileTable.getColumnModel().getColumn(0).setPreferredWidth(200);
        profileTable.getColumnModel().getColumn(1).setPreferredWidth(620);

        // Wrap table in a rounded-border container aligned left
        JPanel tableBox = new JPanel(new BorderLayout());
        tableBox.setBackground(Color.WHITE);
        tableBox.setBorder(new RoundedBorder(BORDER_GRAY, 8));
        tableBox.setMaximumSize(new Dimension(820, 220));
        tableBox.setPreferredSize(new Dimension(820, 220));
        tableBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        tableBox.add(profileTable, BorderLayout.CENTER);

        body.add(tableBox);
        return body;
    }

    private JPanel createMyContributionsBody() {
        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Color.WHITE);
        body.setBorder(new EmptyBorder(24, 24, 24, 24));
        return body;
    }

    private JPanel createApplyForLoanBody() {
        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Color.WHITE);
        body.setBorder(new EmptyBorder(24, 24, 24, 24));
        return body;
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

    // Custom Rounded Border for the Card Container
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
            new MemberDashboardFrame().setVisible(true);
        });
    }
}
