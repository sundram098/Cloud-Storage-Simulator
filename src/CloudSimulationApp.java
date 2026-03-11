import gui.LoginFrame;
import managers.UserManager;

import javax.swing.*;

/**
 * CloudSimulationApp - Main entry point for the Cloud Storage Simulation
 * 
 * This application simulates a cloud storage system like Google Drive with:
 * - User authentication (login/register)
 * - File upload/download
 * - File management (view, delete)
 * - Local storage
 * - GUI interface
 * 
 * @author Sambhav
 * @version 1.0
 */
public class CloudSimulationApp {
    
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show login frame
        SwingUtilities.invokeLater(() -> {
            UserManager userManager = new UserManager();
            LoginFrame loginFrame = new LoginFrame(userManager);
            loginFrame.setVisible(true);
        });
    }
}
