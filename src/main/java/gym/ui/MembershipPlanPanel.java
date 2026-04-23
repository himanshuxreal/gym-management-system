package gym.ui;

import gym.model.MembershipPlan;
import gym.service.MembershipPlanService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MembershipPlanPanel extends JPanel {
    private JTextField nameField, durationField, priceField;
    private JTable planTable;
    private DefaultTableModel tableModel;
    private final MembershipPlanService planService;
    private int selectedPlanId = -1;

    public MembershipPlanPanel() {
        planService = new MembershipPlanService();
        setBackground(UIConstants.BG_DARK);
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        initComponents(); loadTableData();
    }

    private void initComponents() {
        JPanel header = new JPanel(new BorderLayout()); header.setOpaque(false);
        JPanel titleBox = new JPanel(); titleBox.setOpaque(false); titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Membership Plans"); title.setFont(UIConstants.FONT_TITLE); title.setForeground(UIConstants.TEXT_PRIMARY);
        JLabel sub = new JLabel("Configure subscription plans"); sub.setFont(new Font("Calibri", Font.PLAIN, 13)); sub.setForeground(UIConstants.TEXT_SECONDARY);
        titleBox.add(title); titleBox.add(Box.createRigidArea(new Dimension(0,3))); titleBox.add(sub);
        header.add(titleBox, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
        add(createFormPanel(), BorderLayout.WEST);
        add(createTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(UIConstants.BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.BORDER),
                BorderFactory.createEmptyBorder(22, 20, 22, 20)));
        panel.setPreferredSize(new Dimension(310, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(5, 4, 5, 4);

        JLabel formTitle = new JLabel("Add / Edit Plan"); formTitle.setFont(UIConstants.FONT_SUBTITLE); formTitle.setForeground(UIConstants.ACCENT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(formTitle, gbc);
        JSeparator sep = new JSeparator(); sep.setForeground(UIConstants.DIVIDER);
        gbc.gridy = 1; gbc.insets = new Insets(2,4,10,4); panel.add(sep, gbc);
        gbc.gridwidth = 1; gbc.insets = new Insets(5, 4, 5, 4);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(UIConstants.createStyledLabel("Plan Name:"), gbc);
        gbc.gridx = 1; nameField = UIConstants.createStyledTextField(); panel.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panel.add(UIConstants.createStyledLabel("Duration (days):"), gbc);
        gbc.gridx = 1; durationField = UIConstants.createStyledTextField(); panel.add(durationField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; panel.add(UIConstants.createStyledLabel("Price (Rs.):"), gbc);
        gbc.gridx = 1; priceField = UIConstants.createStyledTextField(); panel.add(priceField, gbc);

        JPanel btnGrid = new JPanel(new GridLayout(2, 2, 8, 8)); btnGrid.setOpaque(false);
        JButton addBtn = UIConstants.createStyledButton("Add", UIConstants.ACCENT); addBtn.setForeground(new Color(10,10,16));
        JButton updBtn = UIConstants.createStyledButton("Update", UIConstants.WARNING);
        JButton delBtn = UIConstants.createStyledButton("Delete", UIConstants.DANGER);
        JButton clrBtn = UIConstants.createStyledButton("Clear", UIConstants.BG_HOVER);
        btnGrid.add(addBtn); btnGrid.add(updBtn); btnGrid.add(delBtn); btnGrid.add(clrBtn);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.insets = new Insets(18,4,4,4);
        panel.add(btnGrid, gbc);

        addBtn.addActionListener(e -> addPlan()); updBtn.addActionListener(e -> updatePlan());
        delBtn.addActionListener(e -> deletePlan()); clrBtn.addActionListener(e -> clearForm());
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12)); panel.setOpaque(false);
        String[] cols = {"ID", "Plan Name", "Duration (days)", "Price (Rs.)"};
        tableModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        planTable = new JTable(tableModel); UIConstants.styleTable(planTable);
        planTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = planTable.getSelectedRow();
                if (row >= 0) { selectedPlanId = (int)tableModel.getValueAt(row,0); nameField.setText((String)tableModel.getValueAt(row,1)); durationField.setText(String.valueOf(tableModel.getValueAt(row,2))); priceField.setText(String.valueOf(tableModel.getValueAt(row,3))); }
            }
        });
        panel.add(UIConstants.createStyledScrollPane(planTable), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0)); bottom.setOpaque(false);
        JButton ref = UIConstants.createStyledButton("Refresh", UIConstants.INFO); ref.addActionListener(e -> loadTableData()); bottom.add(ref);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private void addPlan() {
        try { planService.addPlan(getFormData()); JOptionPane.showMessageDialog(this,"Plan added!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
        catch (Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void updatePlan() {
        if (selectedPlanId<=0) { JOptionPane.showMessageDialog(this,"Select a plan.","Warning",JOptionPane.WARNING_MESSAGE); return; }
        try { MembershipPlan p = getFormData(); p.setId(selectedPlanId); planService.updatePlan(p); JOptionPane.showMessageDialog(this,"Plan updated!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
        catch (Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void deletePlan() {
        if (selectedPlanId<=0) { JOptionPane.showMessageDialog(this,"Select a plan.","Warning",JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this,"Delete this plan?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            try { planService.deletePlan(selectedPlanId); JOptionPane.showMessageDialog(this,"Plan deleted!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
            catch (Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
        }
    }
    private MembershipPlan getFormData() {
        MembershipPlan p = new MembershipPlan(); p.setName(nameField.getText().trim());
        try { p.setDuration(Integer.parseInt(durationField.getText().trim())); } catch (NumberFormatException e) { throw new IllegalArgumentException("Duration must be a number."); }
        try { p.setPrice(Double.parseDouble(priceField.getText().trim())); } catch (NumberFormatException e) { throw new IllegalArgumentException("Price must be a number."); }
        return p;
    }
    private void loadTableData() { tableModel.setRowCount(0); for (MembershipPlan p : planService.getAllPlans()) tableModel.addRow(new Object[]{p.getId(),p.getName(),p.getDuration(),p.getPrice()}); }
    private void clearForm() { nameField.setText(""); durationField.setText(""); priceField.setText(""); selectedPlanId=-1; planTable.clearSelection(); }
}
