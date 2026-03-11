package gui;

import managers.UserManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * LoginFrame provides the login and registration interface
 */
public class LoginFrame extends JFrame {
    private UserManager userManager;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel statusLabel;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    
    public LoginFrame(UserManager userManager) {
        this.userManager = userManager;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Cloud Storage - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Create main panel with card layout
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        
        // Create login and register panels
        JPanel loginPanel = createLoginPanel();
        JPanel registerPanel = createRegisterPanel();
        
        cardPanel.add(loginPanel, "LOGIN");
        cardPanel.add(registerPanel, "REGISTER");
        
        add(cardPanel);
        
        // Show login panel by default
        cardLayout.show(cardPanel, "LOGIN");
    }
    
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setBackground(new Color(250, 251, 252));
        
        // Title
        JLabel titleLabel = new JLabel("Cloud Storage Login");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setForeground(new Color(13, 71, 161));
        
        // Icon
        JLabel iconLabel = new JLabel("☁");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 70));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        iconLabel.setForeground(new Color(33, 150, 243));
        
        panel.add(Box.createVerticalStrut(20));
        panel.add(iconLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(30));
        
        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        userLabel.setForeground(new Color(60, 60, 60));
        
        usernameField = new JTextField(20);
        usernameField.setMaximumSize(new Dimension(320, 40));
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panel.add(userLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(usernameField);
        panel.add(Box.createVerticalStrut(15));
        
        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passLabel.setForeground(new Color(60, 60, 60));
        
        passwordField = new JPasswordField(20);
        passwordField.setMaximumSize(new Dimension(320, 40));
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panel.add(passLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(25));
        
        // Login button
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        loginButton.setMaximumSize(new Dimension(320, 45));
        loginButton.setBackground(new Color(33, 150, 243));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(e -> handleLogin());
        
        // Hover effect
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(25, 118, 210));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(33, 150, 243));
            }
        });
        
        panel.add(loginButton);
        panel.add(Box.createVerticalStrut(15));
        
        // Switch to register
        JButton switchToRegister = new JButton("Don't have an account? Register here");
        switchToRegister.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        switchToRegister.setMaximumSize(new Dimension(320, 35));
        switchToRegister.setBackground(new Color(76, 175, 80));
        switchToRegister.setForeground(Color.WHITE);
        switchToRegister.setFocusPainted(false);
        switchToRegister.setBorderPainted(false);
        switchToRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        switchToRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        switchToRegister.addActionListener(e -> cardLayout.show(cardPanel, "REGISTER"));
        
        // Hover effect
        switchToRegister.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                switchToRegister.setBackground(new Color(67, 160, 71));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                switchToRegister.setBackground(new Color(76, 175, 80));
            }
        });
        
        panel.add(switchToRegister);
        panel.add(Box.createVerticalStrut(20));
        
        // Status label
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statusLabel.setForeground(new Color(211, 47, 47));
        
        panel.add(statusLabel);
        
        // Add enter key listener
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        });
        
        return panel;
    }
    
    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setBackground(new Color(250, 251, 252));
        
        // Title
        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setForeground(new Color(56, 142, 60));
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Join Cloud Storage Today");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setForeground(new Color(120, 120, 120));
        
        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(subtitleLabel);
        panel.add(Box.createVerticalStrut(25));
        
        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        userLabel.setForeground(new Color(60, 60, 60));
        
        JTextField regUsernameField = new JTextField(20);
        regUsernameField.setMaximumSize(new Dimension(320, 40));
        regUsernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        regUsernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panel.add(userLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(regUsernameField);
        panel.add(Box.createVerticalStrut(12));
        
        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        emailLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        emailLabel.setForeground(new Color(60, 60, 60));
        
        JTextField regEmailField = new JTextField(20);
        regEmailField.setMaximumSize(new Dimension(320, 40));
        regEmailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        regEmailField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panel.add(emailLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(regEmailField);
        panel.add(Box.createVerticalStrut(12));
        
        // Password
        JLabel passLabel = new JLabel("Password (min 4 characters):");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passLabel.setForeground(new Color(60, 60, 60));
        
        JPasswordField regPasswordField = new JPasswordField(20);
        regPasswordField.setMaximumSize(new Dimension(320, 40));
        regPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        regPasswordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panel.add(passLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(regPasswordField);
        panel.add(Box.createVerticalStrut(25));
        
        // Register button
        registerButton = new JButton("Create Account");
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        registerButton.setMaximumSize(new Dimension(320, 45));
        registerButton.setBackground(new Color(76, 175, 80));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> handleRegister(regUsernameField, regEmailField, regPasswordField));
        
        // Hover effect
        registerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(67, 160, 71));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(76, 175, 80));
            }
        });
        
        panel.add(registerButton);
        panel.add(Box.createVerticalStrut(15));
        
        // Switch to login
        JButton switchToLogin = new JButton("Already have an account? Login here");
        switchToLogin.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        switchToLogin.setMaximumSize(new Dimension(320, 35));
        switchToLogin.setBackground(new Color(33, 150, 243));
        switchToLogin.setForeground(Color.WHITE);
        switchToLogin.setFocusPainted(false);
        switchToLogin.setBorderPainted(false);
        switchToLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        switchToLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        switchToLogin.addActionListener(e -> {
            cardLayout.show(cardPanel, "LOGIN");
            statusLabel.setText(" ");
        });
        
        // Hover effect
        switchToLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                switchToLogin.setBackground(new Color(25, 118, 210));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                switchToLogin.setBackground(new Color(33, 150, 243));
            }
        });
        
        panel.add(switchToLogin);
        panel.add(Box.createVerticalStrut(20));
        
        // Status label for registration
        JLabel regStatusLabel = new JLabel(" ");
        regStatusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        regStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(regStatusLabel);
        
        // Store reference for status updates
        registerButton.putClientProperty("statusLabel", regStatusLabel);
        
        return panel;
    }
    
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please enter username and password");
            statusLabel.setForeground(new Color(211, 47, 47));
            return;
        }
        
        if (userManager.loginUser(username, password)) {
            statusLabel.setText("Login successful!");
            statusLabel.setForeground(new Color(56, 142, 60));
            
            // Open main dashboard
            SwingUtilities.invokeLater(() -> {
                MainDashboard dashboard = new MainDashboard(userManager);
                dashboard.setVisible(true);
                dispose();
            });
        } else {
            statusLabel.setText("Invalid username or password");
            statusLabel.setForeground(new Color(211, 47, 47));
        }
    }
    
    private void handleRegister(JTextField usernameField, JTextField emailField, JPasswordField passwordField) {
        JLabel statusLabel = (JLabel) registerButton.getClientProperty("statusLabel");
        
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please fill all fields");
            statusLabel.setForeground(new Color(211, 47, 47));
            return;
        }
        
        if (password.length() < 4) {
            statusLabel.setText("Password must be at least 4 characters");
            statusLabel.setForeground(new Color(211, 47, 47));
            return;
        }
        
        if (userManager.registerUser(username, password, email)) {
            statusLabel.setText("Registration successful! Please login.");
            statusLabel.setForeground(new Color(56, 142, 60));
            
            // Clear fields
            usernameField.setText("");
            emailField.setText("");
            passwordField.setText("");
            
            // Switch to login after 2 seconds
            Timer timer = new Timer(2000, e -> cardLayout.show(cardPanel, "LOGIN"));
            timer.setRepeats(false);
            timer.start();
        } else {
            statusLabel.setText("Username already exists or invalid input");
            statusLabel.setForeground(new Color(211, 47, 47));
        }
    }
}
