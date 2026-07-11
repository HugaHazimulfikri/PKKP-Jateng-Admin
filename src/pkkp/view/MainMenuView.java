package pkkp.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import com.formdev.flatlaf.util.UIScale;

public class MainMenuView extends JFrame {
    private final String namaUser;
    private final String roleUser;
    private JDesktopPane desktopPane;
    private boolean isDarkTheme = false;
    private JLabel lblBreadcrumb;
    private java.util.List<JButton> sidebarButtons = new java.util.ArrayList<>();

    // UI Components that need theme toggle updates
    private JPanel topNavbar;
    private JLabel lblProfileName;
    private JLabel lblProfileRole;
    private JLabel lblSeparator;
    private JPanel statusBar;
    private JLabel statusLabel;
    private JLabel infoLabel;
    private JLabel lblThemeToggle;

    // School UI Color Palette
    private static final Color SIDEBAR_TOP = new Color(27, 37, 56);      // #1B2538 Navy dark
    private static final Color SIDEBAR_BOTTOM = new Color(30, 58, 95);   // #1E3A5F Navy blue
    private static final Color SIDEBAR_TEXT = new Color(162, 175, 195);   // Light gray-blue text
    private static final Color SIDEBAR_ACTIVE_BG = new Color(59, 130, 246); // Bright blue
    private static final Color BREADCRUMB_COLOR = new Color(37, 99, 235);  // Blue breadcrumb

    public MainMenuView(String nama, String role) {
        this.namaUser = nama;
        this.roleUser = role;
        initComponents();
    }

    private void initComponents() {
        setTitle("Aplikasi PKKP Provinsi Jawa Tengah");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Fullscreen
        setMinimumSize(new Dimension(1024, 768));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ================================================
        // SIDEBAR — Navy Gradient
        // ================================================
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, SIDEBAR_TOP, 0, getHeight(), SIDEBAR_BOTTOM);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        sidebar.setPreferredSize(new Dimension(UIScale.scale(230), this.getHeight()));
        sidebar.setLayout(null);

        // Sidebar Logo Area — Vector-drawn graduation cap
        JLabel lblLogoIcon = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Color: Bright sky blue
                g2.setColor(new Color(56, 189, 248));
                
                // 1. Draw diamond top of graduation cap
                int[] rx = {UIScale.scale(20), UIScale.scale(36), UIScale.scale(20), UIScale.scale(4)};
                int[] ry = {UIScale.scale(6), UIScale.scale(14), UIScale.scale(22), UIScale.scale(14)};
                g2.fillPolygon(rx, ry, 4);
                
                // 2. Draw cap bottom base
                g2.fillArc(UIScale.scale(10), UIScale.scale(15), UIScale.scale(20), UIScale.scale(10), 180, 180);
                
                // 3. Draw tassel
                g2.setColor(new Color(251, 191, 36)); // Yellow/Amber tassel
                g2.setStroke(new java.awt.BasicStroke(UIScale.scale(1.5f)));
                g2.drawLine(UIScale.scale(20), UIScale.scale(14), UIScale.scale(32), UIScale.scale(18));
                g2.fillRect(UIScale.scale(31), UIScale.scale(18), UIScale.scale(2), UIScale.scale(6));
                
                g2.dispose();
            }
        };
        lblLogoIcon.setBounds(UIScale.scale(20), UIScale.scale(18), UIScale.scale(40), UIScale.scale(35));
        sidebar.add(lblLogoIcon);

        JLabel lblLogo = new JLabel("PKKP Jateng");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setBounds(UIScale.scale(60), UIScale.scale(20), UIScale.scale(160), UIScale.scale(25));
        sidebar.add(lblLogo);

        JLabel lblSubLogo = new JLabel("Sistem Seleksi Administrasi");
        lblSubLogo.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblSubLogo.setForeground(new Color(120, 140, 170));
        lblSubLogo.setBounds(UIScale.scale(60), UIScale.scale(44), UIScale.scale(160), UIScale.scale(16));
        sidebar.add(lblSubLogo);

        // Divider line
        JPanel divider = new JPanel();
        divider.setBackground(new Color(50, 65, 90));
        divider.setBounds(UIScale.scale(20), UIScale.scale(75), UIScale.scale(190), UIScale.scale(1));
        sidebar.add(divider);

        // Section Label — MAIN MENU
        JLabel lblSection = new JLabel("MAIN MENU");
        lblSection.setFont(new Font("Segoe UI", Font.BOLD, 9));
        lblSection.setForeground(new Color(90, 110, 140));
        lblSection.setBounds(UIScale.scale(25), UIScale.scale(85), UIScale.scale(100), UIScale.scale(15));
        sidebar.add(lblSection);

        // ================================================
        // SIDEBAR NAVIGATION BUTTONS
        // ================================================
        int currentY = 108;

        JButton btnDash = createSidebarButton("", "Dashboard", true);
        btnDash.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnDash.addActionListener(e -> {
            showDashboard();
            setActiveButton(btnDash);
        });
        sidebar.add(btnDash);
        currentY += 42;

        JButton btnPeserta = createSidebarButton("", "Kelola Peserta", true);
        btnPeserta.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnPeserta.addActionListener(e -> {
            showPesertaView();
            setActiveButton(btnPeserta);
        });
        sidebar.add(btnPeserta);
        currentY += 42;

        JButton btnWilayah = createSidebarButton("", "Kelola Wilayah", true);
        btnWilayah.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnWilayah.addActionListener(e -> {
            showWilayahView();
            setActiveButton(btnWilayah);
        });
        sidebar.add(btnWilayah);
        currentY += 42;

        JButton btnSeleksi = createSidebarButton("", "Seleksi Admin", true);
        btnSeleksi.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnSeleksi.addActionListener(e -> {
            showSeleksiView();
            setActiveButton(btnSeleksi);
        });
        sidebar.add(btnSeleksi);
        currentY += 42;

        JButton btnPenilaian = createSidebarButton("", "Penilaian Ujian", true);
        btnPenilaian.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnPenilaian.addActionListener(e -> {
            showPenilaianView();
            setActiveButton(btnPenilaian);
        });
        sidebar.add(btnPenilaian);
        currentY += 42;

        JButton btnLaporan = createSidebarButton("", "Lihat Laporan", true);
        btnLaporan.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnLaporan.addActionListener(e -> {
            showLaporanView();
            setActiveButton(btnLaporan);
        });
        sidebar.add(btnLaporan);
        currentY += 42;

        JButton btnBackup = createSidebarButton("", "Backup & Restore", false);
        btnBackup.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnBackup.addActionListener(e -> showBackupView());
        sidebar.add(btnBackup);
        currentY += 42;

        if ("admin".equalsIgnoreCase(roleUser)) {
            JButton btnUser = createSidebarButton("", "Kelola Petugas", true);
            btnUser.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
            btnUser.addActionListener(e -> {
                lblBreadcrumb.setText("  Master Data  /  Kelola Petugas");
                showDockedView(new UserView());
                setActiveButton(btnUser);
            });
            sidebar.add(btnUser);
            currentY += 42;
        }

        // Divider before utility buttons
        JPanel divider2 = new JPanel();
        divider2.setBackground(new Color(50, 65, 90));
        divider2.setBounds(UIScale.scale(20), UIScale.scale(currentY), UIScale.scale(190), UIScale.scale(1));
        sidebar.add(divider2);
        currentY += 12;

        JButton btnLogout = createSidebarButton("", "Logout", false);
        btnLogout.setBounds(UIScale.scale(15), UIScale.scale(currentY), UIScale.scale(200), UIScale.scale(36));
        btnLogout.addActionListener(e -> itemLogoutActionPerformed(null));
        sidebar.add(btnLogout);

        getContentPane().add(sidebar, BorderLayout.WEST);

        // ================================================
        // RIGHT CONTENT CONTAINER
        // ================================================
        JPanel contentContainer = new JPanel(new BorderLayout());

        // TOP NAVBAR
        topNavbar = new JPanel(new BorderLayout());
        topNavbar.setPreferredSize(new Dimension(800, UIScale.scale(60)));
        topNavbar.setBackground(Color.WHITE);
        topNavbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240)));

        // Left side of navbar — Vector painted Hamburger icon + Breadcrumb
        JPanel leftNavbar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 15));
        leftNavbar.setOpaque(false);

        JLabel lblHamburger = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkTheme ? Color.WHITE : new Color(100, 116, 139));
                g2.setStroke(new java.awt.BasicStroke(2.0f));
                int w = 18;
                int h = 10;
                int x = (getWidth() - w) / 2;
                int y = (getHeight() - h) / 2;
                g2.drawLine(x, y, x + w, y);
                g2.drawLine(x, y + 4, x + w, y + 4);
                g2.drawLine(x, y + 8, x + w, y + 8);
                g2.dispose();
            }
        };
        lblHamburger.setPreferredSize(new Dimension(30, 30));
        lblHamburger.setCursor(new Cursor(Cursor.HAND_CURSOR));
        leftNavbar.add(lblHamburger);

        lblBreadcrumb = new JLabel("  Dashboard  /  Statistik Utama");
        lblBreadcrumb.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBreadcrumb.setForeground(BREADCRUMB_COLOR);
        leftNavbar.add(lblBreadcrumb);

        topNavbar.add(leftNavbar, BorderLayout.WEST);

        // Right side of navbar — Theme Toggle + Notification bell + Profile
        JPanel rightNavbarPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 12, 10));
        rightNavbarPanel.setOpaque(false);

        // Dynamic Vector-drawn Theme Toggle (Sun/Moon)
        lblThemeToggle = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int w = getWidth();
                int h = getHeight();
                int size = 16;
                int x = (w - size) / 2;
                int y = (h - size) / 2;
                
                if (isDarkTheme) {
                    // Draw a Sun (light yellow)
                    g2.setColor(new Color(251, 191, 36)); // Amber yellow
                    g2.fillOval(x + 4, y + 4, 8, 8);
                    g2.setStroke(new java.awt.BasicStroke(1.5f));
                    // Sun rays
                    g2.drawLine(x + 8, y, x + 8, y + 2);
                    g2.drawLine(x + 8, y + 14, x + 8, y + 16);
                    g2.drawLine(x, y + 8, x + 2, y + 8);
                    g2.drawLine(x + 14, y + 8, x + 16, y + 8);
                } else {
                    // Draw a Moon (dark slate)
                    g2.setColor(new Color(71, 85, 105));
                    g2.fillOval(x + 2, y + 2, 12, 12);
                    // Crescent mask
                    g2.setColor(Color.WHITE);
                    g2.fillOval(x + 6, y + 1, 10, 10);
                }
                g2.dispose();
            }
        };
        lblThemeToggle.setPreferredSize(new Dimension(30, 30));
        lblThemeToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblThemeToggle.setToolTipText("Ganti Tema");
        lblThemeToggle.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isDarkTheme = !isDarkTheme;
                changeTheme(isDarkTheme);
            }
        });
        rightNavbarPanel.add(lblThemeToggle);

        // Notification bell vector icon with a small red badge
        JLabel lblNotif = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isDarkTheme ? Color.WHITE : new Color(100, 116, 139));
                
                int w = getWidth();
                int h = getHeight();
                int bellWidth = 14;
                int bellHeight = 12;
                int x = (w - bellWidth) / 2;
                int y = (h - bellHeight) / 2 - 1;
                
                // Bell dome
                g2.fillRoundRect(x + 2, y, bellWidth - 4, bellHeight - 2, 4, 4);
                // Bell bottom lip
                g2.fillRect(x, y + bellHeight - 4, bellWidth, 2);
                // Bell clapper
                g2.fillOval(x + 5, y + bellHeight - 2, 4, 3);
                // Bell loop
                g2.setStroke(new java.awt.BasicStroke(1.5f));
                g2.drawArc(x + 5, y - 2, 4, 4, 0, 180);
                
                // Red badge dot
                g2.setColor(new Color(239, 68, 68));
                g2.fillOval(x + bellWidth - 5, y - 1, 6, 6);
                
                g2.dispose();
            }
        };
        lblNotif.setPreferredSize(new Dimension(30, 30));
        lblNotif.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblNotif.setToolTipText("Notifikasi");
        rightNavbarPanel.add(lblNotif);

        // Separator
        lblSeparator = new JLabel("  |  ");
        lblSeparator.setForeground(new Color(200, 210, 220));
        rightNavbarPanel.add(lblSeparator);

        // Profile text
        JPanel profileTextPanel = new JPanel();
        profileTextPanel.setLayout(new BoxLayout(profileTextPanel, BoxLayout.Y_AXIS));
        profileTextPanel.setOpaque(false);

        lblProfileRole = new JLabel("User Name");
        lblProfileRole.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblProfileRole.setForeground(new Color(148, 163, 184));
        lblProfileRole.setAlignmentX(Component.RIGHT_ALIGNMENT);

        lblProfileName = new JLabel(namaUser);
        lblProfileName.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblProfileName.setForeground(new Color(15, 23, 42));
        lblProfileName.setAlignmentX(Component.RIGHT_ALIGNMENT);

        profileTextPanel.add(lblProfileRole);
        profileTextPanel.add(lblProfileName);
        rightNavbarPanel.add(profileTextPanel);

        // Avatar circle
        JPanel avatarCircle = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gp = new GradientPaint(0, 0, new Color(59, 130, 246),
                        getWidth(), getHeight(), new Color(37, 99, 235));
                g2.setPaint(gp);
                g2.fillOval(0, 0, getWidth(), getHeight());

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
                String initials = namaUser.length() >= 2 ? namaUser.substring(0, 2).toUpperCase() : namaUser.toUpperCase();
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(initials)) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(initials, x, y);
                g2.dispose();
            }
        };
        avatarCircle.setPreferredSize(new Dimension(UIScale.scale(40), UIScale.scale(40)));
        avatarCircle.setOpaque(false);
        rightNavbarPanel.add(avatarCircle);

        topNavbar.add(rightNavbarPanel, BorderLayout.EAST);

        contentContainer.add(topNavbar, BorderLayout.NORTH);

        // Desktop Pane
        desktopPane = new JDesktopPane();
        desktopPane.setBackground(new Color(235, 240, 248));
        contentContainer.add(desktopPane, BorderLayout.CENTER);

        getContentPane().add(contentContainer, BorderLayout.CENTER);

        // Status Bar
        statusBar = new JPanel();
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(226, 232, 240)));
        statusBar.setPreferredSize(new Dimension(this.getWidth(), UIScale.scale(28)));
        statusBar.setLayout(new BorderLayout());
        statusBar.setBackground(new Color(248, 250, 252));

        statusLabel = new JLabel("  \u2022  Pengguna aktif: " + namaUser + " (" + roleUser + ")");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        statusLabel.setForeground(new Color(100, 116, 139));
        statusBar.add(statusLabel, BorderLayout.WEST);

        infoLabel = new JLabel("UAS PBO 2026 - Universitas Dian Nuswantoro  ");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        infoLabel.setForeground(new Color(100, 116, 139));
        statusBar.add(infoLabel, BorderLayout.EAST);

        getContentPane().add(statusBar, BorderLayout.SOUTH);

        // Initialize colors based on current theme state
        applyThemeColors();

        // Show Dashboard on startup
        javax.swing.SwingUtilities.invokeLater(() -> {
            showDashboard();
            setActiveButton(btnDash);
        });
    }

    private void itemLogoutActionPerformed(ActionEvent evt) {
        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin keluar?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginView().setVisible(true);
            this.dispose();
        }
    }

    private void showDockedView(javax.swing.JInternalFrame view) {
        desktopPane.removeAll();
        view.setBorder(null);
        if (view.getUI() instanceof javax.swing.plaf.basic.BasicInternalFrameUI) {
            ((javax.swing.plaf.basic.BasicInternalFrameUI) view.getUI()).setNorthPane(null);
        }
        desktopPane.add(view);
        view.setVisible(true);
        try {
            view.setMaximum(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
        desktopPane.revalidate();
        desktopPane.repaint();
    }

    private void showDashboard() {
        lblBreadcrumb.setText("  Dashboard  /  Statistik Utama");
        showDockedView(new DashboardView());
    }

    private void showPesertaView() {
        lblBreadcrumb.setText("  Master Data  /  Kelola Peserta");
        showDockedView(new PesertaView());
    }

    private void showWilayahView() {
        lblBreadcrumb.setText("  Master Data  /  Kelola Wilayah");
        showDockedView(new WilayahView());
    }

    private void showSeleksiView() {
        lblBreadcrumb.setText("  Transaksi  /  Seleksi Administrasi Berkas");
        showDockedView(new SeleksiAdministrasiView());
    }

    private void showPenilaianView() {
        lblBreadcrumb.setText("  Transaksi  /  Input Penilaian Ujian");
        showDockedView(new PenilaianView());
    }

    private void showLaporanView() {
        lblBreadcrumb.setText("  Laporan  /  Rekapitulasi & Hasil Seleksi");
        showDockedView(new LaporanView());
    }

    private void showBackupView() {
        BackupView view = new BackupView();
        desktopPane.add(view);
        Dimension desktopSize = desktopPane.getSize();
        Dimension jInternalFrameSize = view.getSize();
        view.setLocation((desktopSize.width - jInternalFrameSize.width) / 2,
                          (desktopSize.height - jInternalFrameSize.height) / 2);
        view.setVisible(true);
        try {
            view.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }

    private JButton createSidebarButton(String icon, String label, boolean addToTracker) {
        JButton btn = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                boolean isActive = getBackground().equals(SIDEBAR_ACTIVE_BG);
                
                // Draw rounded background
                if (isActive) {
                    g2.setColor(SIDEBAR_ACTIVE_BG);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(40, 55, 80));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                }

                // Set Colors
                Color textColor = isActive ? Color.WHITE : SIDEBAR_TEXT;
                Color iconColor = isActive ? Color.WHITE : new Color(148, 163, 184);
                if (!isActive && getModel().isRollover()) {
                    textColor = Color.WHITE;
                    iconColor = Color.WHITE;
                }

                // --- DRAW VECTOR ICON (Line & Shape Art) ---
                g2.setColor(iconColor);
                g2.setStroke(new java.awt.BasicStroke(1.5f));
                
                int ix = 15;
                int iy = (getHeight() - 16) / 2; // Center icon vertically (size 16x16)
                
                if ("Dashboard".equalsIgnoreCase(label)) {
                    // 3-bar chart
                    g2.fillRect(ix, iy + 8, 3, 8);
                    g2.fillRect(ix + 5, iy + 4, 3, 12);
                    g2.fillRect(ix + 10, iy, 3, 16);
                } else if ("Kelola Peserta".equalsIgnoreCase(label)) {
                    // Two people
                    g2.fillOval(ix, iy + 1, 6, 6);
                    g2.drawArc(ix - 3, iy + 8, 12, 8, 0, 180);
                    
                    g2.fillOval(ix + 8, iy + 3, 5, 5);
                    g2.drawArc(ix + 5, iy + 9, 10, 7, 0, 180);
                } else if ("Kelola Wilayah".equalsIgnoreCase(label)) {
                    // Map/Location pin
                    g2.fillOval(ix + 4, iy + 1, 8, 8);
                    int[] px = {ix + 4, ix + 8, ix + 12};
                    int[] py = {iy + 6, iy + 15, iy + 6};
                    g2.fillPolygon(px, py, 3);
                    g2.setColor(isActive ? SIDEBAR_ACTIVE_BG : new Color(27, 37, 56));
                    g2.fillOval(ix + 7, iy + 4, 2, 2);
                } else if ("Seleksi Admin".equalsIgnoreCase(label)) {
                    // Clipboard
                    g2.drawRoundRect(ix + 1, iy + 2, 12, 13, 3, 3);
                    g2.fillRect(ix + 4, iy, 6, 3);
                    g2.drawLine(ix + 4, iy + 6, ix + 10, iy + 6);
                    g2.drawLine(ix + 4, iy + 10, ix + 8, iy + 10);
                } else if ("Penilaian Ujian".equalsIgnoreCase(label)) {
                    // Pencil / Test
                    g2.drawLine(ix, iy + 12, ix + 12, iy);
                    g2.drawLine(ix + 3, iy + 15, ix + 15, iy + 3);
                    g2.drawLine(ix, iy + 12, ix + 3, iy + 15);
                    g2.drawLine(ix + 12, iy, ix + 15, iy + 3);
                    // Tip
                    int[] tx = {ix, ix + 3, ix};
                    int[] ty = {iy + 12, iy + 15, iy + 16};
                    g2.fillPolygon(tx, ty, 3);
                } else if ("Lihat Laporan".equalsIgnoreCase(label)) {
                    // Document sheet
                    g2.drawRect(ix + 1, iy, 12, 16);
                    g2.drawLine(ix + 4, iy + 4, ix + 10, iy + 4);
                    g2.drawLine(ix + 4, iy + 8, ix + 10, iy + 8);
                    g2.drawLine(ix + 4, iy + 12, ix + 8, iy + 12);
                } else if ("Backup & Restore".equalsIgnoreCase(label)) {
                    // Floppy disk
                    g2.drawRect(ix, iy, 15, 15);
                    g2.fillRect(ix + 3, iy + 9, 9, 6);
                    g2.drawRect(ix + 4, iy, 7, 4);
                } else if ("Kelola Petugas".equalsIgnoreCase(label)) {
                    // Key
                    g2.drawOval(ix, iy + 4, 8, 8);
                    g2.drawLine(ix + 8, iy + 8, ix + 16, iy + 8);
                    g2.drawLine(ix + 12, iy + 8, ix + 12, iy + 12);
                    g2.drawLine(ix + 14, iy + 8, ix + 14, iy + 12);
                } else if ("Logout".equalsIgnoreCase(label)) {
                    // Logout door and arrow
                    g2.drawRect(ix, iy, 9, 16);
                    g2.drawLine(ix + 5, iy + 8, ix + 16, iy + 8);
                    // arrowhead
                    g2.drawLine(ix + 12, iy + 4, ix + 16, iy + 8);
                    g2.drawLine(ix + 12, iy + 12, ix + 16, iy + 8);
                }

                // Restore text color
                g2.setColor(textColor);

                // Draw Label (Standard crisp "Segoe UI")
                g2.setFont(new Font("Segoe UI", isActive ? Font.BOLD : Font.PLAIN, 12));
                FontMetrics fmLabel = g2.getFontMetrics();
                int labelY = (getHeight() - fmLabel.getHeight()) / 2 + fmLabel.getAscent();
                g2.drawString(label, 42, labelY);

                // --- DRAW VECTOR CHEVRON (Right triangle) ---
                if (!"Logout".equalsIgnoreCase(label)) {
                    int triangleWidth = 4;
                    int triangleHeight = 6;
                    int startX = getWidth() - 20;
                    int startY = (getHeight() - triangleHeight) / 2;
                    
                    int[] xPoints = {startX, startX + triangleWidth, startX};
                    int[] yPoints = {startY, startY + (triangleHeight / 2), startY + triangleHeight};
                    
                    g2.setColor(isActive ? new Color(255, 255, 255, 180) : new Color(148, 163, 184, 120));
                    g2.fillPolygon(xPoints, yPoints, 3);
                }

                g2.dispose();
            }
        };
        btn.setPreferredSize(new Dimension(200, 36));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setRolloverEnabled(true);

        if (addToTracker) {
            sidebarButtons.add(btn);
        }
        return btn;
    }

    private void setActiveButton(JButton activeBtn) {
        for (JButton btn : sidebarButtons) {
            if (btn != null) {
                // Reset to default
                btn.setBackground(SIDEBAR_TOP);
            }
        }
        if (activeBtn != null) {
            // Highlight active
            activeBtn.setBackground(SIDEBAR_ACTIVE_BG);
        }
    }

    private void changeTheme(boolean isDark) {
        try {
            if (isDark) {
                javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatDarkLaf());
            } else {
                javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
            }
            com.formdev.flatlaf.FlatLaf.updateUI();

            // Re-apply theme colors to our custom layout components
            applyThemeColors();

            // Fix the look-and-feel change bug: prevent JInternalFrames from showing titlebars again
            for (Component comp : desktopPane.getComponents()) {
                if (comp instanceof javax.swing.JInternalFrame) {
                    javax.swing.JInternalFrame iframe = (javax.swing.JInternalFrame) comp;
                    iframe.setBorder(null);
                    if (iframe.getUI() instanceof javax.swing.plaf.basic.BasicInternalFrameUI) {
                        ((javax.swing.plaf.basic.BasicInternalFrameUI) iframe.getUI()).setNorthPane(null);
                    }
                    iframe.revalidate();
                }
            }
            desktopPane.revalidate();
            desktopPane.repaint();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengganti tema: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Updates topbar, breadcrumb, labels, status bar, and desktop bg dynamically
     * to prevent mismatching colors after FlatLaf theme changes.
     */
    private void applyThemeColors() {
        Color topBg = isDarkTheme ? new Color(30, 41, 59) : Color.WHITE; // Slate-800 or White
        Color textColor = isDarkTheme ? new Color(241, 245, 249) : new Color(15, 23, 42); // slate-100 or slate-900
        Color subTextColor = isDarkTheme ? new Color(148, 163, 184) : new Color(100, 116, 139); // slate-400 or slate-500
        Color borderCol = isDarkTheme ? new Color(51, 65, 85) : new Color(226, 232, 240); // slate-700 or slate-200
        Color deskBg = isDarkTheme ? new Color(15, 23, 42) : new Color(235, 240, 248); // slate-900 or school desk blue-gray

        // Topbar
        topNavbar.setBackground(topBg);
        topNavbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, borderCol));
        lblBreadcrumb.setForeground(isDarkTheme ? new Color(96, 165, 250) : BREADCRUMB_COLOR);
        lblProfileName.setForeground(textColor);
        lblProfileRole.setForeground(subTextColor);
        lblSeparator.setForeground(borderCol);

        // Desktop
        desktopPane.setBackground(deskBg);

        // Statusbar
        statusBar.setBackground(isDarkTheme ? new Color(30, 41, 59) : new Color(248, 250, 252));
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, borderCol));
        statusLabel.setForeground(subTextColor);
        infoLabel.setForeground(subTextColor);

        this.repaint();
    }
}





