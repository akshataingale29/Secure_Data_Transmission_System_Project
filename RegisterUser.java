import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class RegisterUser implements ActionListener {

    private JPanel jpInfo, cardPanel;
    private JLabel lbNo, lbName, lbPass, lbTitle, lbSubtitle;
    private ModernTextField txtNo, txtName;
    private ModernPasswordField txtPass;
    private ModernButton btnRegister, btnBack;

    RegisterUser() {
        // Main background panel with gradient
        jpInfo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create dynamic gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(16, 185, 129), 
                    getWidth(), getHeight(), new Color(5, 150, 105)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Try to overlay background image with transparency
                try {
                    ImageIcon bg = new ImageIcon("./bg.png");
                    Image img = bg.getImage();
                    if (img != null) {
                        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.2f));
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
                
                g2d.dispose();
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setLayout(new GridBagLayout());
        cardPanel.setBorder(new EmptyBorder(50, 60, 50, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        
        // Enhanced title
        lbTitle = new JLabel("Create Account") {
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
        lbSubtitle = new JLabel("Join our secure platform");
        lbSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbSubtitle.setForeground(new Color(200, 200, 200));
        lbSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        cardPanel.add(lbSubtitle, gbc);

        // Form fields
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(10, 0, 5, 0);
        
        // User Number field
        lbNo = new JLabel("User ID");
        lbNo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbNo.setForeground(Color.WHITE);
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        cardPanel.add(lbNo, gbc);

        txtNo = new ModernTextField();
        txtNo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNo.setPreferredSize(new Dimension(320, 50));
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 20, 0);
        cardPanel.add(txtNo, gbc);

        // Username field
        lbName = new JLabel("Username");
        lbName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbName.setForeground(Color.WHITE);
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.insets = new Insets(10, 0, 5, 0);
        cardPanel.add(lbName, gbc);

        txtName = new ModernTextField();
        txtName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtName.setPreferredSize(new Dimension(320, 50));
        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 20, 0);
        cardPanel.add(txtName, gbc);

        // Password field
        lbPass = new JLabel("Password");
        lbPass.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbPass.setForeground(Color.WHITE);
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.insets = new Insets(10, 0, 5, 0);
        cardPanel.add(lbPass, gbc);

        txtPass = new ModernPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPass.setPreferredSize(new Dimension(320, 50));
        gbc.gridy = 7;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 30, 0);
        cardPanel.add(txtPass, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        
        btnRegister = new ModernButton("Create Account", new Color(16, 185, 129), new Color(5, 150, 105), "✨");
        btnRegister.setPreferredSize(new Dimension(180, 50));
        btnRegister.addActionListener(this);
        
        btnBack = new ModernButton("Back to Main", new Color(107, 114, 128), new Color(75, 85, 99), "⬅️");
        btnBack.setPreferredSize(new Dimension(150, 50));
        btnBack.addActionListener(this);
        
        buttonPanel.add(btnRegister);
        buttonPanel.add(btnBack);
        
        gbc.gridy = 8;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.insets = new Insets(15, 0, 0, 0);
        cardPanel.add(buttonPanel, gbc);

        // Add validation listeners
        txtNo.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent ke) {
                char c = ke.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    ke.consume();
                }
            }
        });

        txtName.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent ke) {
                char c = ke.getKeyChar();
                if (Character.isDigit(c)) {
                    ke.consume();
                }
            }
        });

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

        if (obj == btnRegister) {
            if (txtNo.getText().trim().equals("")) {
                showModernMessage("Please provide a unique user ID", "Empty Field", JOptionPane.WARNING_MESSAGE);
                txtNo.requestFocus();
            } else if (txtName.getText().trim().equals("")) {
                showModernMessage("Please provide a username", "Empty Field", JOptionPane.WARNING_MESSAGE);
                txtName.requestFocus();
            } else if (txtPass.getPassword().length == 0) {
                showModernMessage("Please provide a secure password", "Empty Field", JOptionPane.WARNING_MESSAGE);
                txtPass.requestFocus();
            } else if (txtPass.getPassword().length < 4) {
                showModernMessage("Password must be at least 4 characters long", "Weak Password", JOptionPane.WARNING_MESSAGE);
                txtPass.requestFocus();
            } else {
                String userNo = txtNo.getText().trim();
                String username = txtName.getText().trim();
                String password = new String(txtPass.getPassword());

                // Register user in the database
                if (DatabaseHandler.registerUser(userNo, username, password)) {
                    showModernMessage("🎉 Account created successfully!\n\nYou can now sign in with:\nUsername: " + username, 
                            "Registration Successful", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Clear fields and show login page
                    txtClear();
                    AppManager.getInstance().showLoginPage();
                } else {
                    showModernMessage("❌ Username or user ID already exists.\nPlease choose different credentials.", 
                            "Registration Failed", JOptionPane.ERROR_MESSAGE);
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
        txtNo.setText("");
        txtName.setText("");
        txtPass.setText("");
        txtNo.requestFocus();
    }
}
