import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileNotFoundException;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MainPageWithBackground extends JPanel {
    
    private JPanel contentPanel;
    private JPanel centralCard;

    public MainPageWithBackground() {
        setLayout(new BorderLayout());
        
        // Create main content panel with background
        contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                
                // Enable antialiasing for smoother rendering
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create gradient background as fallback
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(45, 52, 54), 
                    0, getHeight(), new Color(99, 110, 114)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Try to load and draw background image
                try {
                    // Load image using the class loader to ensure proper resource loading
                    File imageFile = new File("bg.png");
                    if (!imageFile.exists()) {
                        System.out.println("Background image not found at: " + imageFile.getAbsolutePath());
                        throw new FileNotFoundException("Background image not found");
                    }
                    
                    Image image = ImageIO.read(imageFile);
                    if (image != null) {
                        // Scale image to cover the entire area
                        int imgWidth = image.getWidth(null);
                        int imgHeight = image.getHeight(null);
                        
                        if (imgWidth > 0 && imgHeight > 0) {
                            double scaleX = (double) getWidth() / imgWidth;
                            double scaleY = (double) getHeight() / imgHeight;
                            // Use the larger scale to ensure full coverage
                            double scale = Math.max(scaleX, scaleY);
                            
                            int scaledWidth = (int) (imgWidth * scale);
                            int scaledHeight = (int) (imgHeight * scale);
                            // Center the image
                            int x = (getWidth() - scaledWidth) / 2;
                            int y = (getHeight() - scaledHeight) / 2;
                            
                            // Create a scaled instance for better quality
                            Image scaledImage = image.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_AREA_AVERAGING);
                            
                            // Draw with slight transparency for better text visibility
                            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));
                            g2d.drawImage(scaledImage, x, y, this);
                            
                            // Optional: Add a slight overlay to ensure text readability
                            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.2f));
                            g2d.setColor(new Color(0, 0, 0));
                            g2d.fillRect(0, 0, getWidth(), getHeight());
                        }
                    }
                } catch (Exception e) {
                    // Background image not found, gradient will be used
                }
                
                g2d.dispose();
            }
        };
        
        contentPanel.setLayout(new GridBagLayout());
        
        // Create central card panel with glass effect
        centralCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Glass effect background
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.15f));
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                // Border highlight
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
                g2d.setStroke(new BasicStroke(2));
                g2d.setColor(Color.WHITE);
                g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 25, 25);
                
                g2d.dispose();
            }
        };
        
        centralCard.setOpaque(false);
        centralCard.setLayout(new GridBagLayout());
        centralCard.setBorder(new EmptyBorder(40, 50, 40, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Main Title with shadow effect
        JLabel titleLabel = new JLabel("FILE SECURITY SYSTEM") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                
                // Shadow effect
                g2d.setColor(new Color(0, 0, 0, 100));
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(getText(), x + 2, y + 2);
                
                // Main text
                g2d.setColor(getForeground());
                g2d.drawString(getText(), x, y);
                g2d.dispose();
            }
        };
        
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(0, 0, 40, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        centralCard.add(titleLabel, gbc);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Secure • Encrypt • Protect");
        subtitleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        subtitleLabel.setForeground(new Color(220, 220, 220));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 50, 0);
        centralCard.add(subtitleLabel, gbc);
        
        // Button panel for better organization
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints btnGbc = new GridBagConstraints();
        btnGbc.insets = new Insets(10, 0, 10, 0);
        btnGbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Create enhanced buttons without icons
        ModernButton btnRegister = new ModernButton("Create Account", 
            new Color(74, 144, 226), new Color(56, 120, 198), null);
        btnRegister.addActionListener(e -> AppManager.getInstance().showRegisterPage());
        
        ModernButton btnLogin = new ModernButton("Sign In", 
            new Color(76, 217, 100), new Color(56, 178, 78), null);
        btnLogin.addActionListener(e -> AppManager.getInstance().showLoginPage());
        
        ModernButton btnExit = new ModernButton("Exit", 
            new Color(255, 107, 107), new Color(214, 48, 49), null);
        btnExit.addActionListener(e -> AppManager.getInstance().exit());
        
        btnGbc.gridy = 0;
        buttonPanel.add(btnRegister, btnGbc);
        btnGbc.gridy = 1;
        buttonPanel.add(btnLogin, btnGbc);
        btnGbc.gridy = 2;
        buttonPanel.add(btnExit, btnGbc);
        
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 0, 0);
        centralCard.add(buttonPanel, gbc);
        
        // Add central card to content panel
        GridBagConstraints cardGbc = new GridBagConstraints();
        cardGbc.gridx = 0;
        cardGbc.gridy = 0;
        cardGbc.anchor = GridBagConstraints.CENTER;
        contentPanel.add(centralCard, cardGbc);
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    public Container getContentPane() {
        return contentPanel;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppManager.getInstance().start();
        });
    }
}

// Modern Button Class with enhanced styling
class ModernButton extends JButton {
    private Color primaryColor;
    private Color hoverColor;
    private ImageIcon icon;
    private boolean isHovered = false;
    private boolean isPressed = false;
    
    public ModernButton(String text, Color primaryColor, Color hoverColor, String iconPath) {
        super(text);
        this.primaryColor = primaryColor;
        this.hoverColor = hoverColor;
        this.icon = null;
        if (iconPath != null) {
            try {
                ImageIcon originalIcon = new ImageIcon(iconPath);
                Image scaledImage = originalIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
                this.icon = new ImageIcon(scaledImage);
            } catch (Exception e) {
                System.err.println("Could not load icon: " + iconPath);
            }
        }
        
        setupButton();
        addMouseListeners();
    }
    
    private void setupButton() {
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 16));
        setPreferredSize(new Dimension(250, 55));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    private void addMouseListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
            
            @Override
            public void mousePressed(MouseEvent e) {
                isPressed = true;
                repaint();
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                isPressed = false;
                repaint();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Determine colors based on state
        Color bgColor = isHovered ? hoverColor : primaryColor;
        if (isPressed) {
            bgColor = bgColor.darker();
        }
        
        // Draw shadow
        g2d.setColor(new Color(0, 0, 0, 50));
        g2d.fillRoundRect(3, 3, getWidth() - 3, getHeight() - 3, 15, 15);
        
        // Draw button background with gradient
        GradientPaint gradient = new GradientPaint(
            0, 0, bgColor,
            0, getHeight(), bgColor.darker()
        );
        g2d.setPaint(gradient);
        g2d.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 3, 15, 15);
        
        // Draw subtle border
        g2d.setColor(new Color(255, 255, 255, 30));
        g2d.setStroke(new BasicStroke(1));
        g2d.drawRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 15, 15);
        
        // Draw text and icon
        g2d.setColor(getForeground());
        g2d.setFont(getFont());
        FontMetrics fm = g2d.getFontMetrics();
        
        String text = getText();
        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getHeight();
        
        int totalWidth = textWidth;
        if (icon != null) {
            totalWidth += icon.getIconWidth() + 10; // 10 pixels spacing between icon and text
        }
        
        int startX = (getWidth() - totalWidth) / 2;
        int textY = (getHeight() - textHeight) / 2 + fm.getAscent();
        
        // Draw icon if available
        if (icon != null) {
            int iconY = (getHeight() - icon.getIconHeight()) / 2;
            icon.paintIcon(this, g2d, startX, iconY);
            startX += icon.getIconWidth() + 10; // Move text position after icon
        }
        
        // Text shadow for better readability
        g2d.setColor(new Color(0, 0, 0, 100));
        g2d.drawString(text, startX + 1, textY + 1);
        
        // Main text
        g2d.setColor(getForeground());
        g2d.drawString(text, startX, textY);
        
        g2d.dispose();
    }
}
