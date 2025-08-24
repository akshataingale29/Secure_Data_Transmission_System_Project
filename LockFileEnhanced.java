import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.SecretKeySpec;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LockFileEnhanced implements ActionListener {

    private JPanel jpInfo, cardPanel;
    private JLabel lbSource, lbDest, lbPass, lbTitle, lbSubtitle;
    private ModernTextField txtSource, txtDest;
    private ModernPasswordField txtPass;
    private ModernButton btnBrowseSource, btnBrowseDest, btnLock, btnBack, btnUnlock;

    public LockFileEnhanced() {
        // Main background panel with gradient
        jpInfo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create dynamic gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(245, 101, 101), 
                    getWidth(), getHeight(), new Color(220, 38, 38)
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
        jpInfo.setLayout(new BorderLayout());

        // Top panel for user info and navigation
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setLayout(new BorderLayout());
        topPanel.setBorder(new EmptyBorder(20, 20, 0, 20));
        
        // User info label
        JLabel userLabel = new JLabel("User: " + (AppManager.getInstance().getCurrentUser() != null ? 
            AppManager.getInstance().getCurrentUser() : "Guest"));
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        userLabel.setForeground(Color.WHITE);
        
        // Navigation buttons
        JPanel navPanel = new JPanel();
        navPanel.setOpaque(false);
        navPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        
        btnUnlock = new ModernButton("Unlock", new Color(34, 197, 94), new Color(22, 163, 74), null);
        btnUnlock.setPreferredSize(new Dimension(120, 40));
        btnUnlock.addActionListener(this);
        
        btnBack = new ModernButton("Back", new Color(156, 163, 175), new Color(107, 114, 128), null);
        btnBack.setPreferredSize(new Dimension(100, 40));
        btnBack.addActionListener(this);
        
        navPanel.add(btnUnlock);
        navPanel.add(btnBack);
        
        topPanel.add(userLabel, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);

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
        cardPanel.setBorder(new EmptyBorder(60, 80, 60, 80));

        // Add responsive sizing
        jpInfo.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int width = jpInfo.getWidth();
                
                // Calculate responsive widths
                int cardWidth = Math.min(800, width - 40);  // Max width of 800px
                int textFieldWidth = cardWidth - 200;  // Leave space for buttons
                
                // Update component sizes
                cardPanel.setPreferredSize(new Dimension(cardWidth, -1));
                txtSource.setPreferredSize(new Dimension(textFieldWidth, 50));
                txtDest.setPreferredSize(new Dimension(textFieldWidth, 50));
                txtPass.setPreferredSize(new Dimension(textFieldWidth, 50));
                
                // Refresh layout
                cardPanel.revalidate();
                cardPanel.repaint();
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Enhanced title
        lbTitle = new JLabel("Secure File Encryption") {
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
        lbSubtitle = new JLabel("Protect your files with advanced encryption");
        lbSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbSubtitle.setForeground(new Color(200, 200, 200));
        lbSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        cardPanel.add(lbSubtitle, gbc);

        // Form fields
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Source file section
        lbSource = new JLabel("Select File to Encrypt");
        lbSource.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbSource.setForeground(Color.WHITE);
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        cardPanel.add(lbSource, gbc);

        JPanel sourcePanel = new JPanel();
        sourcePanel.setOpaque(false);
        sourcePanel.setLayout(new BorderLayout(10, 0));
        
        txtSource = new ModernTextField();
        txtSource.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSource.setMinimumSize(new Dimension(200, 50));
        txtSource.setPreferredSize(new Dimension(380, 50));
        
        btnBrowseSource = new ModernButton("Browse", new Color(59, 130, 246), new Color(37, 99, 235), null);
        btnBrowseSource.setPreferredSize(new Dimension(100, 50));
        btnBrowseSource.addActionListener(this);
        
        sourcePanel.add(txtSource, BorderLayout.CENTER);
        sourcePanel.add(btnBrowseSource, BorderLayout.EAST);
        
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 15, 0);
        cardPanel.add(sourcePanel, gbc);

        // Destination section
        lbDest = new JLabel("Choose Destination Folder");
        lbDest.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbDest.setForeground(Color.WHITE);
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        cardPanel.add(lbDest, gbc);

        JPanel destPanel = new JPanel();
        destPanel.setOpaque(false);
        destPanel.setLayout(new BorderLayout(10, 0));
        
        txtDest = new ModernTextField();
        txtDest.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtDest.setMinimumSize(new Dimension(200, 50));
        txtDest.setPreferredSize(new Dimension(380, 50));
        
        btnBrowseDest = new ModernButton("Browse", new Color(59, 130, 246), new Color(37, 99, 235), null);
        btnBrowseDest.setPreferredSize(new Dimension(100, 50));
        btnBrowseDest.addActionListener(this);
        
        destPanel.add(txtDest, BorderLayout.CENTER);
        destPanel.add(btnBrowseDest, BorderLayout.EAST);
        
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 15, 0);
        cardPanel.add(destPanel, gbc);

        // Password field
        lbPass = new JLabel("Set Encryption Password");
        lbPass.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbPass.setForeground(Color.WHITE);
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        cardPanel.add(lbPass, gbc);

        txtPass = new ModernPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPass.setMinimumSize(new Dimension(200, 50));
        txtPass.setPreferredSize(new Dimension(490, 50));
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 25, 0);
        cardPanel.add(txtPass, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        
        btnLock = new ModernButton("Encrypt File", new Color(245, 101, 101), new Color(220, 38, 38), null);
        btnLock.setPreferredSize(new Dimension(200, 55));
        btnLock.addActionListener(this);
        
        buttonPanel.add(btnLock);
        
        gbc.gridy = 8;
        gbc.insets = new Insets(20, 0, 0, 0);
        cardPanel.add(buttonPanel, gbc);

        // Add components to main panel
        jpInfo.add(topPanel, BorderLayout.NORTH);
        jpInfo.add(cardPanel, BorderLayout.CENTER);
    }
    
    public JPanel getPanel() {
        return jpInfo;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        Object obj = ae.getSource();

        if (obj == btnBrowseSource) {
            JFileChooser fc = new JFileChooser();
            fc.setFileSelectionMode(JFileChooser.FILES_ONLY);
            fc.setDialogTitle("Select File to Encrypt");
            int result = fc.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fc.getSelectedFile();
                txtSource.setText(file.getAbsolutePath());
            }
        } else if (obj == btnBrowseDest) {
            JFileChooser fc = new JFileChooser();
            fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            fc.setDialogTitle("Select Destination Folder");
            int result = fc.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fc.getSelectedFile();
                txtDest.setText(file.getAbsolutePath());
            }
        } else if (obj == btnLock) {
            String sourceFilePath = txtSource.getText();
            String destinationFolderPath = txtDest.getText();
            char[] password = txtPass.getPassword();

            if (sourceFilePath.isEmpty()) {
                showModernMessage("Please select a file to encrypt", "Missing Source File", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (destinationFolderPath.isEmpty()) {
                showModernMessage("Please select a destination folder", "Missing Destination", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (password.length == 0) {
                showModernMessage("Please enter a strong password for encryption", "Missing Password", JOptionPane.WARNING_MESSAGE);
                txtPass.requestFocus();
                return;
            }

            File sourceFile = new File(sourceFilePath);
            if (!sourceFile.exists()) {
                showModernMessage("The selected file does not exist", "File Not Found", JOptionPane.ERROR_MESSAGE);
                return;
            }

            File destinationFile = new File(destinationFolderPath, sourceFile.getName() + ".locked");

            try {
                encryptFile(sourceFile, destinationFile, password);
                showModernMessage("🎉 File encrypted successfully!\n\n📁 Encrypted file: " + destinationFile.getName() + 
                    "\n📍 Location: " + destinationFile.getParent(), 
                    "Encryption Complete", JOptionPane.INFORMATION_MESSAGE);
                txtClear();
            } catch (Exception e) {
                showModernMessage("❌ Encryption failed: " + e.getMessage(), "Encryption Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        } else if (obj == btnBack) {
            AppManager.getInstance().showMainPage();
        } else if (obj == btnUnlock) {
            AppManager.getInstance().showUnlockFilePage();
        }
    }

    private void encryptFile(File sourceFile, File destinationFile, char[] password) throws Exception {
        Key key = generateKey(password);
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        try (InputStream fis = new FileInputStream(sourceFile);
             OutputStream cos = new CipherOutputStream(new FileOutputStream(destinationFile), cipher)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                cos.write(buffer, 0, bytesRead);
            }
        }
    }

    private Key generateKey(char[] password) {
        String keyString = new String(password);
        byte[] keyBytes = keyString.getBytes();
        byte[] aesKey = new byte[16];
        System.arraycopy(keyBytes, 0, aesKey, 0, Math.min(keyBytes.length, aesKey.length));
        return new SecretKeySpec(aesKey, "AES");
    }
    
    private void showModernMessage(String message, String title, int messageType) {
        UIManager.put("OptionPane.background", new Color(45, 52, 54));
        UIManager.put("Panel.background", new Color(45, 52, 54));
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
        JOptionPane.showMessageDialog(null, message, title, messageType);
    }

    void txtClear() {
        txtSource.setText("");
        txtDest.setText("");
        txtPass.setText("");
    }
}
