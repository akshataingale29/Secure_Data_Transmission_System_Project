import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginUser implements ActionListener {

    private JPanel jpInfo, cardPanel;
    private JLabel lbName, lbPass, lbTitle, lbSubtitle;
    private JTextField txtName;
    private JPasswordField txtPass;
    private ModernButton btnLogin, btnBack;

    LoginUser() {
        // Main background panel with gradient
        jpInfo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create dynamic gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(67, 56, 202), 
                    getWidth(), getHeight(), new Color(147, 51, 234)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Try to overlay background image with transparency
                try {
                    ImageIcon bg = new ImageIcon("./bg.png");
                    Image img = bg.getImage();
                    if (img != null) {
                        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
                        g2d.drawImage(img, 0, 0, getWidth(), getHeight(), this);
                    }
                } catch (Exception e) {
                    // Background image not found, use gradient only
                }
                
                g2d.dispose();
            }
        };
        jpInfo.setLayout(new GridBagLayout());

        // Modern card panel with glass morphism effect
        cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Glass morphism background
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.1f));
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                // Subtle border
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.setColor(Color.WHITE);
                g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 25, 25);
                
                // Inner shadow effect
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.05f));
                g2d.setColor(Color.BLACK);
                g2d.fillRoundRect(3, 3, getWidth() - 6, getHeight() - 6, 22, 22);
                
                g2d.dispose();
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setLayout(new GridBagLayout());
        cardPanel.setBorder(new EmptyBorder(50, 60, 50, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        
        // Enhanced title with custom styling
        lbTitle = new JLabel("Welcome Back") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                
                // Text shadow
                g2d.setColor(new Color(0, 0, 0, 80));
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
        lbTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lbTitle.setForeground(Color.WHITE);
        lbTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 10, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        cardPanel.add(lbTitle, gbc);

        // Subtitle
        lbSubtitle = new JLabel("Sign in to your account");
        lbSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbSubtitle.setForeground(new Color(200, 200, 200));
        lbSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        cardPanel.add(lbSubtitle, gbc);

        // Username field with modern styling
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(10, 0, 5, 0);
        
        lbName = new JLabel("Username");
        lbName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbName.setForeground(Color.WHITE);
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        cardPanel.add(lbName, gbc);

        txtName = new ModernTextField();
        txtName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtName.setPreferredSize(new Dimension(320, 50));
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 20, 0);
        cardPanel.add(txtName, gbc);

        // Password field
        lbPass = new JLabel("Password");
        lbPass.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbPass.setForeground(Color.WHITE);
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.insets = new Insets(10, 0, 5, 0);
        cardPanel.add(lbPass, gbc);

        txtPass = new ModernPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPass.setPreferredSize(new Dimension(320, 50));
        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 30, 0);
        cardPanel.add(txtPass, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        
        btnLogin = new ModernButton("Sign In", new Color(59, 130, 246), new Color(37, 99, 235), "🔐");
        btnLogin.setPreferredSize(new Dimension(150, 50));
        btnLogin.addActionListener(this);
        
        btnBack = new ModernButton("Back to Main", new Color(107, 114, 128), new Color(75, 85, 99), "⬅️");
        btnBack.setPreferredSize(new Dimension(150, 50));
        btnBack.addActionListener(this);
        
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnBack);
        
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.insets = new Insets(15, 0, 0, 0);
        cardPanel.add(buttonPanel, gbc);

        // Add card to main panel
        GridBagConstraints mainGbc = new GridBagConstraints();
        mainGbc.gridx = 0;
        mainGbc.gridy = 0;
        mainGbc.anchor = GridBagConstraints.CENTER;
        jpInfo.add(cardPanel, mainGbc);
    }

    public JPanel getPanel() {
        return jpInfo;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        Object obj = ae.getSource();

        if (obj == btnLogin) {
            if (txtName.getText().trim().equals("")) {
                showModernMessage("Please enter your username", "Empty Field", JOptionPane.WARNING_MESSAGE);
                txtName.requestFocus();
            } else if (txtPass.getPassword().length == 0) {
                showModernMessage("Please enter your password", "Empty Field", JOptionPane.WARNING_MESSAGE);
                txtPass.requestFocus();
            } else {
                String name = txtName.getText().trim();
                String pass = new String(txtPass.getPassword());
                
                // Authenticate against database
                if (DatabaseHandler.authenticateUser(name, pass)) {
                    showModernMessage("🎉 Welcome back, " + name + "!\nLogin successful.", "Welcome", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Set the current user in the AppManager
                    AppManager.getInstance().setCurrentUser(name);
                    
                    // Show the file options page
                    AppManager.getInstance().showLockFilePage();
                    
                    txtClear();
                } else {
                    showModernMessage("❌ Invalid username or password.\n\nDefault credentials:\nUsername: admin\nPassword: admin123", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    txtPass.setText(""); // Clear only password field
                    txtPass.requestFocus();
                }
            }
        } else if (obj == btnBack) {
            AppManager.getInstance().showMainPage();
        }
    }
    
    private void showModernMessage(String message, String title, int messageType) {
        UIManager.put("OptionPane.background", new Color(45, 52, 54));
        UIManager.put("Panel.background", new Color(45, 52, 54));
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
        JOptionPane.showMessageDialog(null, message, title, messageType);
    }

    void txtClear() {
        txtName.setText("");
        txtPass.setText("");
        txtName.requestFocus();
    }
}

// Modern TextField with rounded corners and focus effects
class ModernTextField extends JTextField {
    private boolean isFocused = false;
    
    public ModernTextField() {
        setOpaque(false);
        setBorder(new EmptyBorder(12, 16, 12, 16));
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
        setForeground(new Color(55, 65, 81));
        setCaretColor(new Color(59, 130, 246));
        
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                repaint();
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                repaint();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Background
        g2d.setColor(new Color(255, 255, 255, 250));
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        
        // Border
        if (isFocused) {
            g2d.setColor(new Color(59, 130, 246));
            g2d.setStroke(new BasicStroke(2));
        } else {
            g2d.setColor(new Color(209, 213, 219));
            g2d.setStroke(new BasicStroke(1));
        }
        g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 12, 12);
        
        g2d.dispose();
        super.paintComponent(g);
    }
}

// Modern PasswordField with similar styling
class ModernPasswordField extends JPasswordField {
    private boolean isFocused = false;
    
    public ModernPasswordField() {
        setOpaque(false);
        setBorder(new EmptyBorder(12, 16, 12, 16));
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
        setForeground(new Color(55, 65, 81));
        setCaretColor(new Color(59, 130, 246));
        
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                repaint();
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                repaint();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Background
        g2d.setColor(new Color(255, 255, 255, 250));
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        
        // Border
        if (isFocused) {
            g2d.setColor(new Color(59, 130, 246));
            g2d.setStroke(new BasicStroke(2));
        } else {
            g2d.setColor(new Color(209, 213, 219));
            g2d.setStroke(new BasicStroke(1));
        }
        g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 12, 12);
        
        g2d.dispose();
        super.paintComponent(g);
    }
}
