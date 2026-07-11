package pkkp.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import pkkp.config.DBConnection;
import com.formdev.flatlaf.util.UIScale;

public class LoginView extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    // School UI Matching Color Palette
    private static final Color LEFT_PANEL_BG = new Color(20, 28, 42);      // Dark slate/navy
    private static final Color RIGHT_PANEL_BG = new Color(30, 58, 95);     // Navy blue (matches sidebar bottom)
    private static final Color BUTTON_BG = new Color(59, 130, 246);        // Bright active blue
    private static final Color TEXT_MUTED = new Color(162, 175, 195);       // Light gray-blue
    private static final Color LINK_COLOR = new Color(191, 219, 254);       // Soft light blue

    public LoginView() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Login - Aplikasi PKKP Jateng");
        setSize(UIScale.scale(750), UIScale.scale(450));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true); // Undecorated for KeepToo premium look
        setLayout(null);

        // ==========================================
        // LEFT PANEL: Dark tech welcome area
        // ==========================================
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw dark modern background
                g2d.setColor(LEFT_PANEL_BG);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Draw abstract tech circuit graphic (glowing blue)
                g2d.setColor(new Color(59, 130, 246, 50)); // Transparent blue
                g2d.drawOval(UIScale.scale(40), UIScale.scale(100), UIScale.scale(160), UIScale.scale(160));
                g2d.drawOval(UIScale.scale(80), UIScale.scale(140), UIScale.scale(80), UIScale.scale(80));
                g2d.drawLine(UIScale.scale(120), UIScale.scale(20), UIScale.scale(120), UIScale.scale(100));
                g2d.drawLine(UIScale.scale(120), UIScale.scale(260), UIScale.scale(120), UIScale.scale(430));
                g2d.drawLine(UIScale.scale(20), UIScale.scale(180), UIScale.scale(40), UIScale.scale(180));
                g2d.drawLine(UIScale.scale(200), UIScale.scale(180), UIScale.scale(330), UIScale.scale(180));
                
                // Dots at junctions
                g2d.fillOval(UIScale.scale(117), UIScale.scale(97), UIScale.scale(6), UIScale.scale(6));
                g2d.fillOval(UIScale.scale(117), UIScale.scale(257), UIScale.scale(6), UIScale.scale(6));
                g2d.fillOval(UIScale.scale(37), UIScale.scale(177), UIScale.scale(6), UIScale.scale(6));
                g2d.fillOval(UIScale.scale(197), UIScale.scale(177), UIScale.scale(6), UIScale.scale(6));
                
                g2d.dispose();
            }
        };
        leftPanel.setBounds(0, 0, UIScale.scale(350), UIScale.scale(450));
        leftPanel.setLayout(null);
        add(leftPanel);

        JLabel lblWelcome = new JLabel("Welcome to PKKP");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setBounds(UIScale.scale(30), UIScale.scale(150), UIScale.scale(290), UIScale.scale(35));
        leftPanel.add(lblWelcome);

        JLabel lblDesc = new JLabel("<html>Sistem Seleksi Administrasi & Penilaian Ujian<br>Provinsi Jawa Tengah</html>");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDesc.setForeground(TEXT_MUTED);
        lblDesc.setBounds(UIScale.scale(30), UIScale.scale(195), UIScale.scale(290), UIScale.scale(40));
        leftPanel.add(lblDesc);

        JButton btnSignUp = new JButton("Daftar Akun");
        btnSignUp.setBounds(UIScale.scale(30), UIScale.scale(265), UIScale.scale(120), UIScale.scale(32));
        btnSignUp.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSignUp.setBackground(BUTTON_BG); // Changed from red coral to matched active blue
        btnSignUp.setForeground(Color.WHITE);
        btnSignUp.setFocusPainted(false);
        btnSignUp.putClientProperty("JButton.buttonType", "roundRect");
        btnSignUp.addActionListener(e -> JOptionPane.showMessageDialog(this, 
                "Pendaftaran akun baru wajib melalui Administrator Sistem.\nSilakan hubungi admin IT BKD Provinsi Jawa Tengah.", 
                "Informasi", JOptionPane.INFORMATION_MESSAGE));
        leftPanel.add(btnSignUp);

        // ==========================================
        // RIGHT PANEL: Clean Blue Sign In
        // ==========================================
        JPanel rightPanel = new JPanel();
        rightPanel.setBounds(UIScale.scale(350), 0, UIScale.scale(400), UIScale.scale(450));
        rightPanel.setBackground(RIGHT_PANEL_BG); // Navy blue matching dashboard sidebar
        rightPanel.setLayout(null);
        add(rightPanel);

        // Close Button in Top Right
        JButton btnClose = new JButton("X");
        btnClose.setBounds(UIScale.scale(360), UIScale.scale(10), UIScale.scale(30), UIScale.scale(30));
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClose.setForeground(Color.WHITE);
        btnClose.setBorderPainted(false);
        btnClose.setContentAreaFilled(false);
        btnClose.setFocusPainted(false);
        btnClose.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnClose.addActionListener(e -> System.exit(0));
        rightPanel.add(btnClose);

        JLabel lblSignIn = new JLabel("Sign In");
        lblSignIn.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblSignIn.setForeground(Color.WHITE);
        lblSignIn.setBounds(UIScale.scale(50), UIScale.scale(80), UIScale.scale(300), UIScale.scale(40));
        rightPanel.add(lblSignIn);

        // Input Fields (Matte border style: bottom line only)
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.setBounds(UIScale.scale(50), UIScale.scale(160), UIScale.scale(300), UIScale.scale(30));
        txtUsername.setBackground(RIGHT_PANEL_BG);
        txtUsername.setForeground(Color.WHITE);
        txtUsername.setCaretColor(Color.WHITE);
        txtUsername.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.WHITE));
        txtUsername.putClientProperty("JTextField.placeholderText", "username");
        rightPanel.add(txtUsername);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBounds(UIScale.scale(50), UIScale.scale(220), UIScale.scale(300), UIScale.scale(30));
        txtPassword.setBackground(RIGHT_PANEL_BG);
        txtPassword.setForeground(Color.WHITE);
        txtPassword.setCaretColor(Color.WHITE);
        txtPassword.setLayout(null); // Allow absolute positioning of eye button inside
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Color.WHITE), // Bottom line
            BorderFactory.createEmptyBorder(0, 5, 0, UIScale.scale(35)) // Margin: 35px right space for eye button
        ));
        txtPassword.putClientProperty("JTextField.placeholderText", "password");
        rightPanel.add(txtPassword);

        // Eye password visibility toggle button (placed INSIDE txtPassword)
        JButton btnToggle = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.setStroke(new java.awt.BasicStroke(1.5f));
                
                int w = getWidth();
                int h = getHeight();
                int eyeW = UIScale.scale(16);
                int eyeH = UIScale.scale(9);
                int eyeX = (w - eyeW) / 2;
                int eyeY = (h - eyeH) / 2;
                
                // Draw eye contour shape
                g2.drawArc(eyeX, eyeY - UIScale.scale(2), eyeW, eyeH + UIScale.scale(4), 30, 120); // upper lid
                g2.drawArc(eyeX, eyeY - UIScale.scale(6), eyeW, eyeH + UIScale.scale(4), 210, 120); // lower lid
                
                // Pupil
                g2.fillOval(eyeX + (eyeW - UIScale.scale(6)) / 2, eyeY + (eyeH - UIScale.scale(6)) / 2, UIScale.scale(6), UIScale.scale(6));
                
                Boolean visible = (Boolean) getClientProperty("visible");
                boolean isPasswordVisible = (visible != null && visible);
                
                // Draw diagonal slash line if password is hidden
                if (!isPasswordVisible) {
                    g2.setColor(new Color(224, 242, 254)); // Soft light blue slash
                    g2.drawLine(eyeX - 1, eyeY + eyeH + 1, eyeX + eyeW + 1, eyeY - 1);
                }
                g2.dispose();
            }
        };
        btnToggle.setBounds(UIScale.scale(268), UIScale.scale(2), UIScale.scale(30), UIScale.scale(26)); // Positioned inside the password field bounds
        btnToggle.setOpaque(false);
        btnToggle.setContentAreaFilled(false);
        btnToggle.setBorderPainted(false);
        btnToggle.setFocusPainted(false);
        btnToggle.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnToggle.putClientProperty("visible", false);
        btnToggle.addActionListener(e -> {
            boolean visible = (boolean) btnToggle.getClientProperty("visible");
            visible = !visible;
            btnToggle.putClientProperty("visible", visible);
            
            if (visible) {
                txtPassword.setEchoChar((char) 0); // Show password
            } else {
                txtPassword.setEchoChar('•'); // Hide password (bullet)
            }
            btnToggle.repaint();
        });
        txtPassword.add(btnToggle);

        btnLogin = new JButton("Sign In");
        btnLogin.setBounds(UIScale.scale(50), UIScale.scale(290), UIScale.scale(300), UIScale.scale(36));
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogin.setBackground(BUTTON_BG); // Changed from bright red-coral to bright active blue
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.putClientProperty("JButton.buttonType", "roundRect");
        btnLogin.addActionListener(this::btnLoginActionPerformed);
        rightPanel.add(btnLogin);

        JButton btnForgot = new JButton("Forgot Password?");
        btnForgot.setBounds(UIScale.scale(50), UIScale.scale(340), UIScale.scale(300), UIScale.scale(25));
        btnForgot.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        btnForgot.setForeground(LINK_COLOR); // Changed from pink to matched soft light blue
        btnForgot.setBorderPainted(false);
        btnForgot.setContentAreaFilled(false);
        btnForgot.setFocusPainted(false);
        btnForgot.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnForgot.addActionListener(e -> JOptionPane.showMessageDialog(this, 
                "Gunakan password bawaan atau hubungi BKD untuk melakukan reset password.", 
                "Reset Password", JOptionPane.INFORMATION_MESSAGE));
        rightPanel.add(btnForgot);
    }

    private void btnLoginActionPerformed(ActionEvent evt) {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Koneksi ke database gagal! Pastikan MySQL server XAMPP sudah aktif.", "Error Koneksi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "SELECT nama, role FROM users WHERE username = ? AND password = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String nama = rs.getString("nama");
                String role = rs.getString("role");

                JOptionPane.showMessageDialog(this, "Selamat datang, " + nama + " (" + role + ")!", "Login Sukses", JOptionPane.INFORMATION_MESSAGE);
                
                // Buka menu utama
                MainMenuView menu = new MainMenuView(nama, role);
                menu.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}





