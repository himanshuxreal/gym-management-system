package gym.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Dark Mode Main Frame with animated sidebar.
 */
public class MainFrame extends JFrame {

    private JPanel contentPanel;
    private CardLayout cardLayout;
    private JButton activeButton;

    public MainFrame() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Gym Management System");
        setSize(1280, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 650));

        // Dark root panel
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UIConstants.BG_DARK);
        setContentPane(root);

        root.add(createSidebar(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UIConstants.BG_DARK);

        contentPanel.add(new DashboardPanel(),      "Dashboard");
        contentPanel.add(new MemberPanel(),         "Members");
        contentPanel.add(new TrainerPanel(),        "Trainers");
        contentPanel.add(new MembershipPlanPanel(), "Plans");
        contentPanel.add(new AttendancePanel(),     "Attendance");
        contentPanel.add(new PaymentPanel(),        "Payments");
        contentPanel.add(new ReportPanel(),         "Reports");

        root.add(contentPanel, BorderLayout.CENTER);
        cardLayout.show(contentPanel, "Dashboard");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(UIConstants.BG_SIDEBAR);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Right border accent line
                g2.setColor(UIConstants.BORDER);
                g2.fillRect(getWidth() - 1, 0, 1, getHeight());
                g2.dispose();
            }
        };
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 0));
        sidebar.setOpaque(false);

        // ===== Logo =====
        JPanel logoPanel = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(UIConstants.BG_SIDEBAR_HEAD);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Accent bottom border
                g2.setColor(UIConstants.ACCENT);
                g2.fillRect(0, getHeight() - 2, getWidth(), 2);
                g2.dispose();
            }
        };
        logoPanel.setMaximumSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 75));
        logoPanel.setPreferredSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 75));
        logoPanel.setOpaque(false);

        JPanel logoInner = new JPanel(new GridBagLayout());
        logoInner.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;

        JLabel logoLabel = new JLabel("GYM MANAGER");
        logoLabel.setFont(UIConstants.FONT_LOGO);
        logoLabel.setForeground(UIConstants.ACCENT);
        logoInner.add(logoLabel, gbc);

        gbc.gridy = 1;
        JLabel logoSub = new JLabel("Pro Edition");
        logoSub.setFont(new Font("Calibri", Font.ITALIC, 11));
        logoSub.setForeground(UIConstants.TEXT_SECONDARY);
        logoInner.add(logoSub, gbc);

        logoPanel.add(logoInner, BorderLayout.CENTER);
        sidebar.add(logoPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // Section Label
        JLabel navLabel = new JLabel("  NAVIGATION");
        navLabel.setFont(new Font("Calibri", Font.BOLD, 10));
        navLabel.setForeground(UIConstants.TEXT_SECONDARY);
        navLabel.setMaximumSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 24));
        navLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(navLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 6)));

        // Menu items
        String[][] menuItems = {
            {"Dashboard", "Dashboard"},
            {"Members", "Members"},
            {"Trainers", "Trainers"},
            {"Plans", "Plans"},
            {"Attendance", "Attendance"},
            {"Payments", "Payments"},
            {"Reports", "Reports"}
        };

        for (String[] item : menuItems) {
            JButton btn = createSidebarButton(item[0], item[1]);
            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 3)));
            if (item[1].equals("Dashboard")) {
                activeButton = btn;
                setButtonActive(btn, true);
            }
        }

        // Divider + Logout
        sidebar.add(Box.createVerticalGlue());
        JSeparator sep = new JSeparator();
        sep.setForeground(UIConstants.BORDER);
        sep.setMaximumSize(new Dimension(UIConstants.SIDEBAR_WIDTH - 30, 1));
        sidebar.add(sep);
        sidebar.add(Box.createRigidArea(new Dimension(0, 8)));

        JButton logoutBtn = createSidebarButton("Logout", "Logout");
        logoutBtn.setForeground(UIConstants.DANGER);
        sidebar.add(logoutBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        return sidebar;
    }

    private JButton createSidebarButton(String text, String card) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Active left accent bar
                if (getBackground().equals(UIConstants.BG_HOVER)) {
                    g2.setColor(UIConstants.ACCENT);
                    g2.fillRect(0, 0, 3, getHeight());
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(UIConstants.FONT_SIDEBAR);
        btn.setForeground(UIConstants.TEXT_SECONDARY);
        btn.setBackground(UIConstants.BG_SIDEBAR);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 44));
        btn.setPreferredSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 44));
        btn.setBorder(BorderFactory.createEmptyBorder(0, 22, 0, 0));

        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                if (btn != activeButton) {
                    btn.setBackground(UIConstants.BG_HOVER);
                    btn.setForeground(UIConstants.TEXT_PRIMARY);
                    btn.repaint();
                }
            }
            @Override public void mouseExited(MouseEvent e) {
                if (btn != activeButton) {
                    btn.setBackground(UIConstants.BG_SIDEBAR);
                    btn.setForeground(UIConstants.TEXT_SECONDARY);
                    btn.repaint();
                }
            }
        });

        if (card.equals("Logout")) {
            btn.addActionListener(e -> {
                int c = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                        "Logout", JOptionPane.YES_NO_OPTION);
                if (c == JOptionPane.YES_OPTION) { dispose(); new LoginFrame().setVisible(true); }
            });
        } else {
            btn.addActionListener(e -> {
                cardLayout.show(contentPanel, card);
                if (activeButton != null) setButtonActive(activeButton, false);
                setButtonActive(btn, true);
                activeButton = btn;
            });
        }
        return btn;
    }

    private void setButtonActive(JButton btn, boolean active) {
        if (active) {
            btn.setBackground(UIConstants.BG_HOVER);
            btn.setForeground(UIConstants.ACCENT);
            btn.setFont(UIConstants.FONT_SIDEBAR_BOLD);
        } else {
            btn.setBackground(UIConstants.BG_SIDEBAR);
            btn.setForeground(UIConstants.TEXT_SECONDARY);
            btn.setFont(UIConstants.FONT_SIDEBAR);
        }
        btn.repaint();
    }
}
