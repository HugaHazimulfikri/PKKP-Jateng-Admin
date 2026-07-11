package pkkp.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import pkkp.config.DBConnection;

public class LaporanView extends JInternalFrame {
    // Tab 1: Semua Peserta
    private JTable tblSemua;
    private DefaultTableModel modelSemua;

    // Tab 2: Lolos Administrasi
    private JTable tblLolosAdm;
    private DefaultTableModel modelLolosAdm;

    // Tab 3: Nilai
    private JTable tblNilai;
    private DefaultTableModel modelNilai;

    // Tab 4: Kelulusan (Ranking & Kuota)
    private JTable tblLolosAkhir;
    private DefaultTableModel modelLolosAkhir;
    private JTextField txtKuota;
    private JTextField txtSearch;
    private javax.swing.JCheckBox chkTop10;

    public LaporanView() {
        initComponents();
        loadAllReports();
    }

    private void initComponents() {
        setTitle("Laporan Seleksi PKKP Jawa Tengah");
        setSize(780, 550);
        setClosable(true);
        setIconifiable(true);
        setResizable(true);
        setMaximizable(true);

        // Panel Cari Global di Bagian Atas
        JPanel topPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 5));
        topPanel.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        JLabel lblCari = new JLabel("Cari Peserta (Nama / NIK):");
        lblCari.setFont(new Font("Segoe UI", Font.BOLD, 11));
        topPanel.add(lblCari);
        
        txtSearch = new JTextField(15);
        txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadAllReports(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadAllReports(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { loadAllReports(); }
        });
        topPanel.add(txtSearch);
        
        add(topPanel, java.awt.BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        add(tabbedPane, java.awt.BorderLayout.CENTER);

        // ==========================================
        // TAB 1: SEMUA PESERTA
        // ==========================================
        JPanel panSemua = new JPanel(new BorderLayout(10, 10));
        panSemua.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        panSemua.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        JLabel lblSemua = new JLabel("LAPORAN DATA SEMUA PESERTA TERDAFTAR");
        lblSemua.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panSemua.add(lblSemua, BorderLayout.NORTH);

        modelSemua = new DefaultTableModel(null, new String[]{"ID", "NIK", "Nama", "L/P", "Telepon", "Kabupaten", "Pendidikan", "Status"});
        tblSemua = new JTable(modelSemua);
        tblSemua.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrSemua = new JScrollPane(tblSemua);
        panSemua.add(scrSemua, BorderLayout.CENTER);

        JPanel botSemua = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        botSemua.setOpaque(false);
        JButton btnPrintSemua = new JButton("Cetak / Ekspor Laporan");
        btnPrintSemua.setPreferredSize(new Dimension(200, 30));
        btnPrintSemua.setBackground(new Color(63, 136, 197));
        btnPrintSemua.setForeground(Color.WHITE);
        btnPrintSemua.addActionListener(e -> printSemuaPeserta());
        botSemua.add(btnPrintSemua);
        panSemua.add(botSemua, BorderLayout.SOUTH);

        tabbedPane.addTab("Semua Peserta", panSemua);

        // ==========================================
        // TAB 2: LOLOS ADMINISTRASI
        // ==========================================
        JPanel panLolosAdm = new JPanel(new BorderLayout(10, 10));
        panLolosAdm.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        panLolosAdm.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JLabel lblLolosAdm = new JLabel("LAPORAN PESERTA LOLOS SELEKSI ADMINISTRASI");
        lblLolosAdm.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panLolosAdm.add(lblLolosAdm, BorderLayout.NORTH);

        modelLolosAdm = new DefaultTableModel(null, new String[]{"ID", "NIK", "Nama", "L/P", "Kabupaten", "Pendidikan", "Tgl Seleksi", "Keterangan"});
        tblLolosAdm = new JTable(modelLolosAdm);
        tblLolosAdm.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrLolosAdm = new JScrollPane(tblLolosAdm);
        panLolosAdm.add(scrLolosAdm, BorderLayout.CENTER);

        JPanel botLolosAdm = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        botLolosAdm.setOpaque(false);
        JButton btnPrintLolosAdm = new JButton("Cetak / Ekspor Laporan");
        btnPrintLolosAdm.setPreferredSize(new Dimension(200, 30));
        btnPrintLolosAdm.setBackground(new Color(63, 136, 197));
        btnPrintLolosAdm.setForeground(Color.WHITE);
        btnPrintLolosAdm.addActionListener(e -> printLolosAdmPeserta());
        botLolosAdm.add(btnPrintLolosAdm);
        panLolosAdm.add(botLolosAdm, BorderLayout.SOUTH);

        tabbedPane.addTab("Lolos Administrasi", panLolosAdm);

        // ==========================================
        // TAB 3: LAPORAN NILAI
        // ==========================================
        JPanel panNilai = new JPanel(new BorderLayout(10, 10));
        panNilai.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        panNilai.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel topNilai = new JPanel(new BorderLayout());
        topNilai.setOpaque(false);
        JLabel lblNilai = new JLabel("REKAPITULASI HASIL NILAI UJIAN & WAWANCARA");
        lblNilai.setFont(new Font("Segoe UI", Font.BOLD, 12));
        topNilai.add(lblNilai, BorderLayout.WEST);

        chkTop10 = new javax.swing.JCheckBox("Tampilkan 10 Terbaik");
        chkTop10.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        chkTop10.setFont(new Font("Segoe UI", Font.BOLD, 11));
        chkTop10.addActionListener(e -> loadRekapNilaiReport());
        topNilai.add(chkTop10, BorderLayout.EAST);
        panNilai.add(topNilai, BorderLayout.NORTH);

        modelNilai = new DefaultTableModel(null, new String[]{"ID", "NIK", "Nama", "Pendidikan", "Nilai Ujian", "Nilai Wawancara", "Nilai Akhir"});
        tblNilai = new JTable(modelNilai);
        tblNilai.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrNilai = new JScrollPane(tblNilai);
        panNilai.add(scrNilai, BorderLayout.CENTER);

        JPanel botNilai = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        botNilai.setOpaque(false);
        JButton btnPrintNilai = new JButton("Cetak / Ekspor Laporan");
        btnPrintNilai.setPreferredSize(new Dimension(200, 30));
        btnPrintNilai.setBackground(new Color(63, 136, 197));
        btnPrintNilai.setForeground(Color.WHITE);
        btnPrintNilai.addActionListener(e -> printLaporanNilai());
        botNilai.add(btnPrintNilai);
        panNilai.add(botNilai, BorderLayout.SOUTH);

        tabbedPane.addTab("Rekap Nilai", panNilai);

        // ==========================================
        // TAB 4: KELULUSAN AKHIR (RANKING & KUOTA)
        // ==========================================
        JPanel panLolosAkhir = new JPanel(new BorderLayout(10, 10));
        panLolosAkhir.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        panLolosAkhir.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel headerLolosAkhir = new JPanel(new BorderLayout(5, 5));
        headerLolosAkhir.setOpaque(false);
        JLabel lblLolosAkhir = new JLabel("PENENTUAN KELULUSAN AKHIR (SESUAI KUOTA & RANKING)");
        lblLolosAkhir.setFont(new Font("Segoe UI", Font.BOLD, 12));
        headerLolosAkhir.add(lblLolosAkhir, BorderLayout.NORTH);

        JPanel controlsLolos = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        controlsLolos.setOpaque(false);
        JLabel lblKuota = new JLabel("Kuota Penerimaan (Orang):");
        controlsLolos.add(lblKuota);

        txtKuota = new JTextField("2");
        txtKuota.setPreferredSize(new Dimension(60, 25));
        txtKuota.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
        controlsLolos.add(txtKuota);

        JButton btnProsesKuota = new JButton("Proses Kelulusan");
        btnProsesKuota.setPreferredSize(new Dimension(140, 25));
        btnProsesKuota.setBackground(new Color(244, 211, 94));
        btnProsesKuota.setForeground(Color.BLACK);
        btnProsesKuota.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnProsesKuota.addActionListener(e -> prosesKombinasiKuota());
        controlsLolos.add(btnProsesKuota);
        headerLolosAkhir.add(controlsLolos, BorderLayout.CENTER);
        panLolosAkhir.add(headerLolosAkhir, BorderLayout.NORTH);

        modelLolosAkhir = new DefaultTableModel(null, new String[]{"Ranking", "Nama", "Pendidikan", "Nilai Akhir", "Status Akhir"});
        tblLolosAkhir = new JTable(modelLolosAkhir);
        tblLolosAkhir.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrLolosAkhir = new JScrollPane(tblLolosAkhir);
        panLolosAkhir.add(scrLolosAkhir, BorderLayout.CENTER);

        JPanel botLolosAkhir = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        botLolosAkhir.setOpaque(false);
        JButton btnPrintLolosAkhir = new JButton("Cetak / Ekspor Kelulusan");
        btnPrintLolosAkhir.setPreferredSize(new Dimension(220, 30));
        btnPrintLolosAkhir.setBackground(new Color(63, 136, 197));
        btnPrintLolosAkhir.setForeground(Color.WHITE);
        btnPrintLolosAkhir.addActionListener(e -> printLolosAkhirPeserta());
        botLolosAkhir.add(btnPrintLolosAkhir);
        panLolosAkhir.add(botLolosAkhir, BorderLayout.SOUTH);

        tabbedPane.addTab("Kelulusan Akhir", panLolosAkhir);
    }

    private void loadAllReports() {
        loadSemuaPesertaReport();
        loadLolosAdmReport();
        loadRekapNilaiReport();
        loadKelulusanAkhirReport();
    }

    // Tab 1 Data Loading
    private void loadSemuaPesertaReport() {
        modelSemua.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        String filter = (txtSearch != null) ? txtSearch.getText().trim() : "";
        try {
            String sql = "SELECT p.id, p.nik, p.nama, p.jenis_kelamin, p.telepon, kb.nama_kabupaten, p.pendidikan_terakhir, p.status_seleksi " +
                         "FROM peserta p JOIN kabupaten_kota kb ON p.id_kabupaten = kb.id ";
            if (!filter.isEmpty()) {
                sql += "WHERE p.nama LIKE ? OR p.nik LIKE ? ";
            }
            sql += "ORDER BY p.id ASC";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            if (!filter.isEmpty()) {
                ps.setString(1, "%" + filter + "%");
                ps.setString(2, "%" + filter + "%");
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelSemua.addRow(new Object[]{
                    rs.getInt("id"), rs.getString("nik"), rs.getString("nama"),
                    rs.getString("jenis_kelamin"), rs.getString("telepon"),
                    rs.getString("nama_kabupaten"), rs.getString("pendidikan_terakhir"),
                    rs.getString("status_seleksi")
                });
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    // Tab 2 Data Loading
    private void loadLolosAdmReport() {
        modelLolosAdm.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        String filter = (txtSearch != null) ? txtSearch.getText().trim() : "";
        try {
            String sql = "SELECT p.id, p.nik, p.nama, p.jenis_kelamin, kb.nama_kabupaten, p.pendidikan_terakhir, sa.tanggal_seleksi, sa.keterangan " +
                         "FROM peserta p JOIN kabupaten_kota kb ON p.id_kabupaten = kb.id " +
                         "JOIN seleksi_administrasi sa ON sa.id_peserta = p.id WHERE p.status_seleksi != 'Pending' AND sa.status_berkas = 'Lengkap' ";
            if (!filter.isEmpty()) {
                sql += "AND (p.nama LIKE ? OR p.nik LIKE ?) ";
            }
            sql += "ORDER BY p.id ASC";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            if (!filter.isEmpty()) {
                ps.setString(1, "%" + filter + "%");
                ps.setString(2, "%" + filter + "%");
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelLolosAdm.addRow(new Object[]{
                    rs.getInt("id"), rs.getString("nik"), rs.getString("nama"),
                    rs.getString("jenis_kelamin"), rs.getString("nama_kabupaten"),
                    rs.getString("pendidikan_terakhir"), rs.getString("tanggal_seleksi"),
                    rs.getString("keterangan")
                });
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    // Tab 3 Data Loading
    private void loadRekapNilaiReport() {
        modelNilai.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        String filter = (txtSearch != null) ? txtSearch.getText().trim() : "";
        boolean limit10 = (chkTop10 != null) && chkTop10.isSelected();
        try {
            String sql = "SELECT p.id, p.nik, p.nama, p.pendidikan_terakhir, n.nilai_tertulis, n.nilai_wawancara, n.nilai_akhir " +
                         "FROM peserta p JOIN penilaian n ON n.id_peserta = p.id ";
            if (!filter.isEmpty()) {
                sql += "WHERE p.nama LIKE ? OR p.nik LIKE ? ";
            }
            sql += "ORDER BY n.nilai_akhir DESC";
            if (limit10) {
                sql += " LIMIT 10";
            }
            
            PreparedStatement ps = conn.prepareStatement(sql);
            if (!filter.isEmpty()) {
                ps.setString(1, "%" + filter + "%");
                ps.setString(2, "%" + filter + "%");
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelNilai.addRow(new Object[]{
                    rs.getInt("id"), rs.getString("nik"), rs.getString("nama"),
                    rs.getString("pendidikan_terakhir"), rs.getDouble("nilai_tertulis"),
                    rs.getDouble("nilai_wawancara"), rs.getDouble("nilai_akhir")
                });
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    // Tab 4 Data Loading
    private void loadKelulusanAkhirReport() {
        modelLolosAkhir.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        String filter = (txtSearch != null) ? txtSearch.getText().trim() : "";
        try {
            String sql = "SELECT p.nama, p.pendidikan_terakhir, n.nilai_akhir, p.status_seleksi " +
                         "FROM peserta p JOIN penilaian n ON n.id_peserta = p.id ";
            if (!filter.isEmpty()) {
                sql += "WHERE p.nama LIKE ? OR p.nik LIKE ? ";
            }
            sql += "ORDER BY n.nilai_akhir DESC";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            if (!filter.isEmpty()) {
                ps.setString(1, "%" + filter + "%");
                ps.setString(2, "%" + filter + "%");
            }
            ResultSet rs = ps.executeQuery();
            int rank = 1;
            while (rs.next()) {
                modelLolosAkhir.addRow(new Object[]{
                    rank++,
                    rs.getString("nama"),
                    rs.getString("pendidikan_terakhir"),
                    rs.getDouble("nilai_akhir"),
                    rs.getString("status_seleksi")
                });
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    // Prosedur Penentuan Status Kelulusan Akhir secara dinamis berdasarkan Kuota yang diinputkan
    private void prosesKombinasiKuota() {
        String kuotaStr = txtKuota.getText().trim();
        if (kuotaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kuota penerimaan terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int kuota;
        try {
            kuota = Integer.parseInt(kuotaStr);
            if (kuota <= 0) {
                JOptionPane.showMessageDialog(this, "Kuota harus bernilai positif!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Format kuota tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        try {
            conn.setAutoCommit(false);

            // Ambil semua ID peserta yang memiliki penilaian terdaftar, urutkan berdasarkan nilai akhir tertinggi
            PreparedStatement psList = conn.prepareStatement("SELECT id_peserta FROM penilaian ORDER BY nilai_akhir DESC");
            ResultSet rs = psList.executeQuery();

            int count = 1;
            while (rs.next()) {
                int idPeserta = rs.getInt("id_peserta");
                String statusBaru = (count <= kuota) ? "Lolos Seleksi Akhir" : "Tidak Lolos Seleksi Akhir";
                
                // Update status kelulusan peserta di database
                PreparedStatement psUpdate = conn.prepareStatement("UPDATE peserta SET status_seleksi = ? WHERE id = ?");
                psUpdate.setString(1, statusBaru);
                psUpdate.setInt(2, idPeserta);
                psUpdate.executeUpdate();

                count++;
            }

            conn.commit();
            conn.setAutoCommit(true);

            JOptionPane.showMessageDialog(this, "Proses penentuan kelulusan akhir selesai!\nKuota: " + kuota + " orang.");
            loadAllReports();
        } catch (SQLException e) {
            try {
                conn.rollback();
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                System.err.println(ex.getMessage());
            }
            JOptionPane.showMessageDialog(this, "Gagal memproses kuota kelulusan: " + e.getMessage(), "Error Transaksi", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ==========================================
    // LOGIKA PRINT / EKSPOR LAPORAN MULTI-FORMAT
    // ==========================================
    private void printSemuaPeserta() {
        String[] headers = {"ID", "NIK", "Nama", "L/P", "Telepon", "Kabupaten", "Pendidikan", "Status"};
        exportReport("Laporan Data Semua Peserta Terdaftar", headers, modelSemua, "laporan_semua_peserta.html");
    }

    private void printLolosAdmPeserta() {
        String[] headers = {"ID", "NIK", "Nama", "L/P", "Kabupaten", "Pendidikan", "Tgl Seleksi", "Keterangan"};
        exportReport("Laporan Peserta Lolos Seleksi Administrasi", headers, modelLolosAdm, "laporan_lolos_administrasi.html");
    }

    private void printLaporanNilai() {
        String[] headers = {"ID", "NIK", "Nama", "Pendidikan", "Nilai Ujian", "Nilai Wawancara", "Nilai Akhir"};
        exportReport("Rekapitulasi Hasil Nilai Ujian & Wawancara Peserta", headers, modelNilai, "rekap_nilai_peserta.html");
    }

    private void printLolosAkhirPeserta() {
        String[] headers = {"Ranking", "Nama", "Pendidikan", "Nilai Akhir", "Status Akhir"};
        exportReport("Laporan Hasil Kelulusan Akhir Seleksi PKKP Jawa Tengah (Kuota: " + txtKuota.getText() + ")", headers, modelLolosAkhir, "laporan_kelulusan_akhir.html");
    }

    private void exportReport(String title, String[] headers, DefaultTableModel tableModel, String defaultName) {
        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
        fileChooser.setDialogTitle("Simpan Laporan");
        fileChooser.setSelectedFile(new java.io.File(defaultName));
        
        javax.swing.filechooser.FileNameExtensionFilter filterDoc = new javax.swing.filechooser.FileNameExtensionFilter("Microsoft Word (*.doc)", "doc");
        javax.swing.filechooser.FileNameExtensionFilter filterXls = new javax.swing.filechooser.FileNameExtensionFilter("Microsoft Excel (*.xls)", "xls");
        javax.swing.filechooser.FileNameExtensionFilter filterCsv = new javax.swing.filechooser.FileNameExtensionFilter("CSV (Excel) (*.csv)", "csv");
        javax.swing.filechooser.FileNameExtensionFilter filterHtml = new javax.swing.filechooser.FileNameExtensionFilter("HTML Page (*.html)", "html");
        fileChooser.addChoosableFileFilter(filterDoc);
        fileChooser.addChoosableFileFilter(filterXls);
        fileChooser.addChoosableFileFilter(filterCsv);
        fileChooser.addChoosableFileFilter(filterHtml);
        fileChooser.setFileFilter(filterHtml); // Default to HTML

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            String path = fileToSave.getAbsolutePath();
            
            String ext = "";
            javax.swing.filechooser.FileFilter selectedFilter = fileChooser.getFileFilter();
            if (selectedFilter == filterDoc) ext = "doc";
            else if (selectedFilter == filterXls) ext = "xls";
            else if (selectedFilter == filterCsv) ext = "csv";
            else if (selectedFilter == filterHtml) ext = "html";
            
            if (!path.toLowerCase().endsWith("." + ext) && !ext.isEmpty()) {
                fileToSave = new java.io.File(path + "." + ext);
                path = fileToSave.getAbsolutePath();
            } else if (ext.isEmpty()) {
                if (path.toLowerCase().endsWith(".doc")) ext = "doc";
                else if (path.toLowerCase().endsWith(".xls")) ext = "xls";
                else if (path.toLowerCase().endsWith(".csv")) ext = "csv";
                else ext = "html";
            }
            
            try (FileWriter fw = new FileWriter(fileToSave)) {
                // Find if NIK column is present in headers to inject birth date
                int nikColIndex = -1;
                for (int i = 0; i < headers.length; i++) {
                    if ("nik".equalsIgnoreCase(headers[i])) {
                        nikColIndex = i;
                        break;
                    }
                }

                if ("csv".equalsIgnoreCase(ext)) {
                    // Force Excel to use semicolon separator regardless of local settings
                    fw.write("sep=;\n");
                    for (int c = 0; c < headers.length; c++) {
                        fw.write("\"" + headers[c] + "\"" + (c == headers.length - 1 ? "" : ";"));
                        if (c == nikColIndex) {
                            fw.write(";\"Tanggal Lahir\"");
                        }
                    }
                    fw.write("\n");
                    for (int r = 0; r < tableModel.getRowCount(); r++) {
                        for (int c = 0; c < headers.length; c++) {
                            Object val = tableModel.getValueAt(r, c);
                            String valStr = val == null ? "" : val.toString();
                            // Format as text formula to prevent scientific notation in CSV
                            if (valStr.matches("\\d+") && valStr.length() >= 10) {
                                fw.write("=\"" + valStr + "\"" + (c == headers.length - 1 ? "" : ";"));
                            } else {
                                fw.write("\"" + valStr.replace("\"", "\"\"") + "\"" + (c == headers.length - 1 ? "" : ";"));
                            }
                            
                            if (c == nikColIndex) {
                                String tglLahir = parseTanggalLahirFromNik(valStr);
                                fw.write(";\"" + tglLahir + "\"");
                            }
                        }
                        fw.write("\n");
                    }
                } else if ("html".equalsIgnoreCase(ext) || "doc".equalsIgnoreCase(ext) || "xls".equalsIgnoreCase(ext)) {
                    // Styled table output for Word, Excel XLS, and Web Browser
                    fw.write("<!DOCTYPE html>\n<html>\n<head>\n");
                    fw.write("<meta charset=\"UTF-8\">\n<title>" + title + "</title>\n");
                    fw.write("<style>\n");
                    // Force orientation to Landscape when opening in MS Word
                    fw.write("@page {\n");
                    fw.write("  size: A4 landscape;\n");
                    fw.write("  margin: 1.5cm;\n");
                    fw.write("}\n");
                    fw.write("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0px; background-color: #f8fafc; color: #1e293b; }\n");
                    fw.write("h1 { color: #0f172a; text-align: center; margin-bottom: 5px; font-size: 24px; }\n");
                    fw.write(".subtitle { text-align: center; color: #64748b; font-size: 13px; margin-bottom: 30px; }\n");
                    fw.write("table { width: 100%; border-collapse: collapse; background: white; border: 1px solid #cbd5e1; margin-bottom: 25px; }\n");
                    fw.write("th, td { padding: 8px 12px; text-align: left; font-size: 11px; border: 1px solid #cbd5e1; word-wrap: break-word; }\n");
                    fw.write("th { background-color: #1e3a8a; color: white; font-weight: 600; text-transform: uppercase; font-size: 10px; letter-spacing: 0.5px; }\n");
                    fw.write("tr:nth-child(even) { background-color: #f8fafc; }\n");
                    // CSS rule for MS Excel to parse cells as text format
                    fw.write(".text-cell { mso-number-format: \"\\@\"; }\n");
                    fw.write(".footer { font-size: 10px; text-align: right; color: #94a3b8; margin-top: 15px; }\n");
                    fw.write("</style>\n</head>\n<body>\n");
                    fw.write("<h1>" + title + "</h1>\n");
                    fw.write("<div class=\"subtitle\">Tanggal Cetak: " + new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date()) + "</div>\n");
                    
                    // Add colgroup to explicitly set wide column widths in Excel and Word
                    fw.write("<colgroup>\n");
                    for (String h : headers) {
                        int w = getHeaderWidth(h);
                        fw.write("  <col style=\"width: " + w + "px;\" width=\"" + w + "\" />\n");
                        if ("nik".equalsIgnoreCase(h)) {
                            fw.write("  <col style=\"width: 110px;\" width=\"110\" />\n");
                        }
                    }
                    fw.write("</colgroup>\n");

                    fw.write("<table>\n<thead>\n<tr>\n");
                    for (String h : headers) {
                        int w = getHeaderWidth(h);
                        fw.write("<th style=\"width: " + w + "px;\">" + h + "</th>\n");
                        if ("nik".equalsIgnoreCase(h)) {
                            fw.write("<th style=\"width: 110px;\">Tanggal Lahir</th>\n");
                        }
                    }
                    fw.write("</tr>\n</thead>\n<tbody>\n");
                    for (int r = 0; r < tableModel.getRowCount(); r++) {
                        fw.write("<tr>\n");
                        for (int c = 0; c < headers.length; c++) {
                            Object val = tableModel.getValueAt(r, c);
                            String valStr = val == null ? "" : val.toString();
                            // If it's numeric and length >= 10, apply text-cell class for mso-number-format
                            if (valStr.matches("\\d+") && valStr.length() >= 10) {
                                fw.write("<td class=\"text-cell\">" + valStr + "</td>\n");
                            } else {
                                fw.write("<td>" + valStr + "</td>\n");
                            }
                            
                            if (c == nikColIndex) {
                                String tglLahir = parseTanggalLahirFromNik(valStr);
                                fw.write("<td class=\"text-cell\">" + tglLahir + "</td>\n");
                            }
                        }
                        fw.write("</tr>\n");
                    }
                    fw.write("</tbody>\n</table>\n");
                    fw.write("<div class=\"footer\">Dicetak dari Aplikasi Administrasi Seleksi PKKP Jawa Tengah</div>\n");
                    fw.write("</body>\n</html>\n");
                } else {
                    fw.write("========================================================================\n");
                    fw.write("                 " + title.toUpperCase() + "\n");
                    fw.write("                    Tanggal Cetak: " + new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date()) + "\n");
                    fw.write("========================================================================\n");
                    for (int c = 0; c < headers.length; c++) {
                        fw.write(String.format("%-18s", headers[c]));
                    }
                    fw.write("\n------------------------------------------------------------------------\n");
                    for (int r = 0; r < tableModel.getRowCount(); r++) {
                        for (int c = 0; c < headers.length; c++) {
                            Object val = tableModel.getValueAt(r, c);
                            String valStr = val == null ? "" : val.toString();
                            if (valStr.length() > 16) valStr = valStr.substring(0, 14) + "..";
                            fw.write(String.format("%-18s", valStr));
                        }
                        fw.write("\n");
                    }
                    fw.write("========================================================================\n");
                }

                int openChoice = JOptionPane.showConfirmDialog(this,
                    "Laporan sukses diekspor!\nApakah Anda ingin membuka file laporan tersebut?",
                    "Ekspor Berhasil", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
                if (openChoice == JOptionPane.YES_OPTION) {
                    java.awt.Desktop.getDesktop().open(fileToSave);
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Gagal mengekspor laporan: " + ex.getMessage(), "Error Ekspor", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private int getHeaderWidth(String h) {
        if (h == null) return 120;
        String hl = h.toLowerCase();
        if (hl.contains("id") || hl.contains("ranking") || hl.contains("no")) return 50;
        if (hl.contains("nik")) return 160;
        if (hl.contains("nama")) return 180;
        if (hl.contains("l/p") || hl.contains("gender") || hl.contains("kelamin")) return 60;
        if (hl.contains("telepon") || hl.contains("telp") || hl.contains("hp")) return 130;
        if (hl.contains("kabupaten") || hl.contains("kota") || hl.contains("wilayah")) return 180;
        if (hl.contains("pendidikan")) return 160;
        if (hl.contains("status")) return 150;
        if (hl.contains("tgl") || hl.contains("tanggal")) return 110;
        if (hl.contains("keterangan") || hl.contains("catatan")) return 250;
        if (hl.contains("nilai ujian") || hl.contains("nilai wawancara") || hl.contains("nilai akhir") || hl.contains("tertulis")) return 110;
        return 120;
    }

    private String parseTanggalLahirFromNik(String nik) {
        if (nik == null || nik.length() != 16 || !nik.matches("\\d+")) {
            return "-";
        }
        try {
            String dayStr = nik.substring(6, 8);
            String monthStr = nik.substring(8, 10);
            String yearStr = nik.substring(10, 12);
            
            int day = Integer.parseInt(dayStr);
            int month = Integer.parseInt(monthStr);
            int yearYY = Integer.parseInt(yearStr);
            
            if (day > 40) {
                day -= 40;
            }
            
            int currentYearYY = java.time.LocalDate.now().getYear() % 100;
            int year = (yearYY <= currentYearYY) ? (2000 + yearYY) : (1900 + yearYY);
            
            return String.format("%02d-%02d-%04d", day, month, year);
        } catch (Exception e) {
            return "-";
        }
    }
}





