package gym.ui;

import gym.model.Attendance;
import gym.model.Member;
import gym.service.AttendanceService;
import gym.service.MemberService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class AttendancePanel extends JPanel {
    private JComboBox<Member> memberCombo;
    private JTextField dateField;
    private JComboBox<String> statusCombo;
    private JTable attendanceTable;
    private DefaultTableModel tableModel;
    private final AttendanceService attendanceService;
    private final MemberService memberService;

    public AttendancePanel() {
        attendanceService = new AttendanceService();
        memberService = new MemberService();
        setBackground(UIConstants.BG_DARK);
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        initComponents(); loadTableData();
    }

    private void initComponents() {
        JPanel header = new JPanel(new BorderLayout()); header.setOpaque(false);
        JPanel titleBox = new JPanel(); titleBox.setOpaque(false); titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Attendance"); title.setFont(UIConstants.FONT_TITLE); title.setForeground(UIConstants.TEXT_PRIMARY);
        JLabel sub = new JLabel("Track daily member attendance"); sub.setFont(new Font("Calibri", Font.PLAIN, 13)); sub.setForeground(UIConstants.TEXT_SECONDARY);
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

        JLabel formTitle = new JLabel("Mark Attendance"); formTitle.setFont(UIConstants.FONT_SUBTITLE); formTitle.setForeground(UIConstants.ACCENT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(formTitle, gbc);
        JSeparator sep = new JSeparator(); sep.setForeground(UIConstants.DIVIDER);
        gbc.gridy = 1; gbc.insets = new Insets(2,4,10,4); panel.add(sep, gbc);
        gbc.gridwidth = 1; gbc.insets = new Insets(5,4,5,4);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(UIConstants.createStyledLabel("Member:"), gbc);
        gbc.gridx = 1; memberCombo = new JComboBox<>(); UIConstants.styleComboBox(memberCombo); loadMembers(); panel.add(memberCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panel.add(UIConstants.createStyledLabel("Date:"), gbc);
        gbc.gridx = 1; dateField = UIConstants.createStyledTextField(); dateField.setText(LocalDate.now().toString()); panel.add(dateField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panel.add(UIConstants.createStyledLabel("Status:"), gbc);
        gbc.gridx = 1; statusCombo = new JComboBox<>(new String[]{"Present","Absent"}); UIConstants.styleComboBox(statusCombo); panel.add(statusCombo, gbc);

        JPanel btnGrid = new JPanel(new GridLayout(1,2,8,8)); btnGrid.setOpaque(false);
        JButton markBtn = UIConstants.createStyledButton("Mark", UIConstants.ACCENT); markBtn.setForeground(new Color(10,10,16));
        JButton clrBtn  = UIConstants.createStyledButton("Clear", UIConstants.BG_HOVER);
        btnGrid.add(markBtn); btnGrid.add(clrBtn);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.insets = new Insets(18,4,4,4);
        panel.add(btnGrid, gbc);

        JLabel hint = new JLabel("Format: YYYY-MM-DD"); hint.setFont(new Font("Calibri",Font.ITALIC,11)); hint.setForeground(UIConstants.TEXT_SECONDARY);
        gbc.gridy = 6; gbc.insets = new Insets(6,4,4,4); panel.add(hint, gbc);

        markBtn.addActionListener(e -> markAttendance());
        clrBtn.addActionListener(e -> clearForm());
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0,12)); panel.setOpaque(false);
        String[] cols = {"ID","Member Name","Date","Status"};
        tableModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        attendanceTable = new JTable(tableModel); UIConstants.styleTable(attendanceTable);
        panel.add(UIConstants.createStyledScrollPane(attendanceTable), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0)); bottom.setOpaque(false);
        JButton ref = UIConstants.createStyledButton("Refresh", UIConstants.INFO);
        ref.addActionListener(e -> { loadMembers(); loadTableData(); }); bottom.add(ref);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private void markAttendance() {
        try {
            Member sel = (Member) memberCombo.getSelectedItem();
            if (sel == null) throw new IllegalArgumentException("Please select a member.");
            Attendance a = new Attendance(); a.setMemberId(sel.getId()); a.setDate(dateField.getText().trim()); a.setStatus((String)statusCombo.getSelectedItem());
            attendanceService.markAttendance(a);
            JOptionPane.showMessageDialog(this,"Attendance marked!","Success",JOptionPane.INFORMATION_MESSAGE);
            loadTableData();
        } catch (Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void loadMembers() { memberCombo.removeAllItems(); for (Member m : memberService.getAllMembers()) memberCombo.addItem(m); }
    private void loadTableData() { tableModel.setRowCount(0); for (Attendance a : attendanceService.getAllAttendance()) tableModel.addRow(new Object[]{a.getId(),a.getMemberName(),a.getDate(),a.getStatus()}); }
    private void clearForm() { if (memberCombo.getItemCount()>0) memberCombo.setSelectedIndex(0); dateField.setText(LocalDate.now().toString()); statusCombo.setSelectedIndex(0); }
}
