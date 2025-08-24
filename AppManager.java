import java.awt.*;
import javax.swing.*;

public class AppManager {
    // Singleton instance
    private static AppManager instance;
    
    // Main application frame
    private JFrame mainFrame;
    
    // Different panels for our application
    private MainPageWithBackground mainPage;
    private LoginUser loginPanel;
    private RegisterUser registerPanel;
    private LockFileEnhanced lockFilePanel;
    private UnlockFileEnhanced unlockFilePanel;
    
    // Current logged in user
    private String currentUser = null;
    
    // Private constructor for Singleton pattern
    private AppManager() {
        // Initialize the database
        DatabaseHandler.initializeDatabase();
        
        // Create the main frame
        mainFrame = new JFrame("File Security System");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(1000, 800);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setResizable(true);
        
        // Initialize the main page
        mainPage = new MainPageWithBackground();
    }
    
    // Get the singleton instance
    public static AppManager getInstance() {
        if (instance == null) {
            instance = new AppManager();
        }
        return instance;
    }
    
    // Start the application
    public void start() {
        showMainPage();
        mainFrame.setVisible(true);
    }
    
    // Show the main page
    public void showMainPage() {
        if (mainPage == null) {
            mainPage = new MainPageWithBackground();
        }
        setCurrentPanel(mainPage.getContentPane());
        mainFrame.setTitle("File Security System - Main");
    }
    
    // Show the login page
    public void showLoginPage() {
        if (loginPanel == null) {
            loginPanel = new LoginUser();
        }
        setCurrentPanel(loginPanel.getPanel());
        mainFrame.setTitle("File Security System - Login");
    }
    
    // Show the registration page
    public void showRegisterPage() {
        if (registerPanel == null) {
            registerPanel = new RegisterUser();
        }
        setCurrentPanel(registerPanel.getPanel());
        mainFrame.setTitle("File Security System - Register");
    }
    
    // Show the file lock page
    public void showLockFilePage() {
        if (lockFilePanel == null) {
            lockFilePanel = new LockFileEnhanced();
        }
        setCurrentPanel(lockFilePanel.getPanel());
        mainFrame.setTitle("File Security System - Encrypt File");
    }
    
    // Show the file unlock page
    public void showUnlockFilePage() {
        if (unlockFilePanel == null) {
            unlockFilePanel = new UnlockFileEnhanced();
        }
        setCurrentPanel(unlockFilePanel.getPanel());
        mainFrame.setTitle("File Security System - Decrypt File");
    }
    
    // Set the current panel in the frame
    private void setCurrentPanel(Container panel) {
        mainFrame.setContentPane(panel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }
    
    // Set the current logged in user
    public void setCurrentUser(String username) {
        this.currentUser = username;
    }
    
    // Get the current logged in user
    public String getCurrentUser() {
        return currentUser;
    }
    
    // Check if a user is logged in
    public boolean isUserLoggedIn() {
        return currentUser != null;
    }
    
    // Log out the current user
    public void logout() {
        currentUser = null;
        showMainPage();
    }
    
    // Close the application
    public void exit() {
        DatabaseHandler.closeConnection();
        mainFrame.dispose();
        System.exit(0);
    }
    
    // Main method to start the application
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Start the application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            AppManager.getInstance().start();
        });
    }
}
