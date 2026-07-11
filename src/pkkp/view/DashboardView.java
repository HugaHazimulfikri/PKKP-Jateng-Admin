package pkkp.view;

import com.formdev.flatlaf.util.UIScale;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import pkkp.config.DBConnection;

public class DashboardView extends JInternalFrame {
    private JPanel card1;
    private JPanel card2;
    private JPanel card3;
    private JPanel card4;
    private JPanel chartContainer;
    private JPanel activityContainer;

    // School UI Card Colors (matching the reference image)
    private static final Color CARD1_START = new Color(34, 197, 94);    // Green
    private static final Color CARD1_END = new Color(21, 128, 61);
    private static final Color CARD2_START = new Color(59, 130, 246);   // Blue
    private static final Color CARD2_END = new Color(37, 99, 235);
    private static final Color CARD3_START = new Color(249, 115, 22);   // Orange
    private static final Color CARD3_END = new Color(234, 88, 12);
    private static final Color CARD4_START = new Color(234, 179, 8);    // Yellow/Gold
    private static final Color CARD4_END = new Color(202, 138, 4);

    public DashboardView() {
        initComponents();
        loadStatistics();
    }

    private void initComponents() {
        setTitle("Dashboard Statistik - PKKP Jateng");
        setSize(800, 520);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(18, 18, 18, 18));
        mainPanel.setBackground(new Color(235, 240, 248));
        add(mainPanel);

        // Header Panel with breadcrumb-style
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel lblWelcome = new JLabel("Selamat Datang di Sistem Seleksi PKKP Jawa Tengah");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblWelcome.setForeground(new Color(30, 41, 59));
        headerPanel.add(lblWelcome, BorderLayout.NORTH);

        JLabel lblDesc = new JLabel("Dashboard analitik data pendaftar dan statistik kelulusan real-time.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDesc.setForeground(new Color(100, 116, 139));
        headerPanel.add(lblDesc, BorderLayout.SOUTH);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // ================================================
        // STATS CARDS PANEL — School UI Style (4 cards)
        // ================================================
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setPreferredSize(new Dimension(UIScale.scale(750), UIScale.scale(100)));

        // Card 1: Total Pendaftar (Green)
        card1 = createStatCard("Total Pendaftar", "0", CARD1_START, CARD1_END, "\uD83D\uDC65", 100); // 👥
        statsPanel.add(card1);

        // Card 2: Lolos Administrasi (Blue)
        card2 = createStatCard("Lolos Administrasi", "0", CARD2_START, CARD2_END, "\uD83D\uDCB0", 0); // 💰
        statsPanel.add(card2);

        // Card 3: Lolos Seleksi Akhir (Orange)
        card3 = createStatCard("Lolos Akhir", "0", CARD3_START, CARD3_END, "\uD83D\uDCCA", 0); // 📊
        statsPanel.add(card3);

        // Card 4: Kabupaten Terjangkau (Yellow/Gold)
        card4 = createStatCard("Kabupaten Jangkau", "0", CARD4_START, CARD4_END, "\uD83D\uDC8E", 0); // 💎
        statsPanel.add(card4);

        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setOpaque(false);
        centerPanel.add(statsPanel, BorderLayout.NORTH);

        // ================================================
        // LOWER PANELS — Data Table + Notice Board
        // ================================================
        JPanel lowerPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        lowerPanel.setOpaque(false);

        Color cardBg = UIManager.getColor("TextArea.background");
        Color borderColor = UIManager.getColor("Component.borderColor");
        if (borderColor == null) borderColor = new Color(226, 232, 240);

        // LEFT: Data Peserta Table (styled like "Data Student" in reference)
        JPanel tableCard = new JPanel(new BorderLayout(10, 10));
        tableCard.setBackground(cardBg != null ? cardBg : Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTableTitle = new JLabel("Data Peserta Terbaru");
        lblTableTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTableTitle.setForeground(UIManager.getColor("Label.foreground"));
        tableCard.add(lblTableTitle, BorderLayout.NORTH);

        chartContainer = new JPanel(new BorderLayout());
        chartContainer.setOpaque(false);
        tableCard.add(chartContainer, BorderLayout.CENTER);
        lowerPanel.add(tableCard);

        // RIGHT: Notice Board (like reference image)
        JPanel noticeCard = new JPanel(new BorderLayout(10, 10));
        noticeCard.setBackground(cardBg != null ? cardBg : Color.WHITE);
        noticeCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblNoticeTitle = new JLabel("Sebaran Peserta per Kabupaten / Kota");
        lblNoticeTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblNoticeTitle.setForeground(UIManager.getColor("Label.foreground"));
        noticeCard.add(lblNoticeTitle, BorderLayout.NORTH);

        activityContainer = new JPanel(new BorderLayout());
        activityContainer.setOpaque(false);
        noticeCard.add(activityContainer, BorderLayout.CENTER);
        lowerPanel.add(noticeCard);

        centerPanel.add(lowerPanel, BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * Creates a premium gradient stat card matching School UI style.
     * Features: rounded gradient bg, large value, emoji icon, progress bar.
     */
    private JPanel createStatCard(String title, String defaultValue, Color colorStart, Color colorEnd, String emoji, int progressPercent) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Rounded gradient background
                GradientPaint grad = new GradientPaint(0, 0, colorStart, getWidth(), getHeight(), colorEnd);
                g2d.setPaint(grad);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);

                // Draw emoji icon (large, semi-transparent, top right)
                g2d.setColor(new Color(255, 255, 255, 45));
                g2d.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
                String icon = (String) getClientProperty("emoji");
                if (icon != null) {
                    g2d.drawString(icon, getWidth() - 52, 48);
                }

                // Progress bar at the bottom
                int barX = 15;
                int barY = getHeight() - 16;
                int barW = getWidth() - 30;
                int barH = 4;

                // Track (transparent white)
                g2d.setColor(new Color(255, 255, 255, 60));
                g2d.fillRoundRect(barX, barY, barW, barH, 3, 3);

                // Progress fill (solid white)
                int percent = (Integer) getClientProperty("progressPercent");
                int progressW = (barW * Math.min(100, Math.max(0, percent))) / 100;
                if (progressW > 0) {
                    g2d.setColor(Color.WHITE);
                    g2d.fillRoundRect(barX, barY, progressW, barH, 3, 3);
                }

                g2d.dispose();
            }
        };
        card.setLayout(null);
        card.setOpaque(false);

        // Card Title
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblTitle.setForeground(new Color(255, 255, 255, 200));
        lblTitle.setBounds(UIScale.scale(15), UIScale.scale(10), UIScale.scale(140), UIScale.scale(15));
        card.add(lblTitle);

        // Card Value (large number)
        JLabel lblVal = new JLabel(defaultValue);
        lblVal.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblVal.setForeground(Color.WHITE);
        lblVal.setBounds(UIScale.scale(15), UIScale.scale(28), UIScale.scale(140), UIScale.scale(32));
        card.add(lblVal);

        // Percentage label
        JLabel lblPerc = new JLabel(progressPercent + "%");
        lblPerc.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblPerc.setForeground(new Color(255, 255, 255, 200));
        lblPerc.setBounds(UIScale.scale(15), UIScale.scale(62), UIScale.scale(100), UIScale.scale(15));
        card.add(lblPerc);

        card.putClientProperty("valueLabel", lblVal);
        card.putClientProperty("percentLabel", lblPerc);
        card.putClientProperty("progressPercent", progressPercent);
        card.putClientProperty("emoji", emoji);
        return card;
    }

    private void updateStatCard(JPanel card, String value, int progressPercent) {
        JLabel valLbl = (JLabel) card.getClientProperty("valueLabel");
        if (valLbl != null) {
            valLbl.setText(value);
        }
        JLabel percLbl = (JLabel) card.getClientProperty("percentLabel");
        if (percLbl != null) {
            percLbl.setText(progressPercent + "%");
        }
        card.putClientProperty("progressPercent", progressPercent);
        card.repaint();
    }

    private void loadStatistics() {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        try {
            Statement st = conn.createStatement();

            // 1. Get statistics from database
            int total = 0;
            ResultSet rsTotal = st.executeQuery("SELECT COUNT(*) FROM peserta");
            if (rsTotal.next()) {
                total = rsTotal.getInt(1);
            }
            updateStatCard(card1, String.valueOf(total), 100);

            int lolosAdm = 0;
            ResultSet rsLolosAdm = st.executeQuery("SELECT COUNT(*) FROM peserta WHERE status_seleksi = 'Lolos Administrasi' OR status_seleksi = 'Lolos Seleksi Akhir' OR status_seleksi = 'Tidak Lolos Seleksi Akhir'");
            if (rsLolosAdm.next()) {
                lolosAdm = rsLolosAdm.getInt(1);
            }
            int percentAdm = total > 0 ? (lolosAdm * 100) / total : 0;
            updateStatCard(card2, String.valueOf(lolosAdm), percentAdm);

            int lolosAkhir = 0;
            ResultSet rsLolosAkhir = st.executeQuery("SELECT COUNT(*) FROM peserta WHERE status_seleksi = 'Lolos Seleksi Akhir'");
            if (rsLolosAkhir.next()) {
                lolosAkhir = rsLolosAkhir.getInt(1);
            }
            int percentAkhir = total > 0 ? (lolosAkhir * 100) / total : 0;
            updateStatCard(card3, String.valueOf(lolosAkhir), percentAkhir);

            int kabCount = 0;
            ResultSet rsKab = st.executeQuery("SELECT COUNT(DISTINCT id_kabupaten) FROM peserta");
            if (rsKab.next()) {
                kabCount = rsKab.getInt(1);
            }
            int percentKab = (kabCount * 100) / 35; // Jawa Tengah has 35 districts/cities
            updateStatCard(card4, kabCount + " / 35", percentKab);

            // 2. Load Chart Data (Sebaran Wilayah) — Now in right panel
            List<String> regencies = new ArrayList<>();
            List<Integer> counts = new ArrayList<>();

            ResultSet rsChart = st.executeQuery(
                "SELECT kb.nama_kabupaten, COUNT(*) as jml " +
                "FROM peserta p JOIN kabupaten_kota kb ON p.id_kabupaten = kb.id " +
                "GROUP BY kb.nama_kabupaten LIMIT 6"
            );
            while (rsChart.next()) {
                regencies.add(rsChart.getString("nama_kabupaten"));
                counts.add(rsChart.getInt("jml"));
            }

            String[] labels = regencies.toArray(new String[0]);
            int[] values = counts.stream().mapToInt(Integer::intValue).toArray();

            activityContainer.removeAll();
            activityContainer.add(new CustomBarChart(labels, values), BorderLayout.CENTER);

            // 3. Load Recent Applicants Table — School UI "Data Student" style
            String[] colNames = {"Nama", "Kabupaten", "Pendidikan", "Status"};
            DefaultTableModel tblModel = new DefaultTableModel(null, colNames) {
                @Override
                public boolean isCellEditable(int row, int col) { return false; }
            };

            JTable tblRecent = new JTable(tblModel);
            tblRecent.getTableHeader().setReorderingAllowed(false);
            tblRecent.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            tblRecent.setRowHeight(32);
            tblRecent.setShowGrid(false);
            tblRecent.setIntercellSpacing(new Dimension(0, 0));
            
            Color selBg = UIManager.getColor("Table.selectionBackground");
            Color selFg = UIManager.getColor("Table.selectionForeground");
            tblRecent.setSelectionBackground(selBg != null ? selBg : new Color(219, 234, 254));
            tblRecent.setSelectionForeground(selFg != null ? selFg : new Color(30, 41, 59));

            // Striped rows
            tblRecent.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    Color bg1 = UIManager.getColor("Table.background");
                    Color bg2 = UIManager.getColor("Panel.background");
                    if (bg1 == null) bg1 = Color.WHITE;
                    if (bg2 == null) bg2 = new Color(248, 250, 252);
                    
                    if (!isSelected) {
                        c.setBackground(row % 2 == 0 ? bg1 : bg2);
                    }
                    
                    setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                    setFont(new Font("Segoe UI", Font.PLAIN, 11));
                    
                    Color defText = UIManager.getColor("Table.foreground");
                    if (defText == null) defText = new Color(51, 65, 85);
                    setForeground(defText);

                    // Color-code the Status column dynamically for light/dark readability
                    if (column == 3 && value != null) {
                        String status = value.toString();
                        boolean isDark = com.formdev.flatlaf.FlatLaf.isLafDark();
                        if (status.contains("Lolos Seleksi Akhir")) {
                            setForeground(isDark ? new Color(74, 222, 128) : new Color(21, 128, 61)); // Light green vs Dark green
                        } else if (status.contains("Lolos Administrasi")) {
                            setForeground(isDark ? new Color(96, 165, 250) : new Color(37, 99, 235));  // Light blue vs Dark blue
                        } else if (status.contains("Tidak Lolos")) {
                            setForeground(isDark ? new Color(248, 113, 113) : new Color(220, 38, 38)); // Light red vs Dark red
                        } else if (status.contains("Pending")) {
                            setForeground(isDark ? new Color(251, 191, 36) : new Color(202, 138, 4));  // Light amber vs Dark amber
                        }
                        setFont(new Font("Segoe UI", Font.BOLD, 11));
                    }
                    return c;
                }
            });

            // Style header — dynamic colors based on theme
            JTableHeader header = tblRecent.getTableHeader();
            header.setDefaultRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    Color headerBg = UIManager.getColor("TableHeader.background");
                    Color headerFg = UIManager.getColor("TableHeader.foreground");
                    Color bordCol = UIManager.getColor("Component.borderColor");
                    
                    if (headerBg == null) headerBg = new Color(241, 245, 249);
                    if (headerFg == null) headerFg = new Color(71, 85, 105);
                    if (bordCol == null) bordCol = new Color(226, 232, 240);
                    
                    lbl.setBackground(headerBg);
                    lbl.setForeground(headerFg);
                    lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
                    lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 2, 0, bordCol),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                    ));
                    lbl.setHorizontalAlignment(SwingConstants.LEFT);
                    return lbl;
                }
            });
            header.setPreferredSize(new Dimension(header.getWidth(), 36));

            JScrollPane scrollPane = new JScrollPane(tblRecent);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());
            scrollPane.getViewport().setBackground(Color.WHITE);
            chartContainer.removeAll();
            chartContainer.add(scrollPane, BorderLayout.CENTER);

            ResultSet rsRecent = st.executeQuery(
                "SELECT p.nama, kb.nama_kabupaten, p.pendidikan_terakhir, p.status_seleksi " +
                "FROM peserta p JOIN kabupaten_kota kb ON p.id_kabupaten = kb.id " +
                "ORDER BY p.id DESC LIMIT 8"
            );
            while (rsRecent.next()) {
                tblModel.addRow(new Object[]{
                    rsRecent.getString("nama"),
                    rsRecent.getString("nama_kabupaten"),
                    rsRecent.getString("pendidikan_terakhir"),
                    rsRecent.getString("status_seleksi")
                });
            }

            // Refresh UI
            revalidate();
            repaint();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Inner class for rendering the custom bar chart
    private static class CustomBarChart extends JPanel {
        private final String[] labels;
        private final int[] values;

        public CustomBarChart(String[] labels, int[] values) {
            this.labels = labels;
            this.values = values;
            setBackground(UIManager.getColor("TextArea.background"));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            Color bgCol = UIManager.getColor("TextArea.background");
            if (bgCol != null) {
                setBackground(bgCol);
            }
            
            Color labelColor = UIManager.getColor("Label.foreground");
            Color mutedTextColor = UIManager.getColor("Label.disabledForeground");
            if (labelColor == null) labelColor = new Color(30, 41, 59);
            if (mutedTextColor == null) mutedTextColor = new Color(148, 163, 184);

            if (values == null || values.length == 0) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                g2d.setColor(mutedTextColor);
                g2d.drawString("Belum ada data sebaran wilayah.", getWidth() / 2 - 90, getHeight() / 2);
                return;
            }

            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int paddingBottom = 35;
            int paddingTop = 20;
            int paddingLeft = 25;
            int paddingRight = 10;

            int chartWidth = width - paddingLeft - paddingRight;
            int chartHeight = height - paddingTop - paddingBottom;

            // Find Max Value
            int maxVal = 0;
            for (int v : values) {
                if (v > maxVal) maxVal = v;
            }
            if (maxVal == 0) maxVal = 1;

            // Round maxVal up to even increments
            maxVal = ((maxVal + 2) / 2) * 2;

            int numBars = values.length;
            int totalSpacing = 12 * (numBars + 1);
            int barWidth = (chartWidth - totalSpacing) / numBars;
            if (barWidth < 5) barWidth = 5;

            // Draw Y-Axis Guideline grid (3 horizontal lines)
            Color gridColor = UIManager.getColor("Separator.foreground");
            if (gridColor == null) gridColor = new Color(241, 245, 249);
            g2d.setColor(gridColor);
            
            for (int k = 0; k <= 3; k++) {
                int lineY = paddingTop + (chartHeight * k) / 3;
                g2d.drawLine(paddingLeft, lineY, width - paddingRight, lineY);

                // Draw Y labels next to line
                g2d.setColor(mutedTextColor);
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 8));
                int valLabel = maxVal - (maxVal * k) / 3;
                g2d.drawString(String.valueOf(valLabel), 5, lineY + 3);
                g2d.setColor(gridColor);
            }

            // Draw Axis lines
            Color borderCol = UIManager.getColor("Component.borderColor");
            if (borderCol == null) borderCol = new Color(226, 232, 240);
            g2d.setColor(borderCol);
            g2d.drawLine(paddingLeft, height - paddingBottom, width - paddingRight, height - paddingBottom); // X-axis

            // Draw Bars with gradient
            Color[] barColors = {
                new Color(59, 130, 246),   // Blue
                new Color(34, 197, 94),    // Green
                new Color(249, 115, 22),   // Orange
                new Color(168, 85, 247),   // Purple
                new Color(236, 72, 153),   // Pink
                new Color(234, 179, 8)     // Yellow
            };

            for (int i = 0; i < numBars; i++) {
                int val = values[i];
                int barHeight = (int) (((double) val / maxVal) * chartHeight);
                int x = paddingLeft + 12 + i * (barWidth + 12);
                int y = height - paddingBottom - barHeight;

                // Gradient bar fill using color palette
                Color barColor = barColors[i % barColors.length];
                Color barDark = barColor.darker();
                GradientPaint barGrad = new GradientPaint(x, y, barColor, x, y + barHeight, barDark);
                g2d.setPaint(barGrad);
                g2d.fillRoundRect(x, y, barWidth, barHeight, 6, 6);

                // Clean the bottom round so it sits flat on the line
                g2d.fillRect(x, y + Math.max(0, barHeight - 6), barWidth, Math.min(6, barHeight));

                // Draw values above bar
                g2d.setColor(labelColor);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 10));
                String valStr = String.valueOf(val);
                int valWidth = g2d.getFontMetrics().stringWidth(valStr);
                g2d.drawString(valStr, x + (barWidth - valWidth) / 2, y - 5);

                // Draw X Label
                g2d.setColor(mutedTextColor);
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 9));
                String lbl = labels[i];
                if (lbl.length() > 10) lbl = lbl.substring(0, 8) + "..";
                int lblWidth = g2d.getFontMetrics().stringWidth(lbl);
                g2d.drawString(lbl, x + (barWidth - lblWidth) / 2, height - paddingBottom + 15);
            }
        }
    }
}





