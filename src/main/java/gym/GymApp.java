package gym;

import gym.dao.DatabaseInitializer;
import gym.ui.LoginFrame;
import javax.swing.*;
import java.awt.*;

/**
 * Gym Management System - Main Entry Point
 * Dark Mode Theme with Cross-Platform Look and Feel
 */
public class GymApp {

    public static void main(String[] args) {
        configureLookAndFeel();
        System.out.println("Starting Gym Management System...");
        DatabaseInitializer.initialize();

        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }

    private static void configureLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set Look and Feel.");
        }

        Color dark = new Color(18, 18, 24);
        Color card = new Color(28, 28, 38);
        Color input = new Color(38, 38, 52);
        Color border = new Color(50, 50, 70);
        Color text = new Color(230, 230, 240);
        Color accent = new Color(0, 210, 180);
        Font defaultFont = new Font("Calibri", Font.PLAIN, 13);
        Font boldFont = new Font("Calibri", Font.BOLD, 13);

        // Global dark-mode defaults
        UIManager.put("Panel.background", dark);
        UIManager.put("Label.foreground", text);
        UIManager.put("Label.font", defaultFont);
        UIManager.put("Button.font", boldFont);
        UIManager.put("Button.background", card);
        UIManager.put("Button.foreground", text);
        UIManager.put("Button.focus", new Color(0, 0, 0, 0));
        UIManager.put("TextField.font", defaultFont);
        UIManager.put("TextField.background", input);
        UIManager.put("TextField.foreground", text);
        UIManager.put("TextField.caretForeground", accent);
        UIManager.put("TextArea.background", card);
        UIManager.put("TextArea.foreground", text);
        UIManager.put("TextArea.font", defaultFont);
        UIManager.put("ComboBox.font", defaultFont);
        UIManager.put("ComboBox.background", input);
        UIManager.put("ComboBox.foreground", text);
        UIManager.put("ComboBox.selectionBackground", accent);
        UIManager.put("ComboBox.selectionForeground", Color.WHITE);
        UIManager.put("Table.font", defaultFont);
        UIManager.put("Table.background", card);
        UIManager.put("Table.foreground", text);
        UIManager.put("Table.selectionBackground", new Color(0, 210, 180, 50));
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("Table.gridColor", border);
        UIManager.put("TableHeader.font", boldFont);
        UIManager.put("TableHeader.background", new Color(22, 22, 32));
        UIManager.put("TableHeader.foreground", accent);
        UIManager.put("ScrollPane.background", dark);
        UIManager.put("ScrollBar.background", dark);
        UIManager.put("ScrollBar.thumb", card);
        UIManager.put("Viewport.background", card);
        UIManager.put("TabbedPane.font", boldFont);
        UIManager.put("TabbedPane.background", card);
        UIManager.put("TabbedPane.foreground", text);
        UIManager.put("TabbedPane.selected", accent);
        UIManager.put("TabbedPane.contentAreaColor", card);
        UIManager.put("OptionPane.background", card);
        UIManager.put("OptionPane.messageForeground", text);
        UIManager.put("OptionPane.messageFont", defaultFont);
        UIManager.put("Separator.foreground", border);
        UIManager.put("ToolTip.background", card);
        UIManager.put("ToolTip.foreground", text);
        UIManager.put("ToolTip.font", defaultFont);
    }
}
