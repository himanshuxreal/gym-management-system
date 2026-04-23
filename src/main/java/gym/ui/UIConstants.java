package gym.ui;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

/**
 * ============================================================
 * Centralized UI Constants — DARK MODE THEME
 * ============================================================
 *
 * Complete dark color palette with neon accent colors,
 * modern fonts, and animation utilities.
 */
public class UIConstants {

    // ===== DARK MODE Color Palette =====
    public static final Color BG_DARK         = new Color(18, 18, 24);       // Main dark background
    public static final Color BG_CARD         = new Color(28, 28, 38);       // Card/panel background
    public static final Color BG_SIDEBAR      = new Color(14, 14, 20);       // Sidebar dark
    public static final Color BG_SIDEBAR_HEAD = new Color(10, 10, 16);       // Sidebar header
    public static final Color BG_INPUT        = new Color(38, 38, 52);       // Input field background
    public static final Color BG_HOVER        = new Color(40, 40, 56);       // Hover states

    // Accent Colors — vibrant neon
    public static final Color ACCENT          = new Color(0, 210, 180);      // Teal/Cyan accent
    public static final Color ACCENT_HOVER    = new Color(0, 180, 155);      // Darker teal
    public static final Color ACCENT_GLOW     = new Color(0, 210, 180, 40); // Glow effect

    // Text Colors
    public static final Color TEXT_PRIMARY    = new Color(230, 230, 240);    // Main text
    public static final Color TEXT_SECONDARY  = new Color(140, 140, 165);    // Subdued text
    public static final Color TEXT_ACCENT     = new Color(0, 210, 180);      // Accent text
    public static final Color TEXT_WHITE      = Color.WHITE;

    // Status Colors
    public static final Color SUCCESS         = new Color(46, 213, 115);     // Green
    public static final Color WARNING         = new Color(255, 165, 2);      // Amber
    public static final Color DANGER          = new Color(255, 71, 87);      // Red/Pink
    public static final Color INFO            = new Color(70, 130, 255);     // Blue

    // Card Colors (gradient-ready)
    public static final Color CARD_BLUE       = new Color(41, 98, 255);      // Electric blue
    public static final Color CARD_GREEN      = new Color(0, 184, 148);      // Emerald
    public static final Color CARD_ORANGE     = new Color(253, 121, 36);     // Tangerine
    public static final Color CARD_RED        = new Color(255, 56, 96);      // Hot pink/red

    // Border & Divider
    public static final Color BORDER          = new Color(50, 50, 70);       // Subtle border
    public static final Color DIVIDER         = new Color(45, 45, 62);       // Divider lines

    // Table
    public static final Color TABLE_ROW_ALT   = new Color(24, 24, 34);      // Alternating row
    public static final Color TABLE_HEADER    = new Color(22, 22, 32);       // Table header bg
    public static final Color TABLE_SELECTION = new Color(0, 210, 180, 50); // Selection highlight

    // ===== FONTS — Modern & Clean =====
    public static final Font FONT_TITLE        = new Font("Trebuchet MS", Font.BOLD, 26);
    public static final Font FONT_SUBTITLE     = new Font("Trebuchet MS", Font.BOLD, 16);
    public static final Font FONT_LABEL        = new Font("Calibri", Font.PLAIN, 14);
    public static final Font FONT_LABEL_BOLD   = new Font("Calibri", Font.BOLD, 14);
    public static final Font FONT_BUTTON       = new Font("Calibri", Font.BOLD, 13);
    public static final Font FONT_SIDEBAR      = new Font("Calibri", Font.PLAIN, 15);
    public static final Font FONT_SIDEBAR_BOLD = new Font("Calibri", Font.BOLD, 15);
    public static final Font FONT_TABLE_HEADER = new Font("Calibri", Font.BOLD, 13);
    public static final Font FONT_TABLE        = new Font("Calibri", Font.PLAIN, 13);
    public static final Font FONT_CARD_TITLE   = new Font("Calibri", Font.BOLD, 12);
    public static final Font FONT_CARD_VALUE   = new Font("Consolas", Font.BOLD, 34);
    public static final Font FONT_LOGO         = new Font("Trebuchet MS", Font.BOLD, 20);

    // ===== Dimensions =====
    public static final int SIDEBAR_WIDTH = 230;

    /**
     * Apply dark-mode styling to a JTable with custom renderers.
     */
    public static void styleTable(JTable table) {
        table.setFont(FONT_TABLE);
        table.setRowHeight(36);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(TABLE_SELECTION);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setGridColor(DIVIDER);
        table.setBackground(BG_CARD);
        table.setForeground(TEXT_PRIMARY);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setBorder(null);

        // Custom cell renderer for alternating row colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    c.setBackground(TABLE_SELECTION);
                    c.setForeground(TEXT_WHITE);
                } else {
                    c.setBackground(row % 2 == 0 ? BG_CARD : TABLE_ROW_ALT);
                    c.setForeground(TEXT_PRIMARY);
                }
                ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                return c;
            }
        });

        // Custom header renderer — dark with accent underline
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = new JLabel(value != null ? value.toString() : "");
                label.setFont(FONT_TABLE_HEADER);
                label.setForeground(ACCENT);
                label.setBackground(TABLE_HEADER);
                label.setOpaque(true);
                label.setHorizontalAlignment(SwingConstants.LEFT);
                label.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)
                ));
                return label;
            }
        });
        header.setPreferredSize(new Dimension(0, 44));
        header.setReorderingAllowed(false);
    }

    /**
     * Create a styled dark-mode button with hover animation.
     */
    public static JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Store original color for animation
        final Color original = bgColor;
        final Color hovered = bgColor.brighter();

        // Hover animation
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hovered);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(original);
            }
        });

        return btn;
    }

    /** Create a styled label with primary text color */
    public static JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(TEXT_SECONDARY);
        return label;
    }

    /** Create a styled text field with dark background */
    public static JTextField createStyledTextField() {
        JTextField field = new JTextField(15);
        field.setFont(FONT_LABEL);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    /** Create a styled form panel (dark card) */
    public static JPanel createFormPanel(int width) {
        JPanel panel = new JPanel();
        panel.setBackground(BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        panel.setPreferredSize(new Dimension(width, 0));
        panel.setLayout(new GridBagLayout());
        return panel;
    }

    /** Create a styled scroll pane with dark borders */
    public static JScrollPane createStyledScrollPane(JTable table) {
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(BORDER));
        sp.getViewport().setBackground(BG_CARD);
        sp.setBackground(BG_DARK);
        return sp;
    }

    /** Create a styled combo box for dark mode */
    public static <T> void styleComboBox(JComboBox<T> combo) {
        combo.setFont(FONT_LABEL);
        combo.setBackground(BG_INPUT);
        combo.setForeground(TEXT_PRIMARY);
        combo.setBorder(BorderFactory.createLineBorder(BORDER));
    }
}
