package gym.ui;

import gym.service.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Dark Mode Dashboard Panel with animated stat cards.
 */
public class DashboardPanel extends JPanel {

    private final MemberService memberService;
    private final TrainerService trainerService;
    private final PaymentService paymentService;

    private JLabel membersValue, trainersValue, revenueValue, pendingValue;

    // Card animation
    private Timer cardAnimTimer;
    private float cardScale = 0.0f;

    public DashboardPanel() {
        memberService = new MemberService();
        trainerService = new TrainerService();
        paymentService = new PaymentService();
        setBackground(UIConstants.BG_DARK);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));
        initComponents();
        refreshData();
    }

    private void initComponents() {
        // ===== Header bar =====
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titleGroup = new JPanel();
        titleGroup.setOpaque(false);
        titleGroup.setLayout(new BoxLayout(titleGroup, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);

        JLabel subLabel = new JLabel("Overview of gym activity");
        subLabel.setFont(new Font("Calibri", Font.PLAIN, 13));
        subLabel.setForeground(UIConstants.TEXT_SECONDARY);

        titleGroup.add(titleLabel);
        titleGroup.add(Box.createRigidArea(new Dimension(0, 4)));
        titleGroup.add(subLabel);
        header.add(titleGroup, BorderLayout.WEST);

        JButton refreshBtn = UIConstants.createStyledButton("Refresh", UIConstants.ACCENT);
        refreshBtn.setForeground(new Color(10, 10, 16));
        refreshBtn.addActionListener(e -> refreshData());
        header.add(refreshBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ===== Stat Cards =====
        membersValue  = makeValueLabel("0");
        trainersValue = makeValueLabel("0");
        revenueValue  = makeValueLabel("Rs.0");
        pendingValue  = makeValueLabel("Rs.0");

        JPanel cardsRow = new JPanel(new GridLayout(1, 4, 16, 0));
        cardsRow.setOpaque(false);
        cardsRow.add(buildCard("TOTAL MEMBERS",  membersValue,  UIConstants.CARD_BLUE,
                               "Active gym members", new Color(41, 98, 255, 40)));
        cardsRow.add(buildCard("TOTAL TRAINERS", trainersValue, UIConstants.CARD_GREEN,
                               "Certified trainers",   new Color(0, 184, 148, 40)));
        cardsRow.add(buildCard("REVENUE",        revenueValue,  UIConstants.CARD_ORANGE,
                               "Paid payments",        new Color(253, 121, 36, 40)));
        cardsRow.add(buildCard("PENDING",        pendingValue,  UIConstants.CARD_RED,
                               "Unpaid balances",      new Color(255, 56, 96, 40)));

        // ===== Welcome Info Panel =====
        JPanel infoPanel = new JPanel(new BorderLayout(0, 12));
        infoPanel.setBackground(UIConstants.BG_CARD);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.BORDER),
                BorderFactory.createEmptyBorder(28, 28, 28, 28)));

        JLabel infoTitle = new JLabel("Welcome Back!");
        infoTitle.setFont(new Font("Trebuchet MS", Font.BOLD, 20));
        infoTitle.setForeground(UIConstants.ACCENT);
        infoPanel.add(infoTitle, BorderLayout.NORTH);

        JTextArea infoText = new JTextArea(
            "\nManage every aspect of your gym from this dashboard.\n\n" +
            "  \u2022  Members     — Add, update, delete gym members\n" +
            "  \u2022  Trainers    — Manage trainer profiles\n" +
            "  \u2022  Plans       — Configure membership plans\n" +
            "  \u2022  Attendance  — Track daily member attendance\n" +
            "  \u2022  Payments    — Record and track payment status\n" +
            "  \u2022  Reports     — View comprehensive reports\n\n" +
            "Use the sidebar navigation to switch between modules.");
        infoText.setFont(new Font("Calibri", Font.PLAIN, 14));
        infoText.setForeground(UIConstants.TEXT_SECONDARY);
        infoText.setBackground(UIConstants.BG_CARD);
        infoText.setEditable(false);
        infoText.setLineWrap(true);
        infoText.setWrapStyleWord(true);
        infoPanel.add(infoText, BorderLayout.CENTER);

        // Center area: cards on top, info below
        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setOpaque(false);
        center.add(cardsRow, BorderLayout.NORTH);
        center.add(infoPanel, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);
    }

    /** Build a stat card with gradient background and glow */
    private JPanel buildCard(String title, JLabel value, Color accent, String subtitle, Color glowColor) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Dark card background
                g2.setColor(UIConstants.BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                // Glow blob in corner
                g2.setColor(glowColor);
                g2.fillOval(getWidth() - 70, -20, 100, 100);
                // Top accent bar
                g2.setColor(accent);
                g2.fillRoundRect(0, 0, getWidth(), 4, 4, 4);
                // Border
                g2.setColor(UIConstants.BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setPreferredSize(new Dimension(0, 140));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Calibri", Font.BOLD, 11));
        titleLbl.setForeground(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 200));

        value.setFont(UIConstants.FONT_CARD_VALUE);
        value.setForeground(Color.WHITE);

        JLabel sub = new JLabel(subtitle);
        sub.setFont(new Font("Calibri", Font.PLAIN, 12));
        sub.setForeground(UIConstants.TEXT_SECONDARY);

        inner.add(titleLbl);
        inner.add(Box.createRigidArea(new Dimension(0, 8)));
        inner.add(value);
        inner.add(Box.createRigidArea(new Dimension(0, 6)));
        inner.add(sub);

        card.add(inner, BorderLayout.CENTER);

        // Hover animation: subtle raise effect via border change
        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(accent, 1),
                    BorderFactory.createEmptyBorder(20, 20, 20, 20)));
                card.repaint();
            }
            @Override public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
                card.repaint();
            }
        });

        return card;
    }

    private JLabel makeValueLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(UIConstants.FONT_CARD_VALUE);
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    private void refreshData() {
        try {
            membersValue.setText(String.valueOf(memberService.getMemberCount()));
            trainersValue.setText(String.valueOf(trainerService.getTrainerCount()));
            revenueValue.setText("Rs." + String.format("%.0f", paymentService.getTotalRevenue()));
            pendingValue.setText("Rs." + String.format("%.0f", paymentService.getTotalPending()));
        } catch (Exception e) {
            System.err.println("Error refreshing dashboard: " + e.getMessage());
        }
    }
}
