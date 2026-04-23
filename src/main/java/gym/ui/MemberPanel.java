package gym.ui;

import gym.model.*;
import gym.service.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Dark Mode Member Management Panel.
 */
public class MemberPanel extends JPanel {

    private JTextField nameField, ageField, phoneField, emailField;
    private JComboBox<MembershipPlan> planCombo;
    private JComboBox<Trainer> trainerCombo;
    private JTable memberTable;
    private DefaultTableModel tableModel;

    private final MemberService memberService;
    private final MembershipPlanService planService;
    private final TrainerService trainerService;
    private int selectedMemberId = -1;

    public MemberPanel() {
        memberService  = new MemberService();
        planService    = new MembershipPlanService();
        trainerService = new TrainerService();
        setBackground(UIConstants.BG_DARK);
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        initComponents();
        loadTableData();
    }

    private void initComponents() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Member Management");
        title.setFont(UIConstants.FONT_TITLE);
        title.setForeground(UIConstants.TEXT_PRIMARY);
        JLabel sub = new JLabel("Add, edit and manage gym members");
        sub.setFont(new Font("Calibri", Font.PLAIN, 13));
        sub.setForeground(UIConstants.TEXT_SECONDARY);
        JPanel titleBox = new JPanel(); titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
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
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        // Form title
        JLabel formTitle = new JLabel("Add / Edit Member");
        formTitle.setFont(UIConstants.FONT_SUBTITLE);
        formTitle.setForeground(UIConstants.ACCENT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(formTitle, gbc);

        JSeparator sep = new JSeparator();
        sep.setForeground(UIConstants.DIVIDER);
        gbc.gridy = 1; gbc.insets = new Insets(2, 4, 10, 4);
        panel.add(sep, gbc);
        gbc.gridwidth = 1; gbc.insets = new Insets(5, 4, 5, 4);

        // Fields
        gbc.gridx = 0; gbc.gridy = 2; panel.add(UIConstants.createStyledLabel("Name:"), gbc);
        gbc.gridx = 1; nameField = UIConstants.createStyledTextField(); panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panel.add(UIConstants.createStyledLabel("Age:"), gbc);
        gbc.gridx = 1; ageField = UIConstants.createStyledTextField(); panel.add(ageField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panel.add(UIConstants.createStyledLabel("Phone:"), gbc);
        gbc.gridx = 1; phoneField = UIConstants.createStyledTextField(); panel.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 5; panel.add(UIConstants.createStyledLabel("Email:"), gbc);
        gbc.gridx = 1; emailField = UIConstants.createStyledTextField(); panel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 6; panel.add(UIConstants.createStyledLabel("Plan:"), gbc);
        gbc.gridx = 1; planCombo = new JComboBox<>();
        UIConstants.styleComboBox(planCombo); loadPlans(); panel.add(planCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 7; panel.add(UIConstants.createStyledLabel("Trainer:"), gbc);
        gbc.gridx = 1; trainerCombo = new JComboBox<>();
        UIConstants.styleComboBox(trainerCombo); loadTrainers(); panel.add(trainerCombo, gbc);

        // Buttons
        JPanel btnGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        btnGrid.setOpaque(false);
        JButton addBtn    = UIConstants.createStyledButton("Add",    UIConstants.ACCENT);
        JButton updateBtn = UIConstants.createStyledButton("Update", UIConstants.WARNING);
        JButton deleteBtn = UIConstants.createStyledButton("Delete", UIConstants.DANGER);
        JButton clearBtn  = UIConstants.createStyledButton("Clear",  UIConstants.BG_HOVER);
        addBtn.setForeground(new Color(10, 10, 16));
        btnGrid.add(addBtn); btnGrid.add(updateBtn); btnGrid.add(deleteBtn); btnGrid.add(clearBtn);

        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2; gbc.insets = new Insets(18, 4, 4, 4);
        panel.add(btnGrid, gbc);

        addBtn.addActionListener(e    -> addMember());
        updateBtn.addActionListener(e -> updateMember());
        deleteBtn.addActionListener(e -> deleteMember());
        clearBtn.addActionListener(e  -> clearForm());

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);

        String[] cols = {"ID", "Name", "Age", "Phone", "Email", "Plan", "Trainer", "Join Date"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        memberTable = new JTable(tableModel);
        UIConstants.styleTable(memberTable);
        memberTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        memberTable.getColumnModel().getColumn(2).setPreferredWidth(45);

        memberTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = memberTable.getSelectedRow();
                if (row >= 0) populateForm(row);
            }
        });

        JScrollPane sp = UIConstants.createStyledScrollPane(memberTable);
        panel.add(sp, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bottom.setOpaque(false);
        JButton refreshBtn = UIConstants.createStyledButton("Refresh", UIConstants.INFO);
        refreshBtn.addActionListener(e -> loadTableData());
        bottom.add(refreshBtn);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private void addMember() {
        try {
            memberService.addMember(getFormData());
            JOptionPane.showMessageDialog(this, "Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm(); loadTableData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateMember() {
        if (selectedMemberId <= 0) { JOptionPane.showMessageDialog(this, "Select a member first.", "Warning", JOptionPane.WARNING_MESSAGE); return; }
        try {
            Member m = getFormData(); m.setId(selectedMemberId);
            memberService.updateMember(m);
            JOptionPane.showMessageDialog(this, "Member updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm(); loadTableData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteMember() {
        if (selectedMemberId <= 0) { JOptionPane.showMessageDialog(this, "Select a member first.", "Warning", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete this member?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                memberService.deleteMember(selectedMemberId);
                JOptionPane.showMessageDialog(this, "Member deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); loadTableData();
            } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        }
    }

    private Member getFormData() {
        Member m = new Member();
        m.setName(nameField.getText().trim());
        try { m.setAge(Integer.parseInt(ageField.getText().trim())); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Age must be a number."); }
        m.setPhone(phoneField.getText().trim()); m.setEmail(emailField.getText().trim());
        MembershipPlan sp = (MembershipPlan) planCombo.getSelectedItem();
        Trainer st = (Trainer) trainerCombo.getSelectedItem();
        if (sp != null) m.setPlanId(sp.getId());
        if (st != null) m.setTrainerId(st.getId());
        return m;
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        for (Member m : memberService.getAllMembers())
            tableModel.addRow(new Object[]{m.getId(), m.getName(), m.getAge(), m.getPhone(), m.getEmail(), m.getPlanName(), m.getTrainerName(), m.getJoinDate()});
    }

    private void populateForm(int row) {
        selectedMemberId = (int) tableModel.getValueAt(row, 0);
        nameField.setText((String) tableModel.getValueAt(row, 1));
        ageField.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        phoneField.setText((String) tableModel.getValueAt(row, 3));
        emailField.setText((String) tableModel.getValueAt(row, 4));
        selectCombo(planCombo, (String) tableModel.getValueAt(row, 5));
        selectCombo(trainerCombo, (String) tableModel.getValueAt(row, 6));
    }

    private void selectCombo(JComboBox<?> combo, String name) {
        if (name == null) return;
        for (int i = 0; i < combo.getItemCount(); i++)
            if (combo.getItemAt(i).toString().contains(name)) { combo.setSelectedIndex(i); return; }
    }

    private void loadPlans() {
        planCombo.removeAllItems();
        for (MembershipPlan p : planService.getAllPlans()) planCombo.addItem(p);
    }

    private void loadTrainers() {
        trainerCombo.removeAllItems();
        for (Trainer t : trainerService.getAllTrainers()) trainerCombo.addItem(t);
    }

    private void clearForm() {
        nameField.setText(""); ageField.setText(""); phoneField.setText(""); emailField.setText("");
        if (planCombo.getItemCount() > 0) planCombo.setSelectedIndex(0);
        if (trainerCombo.getItemCount() > 0) trainerCombo.setSelectedIndex(0);
        selectedMemberId = -1; memberTable.clearSelection();
    }
}
