package gym.ui;

import gym.model.Member;
import gym.model.Payment;
import gym.service.MemberService;
import gym.service.PaymentService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class PaymentPanel extends JPanel {
    private JComboBox<Member> memberCombo;
    private JTextField amountField, dateField;
    private JComboBox<String> statusCombo;
    private JTable paymentTable;
    private DefaultTableModel tableModel;
    private final PaymentService paymentService;
    private final MemberService memberService;
    private int selectedPaymentId = -1;

    public PaymentPanel() {
        paymentService = new PaymentService();
        memberService = new MemberService();
        setBackground(UIConstants.BG_DARK);
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        initComponents(); loadTableData();
    }

    private void initComponents() {
        JPanel header = new JPanel(new BorderLayout()); header.setOpaque(false);
        JPanel titleBox = new JPanel(); titleBox.setOpaque(false); titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Payments"); title.setFont(UIConstants.FONT_TITLE); title.setForeground(UIConstants.TEXT_PRIMARY);
        JLabel sub = new JLabel("Record and track payment status"); sub.setFont(new Font("Calibri", Font.PLAIN, 13)); sub.setForeground(UIConstants.TEXT_SECONDARY);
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
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(5,4,5,4);

        JLabel formTitle = new JLabel("Record Payment"); formTitle.setFont(UIConstants.FONT_SUBTITLE); formTitle.setForeground(UIConstants.ACCENT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(formTitle, gbc);
        JSeparator sep = new JSeparator(); sep.setForeground(UIConstants.DIVIDER);
        gbc.gridy = 1; gbc.insets = new Insets(2,4,10,4); panel.add(sep, gbc);
        gbc.gridwidth = 1; gbc.insets = new Insets(5,4,5,4);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(UIConstants.createStyledLabel("Member:"), gbc);
        gbc.gridx = 1; memberCombo = new JComboBox<>(); UIConstants.styleComboBox(memberCombo); loadMembers(); panel.add(memberCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panel.add(UIConstants.createStyledLabel("Amount (Rs.):"), gbc);
        gbc.gridx = 1; amountField = UIConstants.createStyledTextField(); panel.add(amountField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panel.add(UIConstants.createStyledLabel("Date:"), gbc);
        gbc.gridx = 1; dateField = UIConstants.createStyledTextField(); dateField.setText(LocalDate.now().toString()); panel.add(dateField, gbc);

        gbc.gridx = 0; gbc.gridy = 5; panel.add(UIConstants.createStyledLabel("Status:"), gbc);
        gbc.gridx = 1; statusCombo = new JComboBox<>(new String[]{"Paid","Pending"}); UIConstants.styleComboBox(statusCombo); panel.add(statusCombo, gbc);

        JPanel btnGrid = new JPanel(new GridLayout(2,2,8,8)); btnGrid.setOpaque(false);
        JButton addBtn = UIConstants.createStyledButton("Record", UIConstants.ACCENT); addBtn.setForeground(new Color(10,10,16));
        JButton updBtn = UIConstants.createStyledButton("Update", UIConstants.WARNING);
        JButton clrBtn = UIConstants.createStyledButton("Clear", UIConstants.BG_HOVER);
        JButton relBtn = UIConstants.createStyledButton("Reload", UIConstants.INFO);
        btnGrid.add(addBtn); btnGrid.add(updBtn); btnGrid.add(clrBtn); btnGrid.add(relBtn);
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; gbc.insets = new Insets(18,4,4,4);
        panel.add(btnGrid, gbc);

        JLabel hint = new JLabel("Format: YYYY-MM-DD"); hint.setFont(new Font("Calibri",Font.ITALIC,11)); hint.setForeground(UIConstants.TEXT_SECONDARY);
        gbc.gridy = 7; gbc.insets = new Insets(6,4,4,4); panel.add(hint, gbc);

        addBtn.addActionListener(e -> addPayment()); updBtn.addActionListener(e -> updatePayment());
        clrBtn.addActionListener(e -> clearForm()); relBtn.addActionListener(e -> loadMembers());
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0,12)); panel.setOpaque(false);
        String[] cols = {"ID","Member Name","Amount (Rs.)","Date","Status"};
        tableModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        paymentTable = new JTable(tableModel); UIConstants.styleTable(paymentTable);
        paymentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = paymentTable.getSelectedRow();
                if (row >= 0) {
                    selectedPaymentId = (int) tableModel.getValueAt(row,0);
                    selectCombo(memberCombo, (String)tableModel.getValueAt(row,1));
                    amountField.setText(String.valueOf(tableModel.getValueAt(row,2)));
                    dateField.setText((String)tableModel.getValueAt(row,3));
                    statusCombo.setSelectedItem(tableModel.getValueAt(row,4));
                }
            }
        });
        panel.add(UIConstants.createStyledScrollPane(paymentTable), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0)); bottom.setOpaque(false);
        JButton ref = UIConstants.createStyledButton("Refresh", UIConstants.INFO); ref.addActionListener(e -> loadTableData()); bottom.add(ref);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private void addPayment() {
        try { paymentService.addPayment(getFormData()); JOptionPane.showMessageDialog(this,"Payment recorded!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
        catch (Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void updatePayment() {
        if (selectedPaymentId<=0) { JOptionPane.showMessageDialog(this,"Select a payment.","Warning",JOptionPane.WARNING_MESSAGE); return; }
        try { Payment p = getFormData(); p.setId(selectedPaymentId); paymentService.updatePayment(p); JOptionPane.showMessageDialog(this,"Payment updated!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTableData(); }
        catch (Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private Payment getFormData() {
        Member sel = (Member)memberCombo.getSelectedItem();
        if (sel == null) throw new IllegalArgumentException("Select a member.");
        Payment p = new Payment(); p.setMemberId(sel.getId()); p.setDate(dateField.getText().trim()); p.setStatus((String)statusCombo.getSelectedItem());
        try { p.setAmount(Double.parseDouble(amountField.getText().trim())); } catch (NumberFormatException e) { throw new IllegalArgumentException("Amount must be a number."); }
        return p;
    }

    private void loadMembers() { memberCombo.removeAllItems(); for (Member m : memberService.getAllMembers()) memberCombo.addItem(m); }
    private void loadTableData() { tableModel.setRowCount(0); for (Payment p : paymentService.getAllPayments()) tableModel.addRow(new Object[]{p.getId(),p.getMemberName(),p.getAmount(),p.getDate(),p.getStatus()}); }
    private void selectCombo(JComboBox<?> combo, String name) { if (name==null) return; for (int i=0; i<combo.getItemCount(); i++) if (combo.getItemAt(i).toString().contains(name)) { combo.setSelectedIndex(i); return; } }
    private void clearForm() { if (memberCombo.getItemCount()>0) memberCombo.setSelectedIndex(0); amountField.setText(""); dateField.setText(LocalDate.now().toString()); statusCombo.setSelectedIndex(0); selectedPaymentId=-1; paymentTable.clearSelection(); }
}
