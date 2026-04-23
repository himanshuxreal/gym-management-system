package gym.ui;

import gym.service.AuthService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Dark Mode Login Frame with animated elements.
 */
public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private final AuthService authService;
    private Timer pulseTimer;
    private float glowAlpha = 0f;
    private boolean glowUp = true;

    public LoginFrame() {
        authService = new AuthService();
        initComponents();
        startPulseAnimation();
    }

    private void initComponents() {
        setTitle("Gym Management System - Login");
        setSize(480, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(false);

        // Root panel — dark background
        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Gradient background
                GradientPaint gp = new GradientPaint(0, 0, UIConstants.BG_DARK,
                        0, getHeight(), new Color(22, 22, 35));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        root.setOpaque(false);

        // ===== TOP SECTION: Logo =====
        JPanel topPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(UIConstants.BG_SIDEBAR_HEAD);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Accent bar at bottom
                g2.setColor(UIConstants.ACCENT);
                g2.fillRect(0, getHeight() - 3, getWidth(), 3);
                g2.dispose();
            }
        };
        topPanel.setPreferredSize(new Dimension(0, 110));
        topPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbcTop = new GridBagConstraints();
        gbcTop.gridx = 0;
        gbcTop.gridy = 0;

        JLabel gymIcon = new JLabel("GYM");
        gymIcon.setFont(new Font("Consolas", Font.BOLD, 40));
        gymIcon.setForeground(UIConstants.ACCENT);
        topPanel.add(gymIcon, gbcTop);

        gbcTop.gridy = 1;
        JLabel subLabel = new JLabel("MANAGEMENT SYSTEM");
        subLabel.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        subLabel.setForeground(UIConstants.TEXT_SECONDARY);
        topPanel.add(subLabel, gbcTop);

        root.add(topPanel, BorderLayout.NORTH);

        // ===== CENTER: Login Form =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 50, 8, 50);

        // Sign in label
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel signInLabel = new JLabel("Sign In");
        signInLabel.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
        signInLabel.setForeground(UIConstants.TEXT_PRIMARY);
        gbc.insets = new Insets(30, 50, 5, 50);
        formPanel.add(signInLabel, gbc);

        gbc.gridy = 1;
        JLabel subSignIn = new JLabel("Enter your credentials to continue");
        subSignIn.setFont(new Font("Calibri", Font.PLAIN, 13));
        subSignIn.setForeground(UIConstants.TEXT_SECONDARY);
        gbc.insets = new Insets(0, 50, 25, 50);
        formPanel.add(subSignIn, gbc);

        // Username
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 50, 2, 50);
        JLabel userLabel = new JLabel("USERNAME");
        userLabel.setFont(new Font("Calibri", Font.BOLD, 11));
        userLabel.setForeground(UIConstants.ACCENT);
        formPanel.add(userLabel, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 50, 12, 50);
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Calibri", Font.PLAIN, 15));
        usernameField.setBackground(UIConstants.BG_INPUT);
        usernameField.setForeground(UIConstants.TEXT_PRIMARY);
        usernameField.setCaretColor(UIConstants.ACCENT);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.BORDER),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        usernameField.setPreferredSize(new Dimension(300, 44));
        formPanel.add(usernameField, gbc);

        // Password
        gbc.gridy = 4;
        gbc.insets = new Insets(5, 50, 2, 50);
        JLabel passLabel = new JLabel("PASSWORD");
        passLabel.setFont(new Font("Calibri", Font.BOLD, 11));
        passLabel.setForeground(UIConstants.ACCENT);
        formPanel.add(passLabel, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(0, 50, 20, 50);
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Calibri", Font.PLAIN, 15));
        passwordField.setBackground(UIConstants.BG_INPUT);
        passwordField.setForeground(UIConstants.TEXT_PRIMARY);
        passwordField.setCaretColor(UIConstants.ACCENT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.BORDER),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        passwordField.setPreferredSize(new Dimension(300, 44));
        formPanel.add(passwordField, gbc);

        // Animated LOGIN button
        gbc.gridy = 6;
        gbc.insets = new Insets(5, 50, 10, 50);
        JButton loginBtn = new JButton("LOGIN") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        loginBtn.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
        loginBtn.setBackground(UIConstants.ACCENT);
        loginBtn.setForeground(new Color(10, 10, 16));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setOpaque(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.setPreferredSize(new Dimension(300, 46));

        // Button hover animation
        loginBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loginBtn.setBackground(UIConstants.ACCENT_HOVER);
                loginBtn.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginBtn.setBackground(UIConstants.ACCENT);
                loginBtn.repaint();
            }
        });
        formPanel.add(loginBtn, gbc);

        // Hint
        gbc.gridy = 7;
        gbc.insets = new Insets(5, 50, 20, 50);
        JLabel hintLabel = new JLabel("Default: admin / admin123", SwingConstants.CENTER);
        hintLabel.setFont(new Font("Calibri", Font.ITALIC, 12));
        hintLabel.setForeground(UIConstants.TEXT_SECONDARY);
        formPanel.add(hintLabel, gbc);

        root.add(formPanel, BorderLayout.CENTER);

        // Events
        loginBtn.addActionListener(e -> handleLogin());
        passwordField.addActionListener(e -> handleLogin());

        setContentPane(root);
    }

    /** Pulsing glow animation for the accent bar */
    private void startPulseAnimation() {
        pulseTimer = new Timer(50, e -> {
            if (glowUp) {
                glowAlpha += 0.03f;
                if (glowAlpha >= 1f)
                    glowUp = false;
            } else {
                glowAlpha -= 0.03f;
                if (glowAlpha <= 0.1f)
                    glowUp = true;
            }
            repaint();
        });
        pulseTimer.start();
    }

    @Override
    public void dispose() {
        if (pulseTimer != null)
            pulseTimer.stop();
        super.dispose();
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (authService.authenticate(username, password)) {
            dispose();
            new MainFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password!",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
        }
    }
}
