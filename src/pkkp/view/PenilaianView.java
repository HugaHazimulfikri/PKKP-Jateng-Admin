package pkkp.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import pkkp.config.DBConnection;

public class PenilaianView extends javax.swing.JInternalFrame {
    private JTextField txtIdPeserta, txtNik, txtNama, txtNilaiTertulis, txtNilaiWawancara, txtNilaiAkhir, txtTanggal;
    private JTable tblLolosAdm;
    private DefaultTableModel tabModel;
    private JButton btnSimpan, btnBersih, btnHitung;
    private JTextField txtBobotTertulis, txtBobotWawancara;
    private JPanel formPanel;
    private JLabel lblInfoChoose;

    public PenilaianView() {
        initComponents();
        loadLolosAdmPeserta();
    }

    private void initComponents() {
        setTitle("Transaksi: Input Penilaian Ujian");
        setSize(780, 520);
        setClosable(true);
        setIconifiable(true);
        setResizable(true);
        setMaximizable(true);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(null);
        leftPanel.setPreferredSize(new Dimension(320, 520));
        leftPanel.setBackground(javax.swing.UIManager.getColor("Panel.background"));

        JLabel lblTitle = new JLabel("INPUT NILAI UJIAN TERTULIS & WAWANCARA");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTitle.setForeground(javax.swing.UIManager.getColor("Label.foreground"));
        lblTitle.setBounds(20, 15, 290, 20);
        leftPanel.add(lblTitle);

        // Guide panel
        lblInfoChoose = new JLabel("<html><center><div style='padding: 10px;'><b>Petunjuk Penilaian:</b><br><br>Silakan pilih salah satu data peserta dari tabel di sebelah kanan untuk memulai input nilai ujian & wawancara.</div></center></html>", javax.swing.SwingConstants.CENTER);
        lblInfoChoose.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfoChoose.setForeground(new Color(100, 116, 139));
        lblInfoChoose.setBounds(10, 100, 300, 250);
        lblInfoChoose.setVisible(true);
        leftPanel.add(lblInfoChoose);

        // Form wrapper panel
        formPanel = new JPanel(null);
        formPanel.setBounds(0, 0, 320, 520);
        formPanel.setOpaque(false);
        formPanel.setVisible(false); // Hidden by default
        leftPanel.add(formPanel);

        // Form Fields (added to formPanel instead of leftPanel)
        JLabel lblId = new JLabel("ID Peserta:");
        lblId.setVisible(false);
        txtIdPeserta = new JTextField();
        txtIdPeserta.setVisible(false);
        formPanel.add(lblId);
        formPanel.add(txtIdPeserta);

        JLabel lblNik = new JLabel("NIK Peserta:");
        lblNik.setBounds(20, 60, 150, 25);
        formPanel.add(lblNik);
        txtNik = new JTextField();
        txtNik.setEditable(false);
        txtNik.setBounds(175, 60, 125, 25);
        formPanel.add(txtNik);

        JLabel lblNama = new JLabel("Nama Peserta:");
        lblNama.setBounds(20, 100, 150, 25);
        formPanel.add(lblNama);
        txtNama = new JTextField();
        txtNama.setEditable(false);
        txtNama.setBounds(175, 100, 125, 25);
        formPanel.add(txtNama);

        JLabel lblBobot = new JLabel("Bobot Tulis/Wawancara:");
        lblBobot.setBounds(20, 140, 150, 25);
        formPanel.add(lblBobot);
        txtBobotTertulis = new JTextField("40");
        txtBobotTertulis.setBounds(175, 140, 55, 25);
        txtBobotTertulis.putClientProperty("JTextField.placeholderText", "Tulis %");
        txtBobotTertulis.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
        formPanel.add(txtBobotTertulis);
        txtBobotWawancara = new JTextField("60");
        txtBobotWawancara.setBounds(245, 140, 55, 25);
        txtBobotWawancara.putClientProperty("JTextField.placeholderText", "Wwncr %");
        txtBobotWawancara.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
        formPanel.add(txtBobotWawancara);

        JLabel lblTertulis = new JLabel("Nilai Ujian (0-100):");
        lblTertulis.setBounds(20, 180, 150, 25);
        formPanel.add(lblTertulis);
        txtNilaiTertulis = new JTextField();
        txtNilaiTertulis.setBounds(175, 180, 125, 25);
        txtNilaiTertulis.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.') {
                    e.consume();
                }
                if (c == '.' && txtNilaiTertulis.getText().contains(".")) {
                    e.consume();
                }
            }
        });
        formPanel.add(txtNilaiTertulis);

        JLabel lblWawancara = new JLabel("Wawancara (0-100):");
        lblWawancara.setBounds(20, 220, 150, 25);
        formPanel.add(lblWawancara);
        txtNilaiWawancara = new JTextField();
        txtNilaiWawancara.setBounds(175, 220, 125, 25);
        txtNilaiWawancara.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.') {
                    e.consume();
                }
                if (c == '.' && txtNilaiWawancara.getText().contains(".")) {
                    e.consume();
                }
            }
        });
        formPanel.add(txtNilaiWawancara);

        JLabel lblAkhir = new JLabel("Nilai Akhir (Bobot):");
        lblAkhir.setBounds(20, 260, 150, 25);
        formPanel.add(lblAkhir);
        txtNilaiAkhir = new JTextField();
        txtNilaiAkhir.setEditable(false);
        txtNilaiAkhir.setBounds(175, 260, 125, 25);
        formPanel.add(txtNilaiAkhir);

        JLabel lblTanggal = new JLabel("Tgl Penilaian:");
        lblTanggal.setBounds(20, 300, 150, 25);
        formPanel.add(lblTanggal);
        txtTanggal = new JTextField();
        txtTanggal.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        txtTanggal.setBounds(175, 300, 125, 25);
        formPanel.add(txtTanggal);

        // Buttons
        btnHitung = new JButton("Hitung");
        btnHitung.setBounds(20, 350, 80, 30);
        btnHitung.addActionListener(e -> hitungNilaiAkhir());
        formPanel.add(btnHitung);

        btnSimpan = new JButton("Simpan Nilai");
        btnSimpan.setBounds(110, 350, 110, 30);
        btnSimpan.setBackground(new Color(63, 136, 197));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.addActionListener(e -> simpanPenilaian());
        formPanel.add(btnSimpan);

        btnBersih = new JButton("Bersih");
        btnBersih.setBounds(230, 350, 70, 30);
        btnBersih.addActionListener(e -> bersihForm());
        formPanel.add(btnBersih);

        // Right Panel (Table) - BorderLayout with margin
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 15));

        JLabel lblTableInfo = new JLabel("Peserta Lolos Administrasi (Belum Dinilai):");
        rightPanel.add(lblTableInfo, BorderLayout.NORTH);

        String[] headers = {"ID", "NIK", "Nama", "Pendidikan"};
        tabModel = new DefaultTableModel(null, headers) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tblLolosAdm = new JTable(tabModel);
        tblLolosAdm.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrTable = new JScrollPane(tblLolosAdm);
        rightPanel.add(scrTable, BorderLayout.CENTER);

        tblLolosAdm.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblLolosAdm.getSelectedRow();
                if (r != -1) {
                    txtIdPeserta.setText(tabModel.getValueAt(r, 0).toString());
                    txtNik.setText(tabModel.getValueAt(r, 1).toString());
                    txtNama.setText(tabModel.getValueAt(r, 2).toString());
                    
                    if (formPanel != null) {
                        lblInfoChoose.setVisible(false);
                        formPanel.setVisible(true);
                    }
                }
            }
        });

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }

    private void loadLolosAdmPeserta() {
        tabModel.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, nik, nama, pendidikan_terakhir FROM peserta WHERE status_seleksi = 'Lolos Administrasi' ORDER BY id ASC");
            while (rs.next()) {
                tabModel.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nik"),
                    rs.getString("nama"),
                    rs.getString("pendidikan_terakhir")
                });
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    private boolean hitungNilaiAkhir() {
        try {
            double tertulis = Double.parseDouble(txtNilaiTertulis.getText().trim());
            double wawancara = Double.parseDouble(txtNilaiWawancara.getText().trim());
            
            double bobotTertulis = Double.parseDouble(txtBobotTertulis.getText().trim());
            double bobotWawancara = Double.parseDouble(txtBobotWawancara.getText().trim());
            
            if (bobotTertulis + bobotWawancara != 100) {
                JOptionPane.showMessageDialog(this, "Total bobot harus bernilai 100%! (Sekarang: " + (bobotTertulis + bobotWawancara) + ")", "Validasi Bobot", JOptionPane.WARNING_MESSAGE);
                return false;
            }
            
            if (tertulis < 0 || tertulis > 100 || wawancara < 0 || wawancara > 100) {
                JOptionPane.showMessageDialog(this, "Nilai harus berada di rentang 0 - 100!", "Validasi Nilai", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            double akhir = (tertulis * bobotTertulis / 100) + (wawancara * bobotWawancara / 100);
            txtNilaiAkhir.setText(String.format("%.2f", akhir).replace(",", "."));
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Format nilai atau bobot tidak valid! Masukkan angka desimal (gunakan titik sebagai koma).", "Format Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private void simpanPenilaian() {
        String idPesertaStr = txtIdPeserta.getText();
        if (idPesertaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silakan pilih salah satu peserta lolos administrasi dari tabel!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!hitungNilaiAkhir()) return;

        int idPeserta = Integer.parseInt(idPesertaStr);
        double tertulis = Double.parseDouble(txtNilaiTertulis.getText().trim());
        double wawancara = Double.parseDouble(txtNilaiWawancara.getText().trim());
        double akhir = Double.parseDouble(txtNilaiAkhir.getText());
        String tanggal = txtTanggal.getText().trim();

        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        try {
            conn.setAutoCommit(false);

            // 1. Simpan ke tabel penilaian
            String sqlPenilaian = "INSERT INTO penilaian (id_peserta, nilai_tertulis, nilai_wawancara, nilai_akhir, tanggal_penilaian) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(sqlPenilaian);
            ps1.setInt(1, idPeserta);
            ps1.setDouble(2, tertulis);
            ps1.setDouble(3, wawancara);
            ps1.setDouble(4, akhir);
            ps1.setString(5, tanggal);
            ps1.executeUpdate();

            // 2. Tandai status peserta sebagai 'Lolos Seleksi Akhir' (default sebelum proses kuota di laporan)
            // Catatan: Ini sebagai penanda bahwa peserta ini sudah dinilai. 
            // Nanti di LaporanView kita akan membuat proses kuota sesungguhnya untuk meranking dan menentukan siapa yang 'Lolos Seleksi Akhir' dan 'Tidak Lolos'.
            String sqlUpdatePeserta = "UPDATE peserta SET status_seleksi = 'Lolos Seleksi Akhir' WHERE id = ?";
            PreparedStatement ps2 = conn.prepareStatement(sqlUpdatePeserta);
            ps2.setInt(1, idPeserta);
            ps2.executeUpdate();

            conn.commit();
            conn.setAutoCommit(true);

            JOptionPane.showMessageDialog(this, "Data penilaian berhasil disimpan!");
            loadLolosAdmPeserta();
            bersihForm();
        } catch (SQLException e) {
            try {
                conn.rollback();
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                System.err.println(ex.getMessage());
            }
            JOptionPane.showMessageDialog(this, "Gagal menyimpan penilaian: " + e.getMessage(), "Error Transaksi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihForm() {
        txtIdPeserta.setText("");
        txtNik.setText("");
        txtNama.setText("");
        txtNilaiTertulis.setText("");
        txtNilaiWawancara.setText("");
        txtNilaiAkhir.setText("");
        txtTanggal.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        tblLolosAdm.clearSelection();
        if (formPanel != null) {
            formPanel.setVisible(false);
            lblInfoChoose.setVisible(true);
        }
    }
}





