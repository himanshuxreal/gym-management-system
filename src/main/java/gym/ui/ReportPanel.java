package gym.ui;

import gym.service.ReportService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Dark Mode Reports Panel with tabbed views.
 */
public class ReportPanel extends JPanel {

    private final ReportService reportService;
    private DefaultTableModel activeModel, expiredModel, paymentModel;
    private JLabel totalRevenueLabel, totalPendingLabel;

    public ReportPanel() {
        reportService = new ReportService();
        setBackground(UIConstants.BG_DARK);
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        initComponents();
        loadAllReports();
    }

    private void initComponents() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Reports");
        title.setFont(UIConstants.FONT_TITLE);
        title.setForeground(UIConstants.TEXT_PRIMARY);
        JLabel sub = new JLabel("Comprehensive gym analytics");
        sub.setFont(new Font("Calibri", Font.PLAIN, 13));
        sub.setForeground(UIConstants.TEXT_SECONDARY);
        titleBox.add(title);
        titleBox.add(Box.createRigidArea(new Dimension(0, 3)));
        titleBox.add(sub);
        header.add(titleBox, BorderLayout.WEST);

        JButton refreshBtn = UIConstants.createStyledButton("Refresh All", UIConstants.ACCENT);
        refreshBtn.setForeground(new Color(10, 10, 16));
        refreshBtn.addActionListener(e -> loadAllReports());
        header.add(refreshBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Tabbed Pane — dark styled
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Calibri", Font.BOLD, 14));
        tabs.setBackground(UIConstants.BG_CARD);
        tabs.setForeground(UIConstants.TEXT_PRIMARY);
        tabs.addTab("  Active Members  ", createActiveTab());
        tabs.addTab("  Expired Plans  ", createExpiredTab());
        tabs.addTab("  Payment Summary  ", createPaymentTab());
        add(tabs, BorderLayout.CENTER);

        // Summary footer
        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));
        summaryPanel.setBackground(UIConstants.BG_CARD);
        summaryPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.BORDER),
                BorderFactory.createEmptyBorder(12, 24, 12, 24)));

        totalRevenueLabel = new JLabel("Total Revenue: Rs.0");
        totalRevenueLabel.setFont(new Font("Consolas", Font.BOLD, 18));
        totalRevenueLabel.setForeground(UIConstants.SUCCESS);
        summaryPanel.add(totalRevenueLabel);

        totalPendingLabel = new JLabel("Pending: Rs.0");
        totalPendingLabel.setFont(new Font("Consolas", Font.BOLD, 18));
        totalPendingLabel.setForeground(UIConstants.DANGER);
        summaryPanel.add(totalPendingLabel);

        add(summaryPanel, BorderLayout.SOUTH);
    }

    private JPanel createActiveTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIConstants.BG_CARD);
        String[] cols = {"ID", "Name", "Phone", "Plan", "Join Date", "Expiry Date"};
        activeModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(activeModel);
        UIConstants.styleTable(table);
        JLabel desc = new JLabel("  Members whose plan has NOT expired");
        desc.setFont(new Font("Calibri", Font.ITALIC, 13));
        desc.setForeground(UIConstants.TEXT_SECONDARY);
        desc.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        panel.add(desc, BorderLayout.NORTH);
        panel.add(UIConstants.createStyledScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createExpiredTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIConstants.BG_CARD);
        String[] cols = {"ID", "Name", "Phone", "Plan", "Join Date", "Expired On"};
        expiredModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(expiredModel);
        UIConstants.styleTable(table);
        JLabel desc = new JLabel("  Members whose plan HAS expired");
        desc.setFont(new Font("Calibri", Font.ITALIC, 13));
        desc.setForeground(UIConstants.TEXT_SECONDARY);
        desc.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        panel.add(desc, BorderLayout.NORTH);
        panel.add(UIConstants.createStyledScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createPaymentTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIConstants.BG_CARD);
        String[] cols = {"ID", "Member Name", "Amount (Rs.)", "Date", "Status"};
        paymentModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(paymentModel);
        UIConstants.styleTable(table);
        JLabel desc = new JLabel("  All payment records");
        desc.setFont(new Font("Calibri", Font.ITALIC, 13));
        desc.setForeground(UIConstants.TEXT_SECONDARY);
        desc.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        panel.add(desc, BorderLayout.NORTH);
        panel.add(UIConstants.createStyledScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void loadAllReports() {
        try {
            activeModel.setRowCount(0);
            for (Object[] row : reportService.getActiveMembers()) activeModel.addRow(row);

            expiredModel.setRowCount(0);
            for (Object[] row : reportService.getExpiredMemberships()) expiredModel.addRow(row);

            paymentModel.setRowCount(0);
            for (Object[] row : reportService.getPaymentSummary()) paymentModel.addRow(row);

            totalRevenueLabel.setText("Total Revenue: Rs." + String.format("%.2f", reportService.getTotalRevenue()));
            totalPendingLabel.setText("Pending: Rs." + String.format("%.2f", reportService.getTotalPending()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
