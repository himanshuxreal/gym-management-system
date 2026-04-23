package gym.ui;

import gym.model.Trainer;
import gym.service.TrainerService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TrainerPanel extends JPanel {
    private JTextField nameField, specField, phoneField;
    private JTable trainerTable;
    private DefaultTableModel tableModel;
    private final TrainerService trainerService;
    private int selectedTrainerId = -1;

    public TrainerPanel() {
        trainerService = new TrainerService();
        setBackground(UIConstants.BG_DARK);
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        initComponents(); loadTableData();
    }

    private void initComponents() {
        JPanel header = new JPanel(new BorderLayout()); header.setOpaque(false);
        JPanel titleBox = new JPanel(); titleBox.setOpaque(false); titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Trainer Management"); title.setFont(UIConstants.FONT_TITLE); title.setForeground(UIConstants.TEXT_PRIMARY);
        JLabel sub = new JLabel("Manage certified trainers"); sub.setFont(new Font("Calibri", Font.PLAIN, 13)); sub.setForeground(UIConstants.TEXT_SECONDARY);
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

        JLabel formTitle = new JLabel("Add / Edit Trainer"); formTitle.setFont(UIConstants.FONT_SUBTITLE); formTitle.setForeground(UIConstants.ACCENT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(formTitle, gbc);
        JSeparator sep = new JSeparator(); sep.setForeground(UIConstants.DIVIDER);
        gbc.gridy = 1; gbc.insets = new Insets(2, 4, 10, 4); panel.add(sep, gbc);
        gbc.gridwidth = 1; gbc.insets = new Insets(5, 4, 5, 4);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(UIConstants.createStyledLabel("Name:"), gbc);
        gbc.gridx = 1; nameField = UIConstants.createStyledTextField(); panel.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panel.add(UIConstants.createStyledLabel("Specialization:"), gbc);
        gbc.gridx = 1; specField = UIConstants.createStyledTextField(); panel.add(specField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; panel.add(UIConstants.createStyledLabel("Phone:"), gbc);
        gbc.gridx = 1; phoneField = UIConstants.createStyledTextField(); panel.add(phoneField, gbc);

        JPanel btnGrid = new JPanel(new GridLayout(2, 2, 8, 8)); btnGrid.setOpaque(false);
        JButton addBtn = UIConstants.createStyledButton("Add", UIConstants.ACCENT); addBtn.setForeground(new Color(10,10,16));
        JButton updBtn = UIConstants.createStyledButton("Update", UIConstants.WARNING);
        JButton delBtn = UIConstants.createStyledButton("Delete", UIConstants.DANGER);
        JButton clrBtn = UIConstants.createStyledButton("Clear", UIConstants.BG_HOVER);
        btnGrid.add(addBtn); btnGrid.add(updBtn); btnGrid.add(delBtn); btnGrid.add(clrBtn);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.insets = new Insets(18, 4, 4, 4);
        panel.add(btnGrid, gbc);

        addBtn.addActionListener(e -> addTrainer()); updBtn.addActionListener(e -> updateTrainer());
        delBtn.addActionListener(e -> deleteTrainer()); clrBtn.addActionListener(e -> clearForm());
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12)); panel.setOpaque(false);
        String[] cols = {"ID", "Name", "Specialization", "Phone"};
        tableModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        trainerTable = new JTable(tableModel); UIConstants.styleTable(trainerTable);
        trainerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = trainerTable.getSelectedRow();
                if (row >= 0) { selectedTrainerId = (int)tableModel.getValueAt(row,0); nameField.setText((String)tableModel.getValueAt(row,1)); specField.setText((String)tableModel.getValueAt(row,2)); phoneField.setText((String)tableModel.getValueAt(row,3)); }
            }
        });
        panel.add(UIConstants.createStyledScrollPane(trainerTable), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0)); bottom.setOpaque(false);
        JButton ref = UIConstants.createStyledButton("Refresh", UIConstants.INFO); ref.addActionListener(e -> loadTableData()); bottom.add(ref);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private void addTrainer() {
        try { trainerService.addTrainer(getFormData()); JOptionPane.showMessageDialog(this,"Trainer added!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
        catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void updateTrainer() {
        if (selectedTrainerId<=0) { JOptionPane.showMessageDialog(this,"Select a trainer.","Warning",JOptionPane.WARNING_MESSAGE); return; }
        try { Trainer t = getFormData(); t.setId(selectedTrainerId); trainerService.updateTrainer(t); JOptionPane.showMessageDialog(this,"Trainer updated!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
        catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void deleteTrainer() {
        if (selectedTrainerId<=0) { JOptionPane.showMessageDialog(this,"Select a trainer.","Warning",JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this,"Delete this trainer?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            try { trainerService.deleteTrainer(selectedTrainerId); JOptionPane.showMessageDialog(this,"Trainer deleted!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
            catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
        }
    }
    private Trainer getFormData() { Trainer t = new Trainer(); t.setName(nameField.getText().trim()); t.setSpecialization(specField.getText().trim()); t.setPhone(phoneField.getText().trim()); return t; }
    private void loadTableData() { tableModel.setRowCount(0); for (Trainer t : trainerService.getAllTrainers()) tableModel.addRow(new Object[]{t.getId(),t.getName(),t.getSpecialization(),t.getPhone()}); }
    private void clearForm() { nameField.setText(""); specField.setText(""); phoneField.setText(""); selectedTrainerId=-1; trainerTable.clearSelection(); }
}
