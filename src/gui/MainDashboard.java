package gui;

import managers.FileManager;
import managers.UserManager;
import models.FileMetadata;
import models.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;

/**
 * MainDashboard provides the main file management interface
 */
public class MainDashboard extends JFrame {
    private UserManager userManager;
    private FileManager fileManager;
    private JTable fileTable;
    private DefaultTableModel tableModel;
    private JLabel storageLabel;
    private JLabel userLabel;
    
    public MainDashboard(UserManager userManager) {
        this.userManager = userManager;
        this.fileManager = new FileManager();
        initializeUI();
        refreshFileList();
    }
    
    private void initializeUI() {
        User currentUser = userManager.getCurrentUser();
        setTitle("Cloud Storage - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        mainPanel.setBackground(new Color(250, 251, 252));
        
        // Top panel - User info and logout
        JPanel topPanel = createTopPanel(currentUser);
        
        // Center panel - File list
        JPanel centerPanel = createCenterPanel();
        
        // Bottom panel - Action buttons
        JPanel bottomPanel = createBottomPanel();
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createTopPanel(User user) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(13, 71, 161));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Left side - User info
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setBackground(new Color(13, 71, 161));
        
        userLabel = new JLabel("<html><span style='font-size:24px'>☁</span> Welcome, " + user.getUsername() + "!</html>");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        userLabel.setForeground(Color.WHITE);
        
        storageLabel = new JLabel();
        storageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        storageLabel.setForeground(new Color(200, 230, 255));
        updateStorageLabel();
        
        leftPanel.add(userLabel);
        leftPanel.add(Box.createHorizontalStrut(20));
        leftPanel.add(storageLabel);
        
        // Right side - Logout button
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        logoutButton.setBackground(new Color(211, 47, 47));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.setPreferredSize(new Dimension(100, 35));
        logoutButton.addActionListener(e -> handleLogout());
        
        // Hover effect
        logoutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutButton.setBackground(new Color(198, 40, 40));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutButton.setBackground(new Color(211, 47, 47));
            }
        });
        
        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(logoutButton, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 10, 5, 10),
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(13, 71, 161), 2),
                "My Files",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 16),
                Color.BLACK
            )
        ));
        
        // Create table
        String[] columnNames = {"File Name", "Size", "Upload Date"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        fileTable = new JTable(tableModel);
        fileTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        fileTable.setForeground(new Color(33, 33, 33));
        fileTable.setRowHeight(30);
        fileTable.setGridColor(new Color(230, 230, 230));
        fileTable.setSelectionBackground(new Color(227, 242, 253));
        fileTable.setSelectionForeground(new Color(13, 71, 161));
        fileTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        fileTable.getTableHeader().setBackground(new Color(13, 71, 161));
        fileTable.getTableHeader().setForeground(Color.BLACK);
        fileTable.getTableHeader().setPreferredSize(new Dimension(fileTable.getTableHeader().getWidth(), 35));
        fileTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(fileTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panel.setBackground(new Color(250, 251, 252));
        
        // Upload button
        JButton uploadButton = new JButton("<html>📤 Upload File</html>");
        uploadButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        uploadButton.setBackground(new Color(76, 175, 80));
        uploadButton.setForeground(Color.WHITE);
        uploadButton.setFocusPainted(false);
        uploadButton.setBorderPainted(false);
        uploadButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        uploadButton.setPreferredSize(new Dimension(160, 45));
        uploadButton.addActionListener(e -> handleUpload());
        
        uploadButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                uploadButton.setBackground(new Color(67, 160, 71));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                uploadButton.setBackground(new Color(76, 175, 80));
            }
        });
        
        // Download button
        JButton downloadButton = new JButton("<html>📥 Download</html>");
        downloadButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        downloadButton.setBackground(new Color(33, 150, 243));
        downloadButton.setForeground(Color.WHITE);
        downloadButton.setFocusPainted(false);
        downloadButton.setBorderPainted(false);
        downloadButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        downloadButton.setPreferredSize(new Dimension(160, 45));
        downloadButton.addActionListener(e -> handleDownload());
        
        downloadButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                downloadButton.setBackground(new Color(25, 118, 210));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                downloadButton.setBackground(new Color(33, 150, 243));
            }
        });
        
        // Delete button
        JButton deleteButton = new JButton("<html>🗑 Delete</html>");
        deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        deleteButton.setBackground(new Color(244, 67, 54));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setBorderPainted(false);
        deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteButton.setPreferredSize(new Dimension(160, 45));
        deleteButton.addActionListener(e -> handleDelete());
        
        deleteButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deleteButton.setBackground(new Color(229, 57, 53));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deleteButton.setBackground(new Color(244, 67, 54));
            }
        });
        
        // Refresh button
        JButton refreshButton = new JButton("<html>🔄 Refresh</html>");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshButton.setBackground(new Color(96, 125, 139));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorderPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.setPreferredSize(new Dimension(160, 45));
        refreshButton.addActionListener(e -> refreshFileList());
        
        refreshButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                refreshButton.setBackground(new Color(84, 110, 122));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                refreshButton.setBackground(new Color(96, 125, 139));
            }
        });
        
        panel.add(uploadButton);
        panel.add(downloadButton);
        panel.add(deleteButton);
        panel.add(refreshButton);
        
        return panel;
    }
    
    private void handleUpload() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select File to Upload");
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            
            // Show progress
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            
            boolean success = fileManager.uploadFile(selectedFile, userManager.getCurrentUser().getUsername());
            
            setCursor(Cursor.getDefaultCursor());
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "File uploaded successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                refreshFileList();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed to upload file. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void handleDownload() {
        int selectedRow = fileTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a file to download.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        List<FileMetadata> files = fileManager.getUserFiles(userManager.getCurrentUser().getUsername());
        FileMetadata selectedFile = files.get(selectedRow);
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save File As");
        fileChooser.setSelectedFile(new File(selectedFile.getFileName()));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File destination = fileChooser.getSelectedFile();
            
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            
            boolean success = fileManager.downloadFile(selectedFile, destination.getAbsolutePath());
            
            setCursor(Cursor.getDefaultCursor());
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "File downloaded successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed to download file. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void handleDelete() {
        int selectedRow = fileTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a file to delete.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        List<FileMetadata> files = fileManager.getUserFiles(userManager.getCurrentUser().getUsername());
        FileMetadata selectedFile = files.get(selectedRow);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete '" + selectedFile.getFileName() + "'?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = fileManager.deleteFile(selectedFile, userManager.getCurrentUser().getUsername());
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "File deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                refreshFileList();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed to delete file. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void handleLogout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            userManager.logoutUser();
            
            SwingUtilities.invokeLater(() -> {
                LoginFrame loginFrame = new LoginFrame(userManager);
                loginFrame.setVisible(true);
                dispose();
            });
        }
    }
    
    private void refreshFileList() {
        tableModel.setRowCount(0);
        
        List<FileMetadata> files = fileManager.getUserFiles(userManager.getCurrentUser().getUsername());
        
        for (FileMetadata file : files) {
            Object[] row = {
                file.getFileName(),
                file.getFileSizeFormatted(),
                file.getUploadDate()
            };
            tableModel.addRow(row);
        }
        
        updateStorageLabel();
    }
    
    private void updateStorageLabel() {
        long storageUsed = fileManager.getUserStorageUsed(userManager.getCurrentUser().getUsername());
        String formattedSize = fileManager.getFormattedStorageSize(storageUsed);
        storageLabel.setText("Storage Used: " + formattedSize);
    }
}
