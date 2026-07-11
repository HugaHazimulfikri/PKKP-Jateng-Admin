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
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import pkkp.config.DBConnection;

public class SeleksiAdministrasiView extends JInternalFrame {
    private JTextField txtIdPeserta, txtNik, txtNama, txtTanggal, txtKeterangan;
    private JComboBox<String> cbStatusBerkas;
    private JTable tblPending;
    private DefaultTableModel tabModel;
    private JButton btnProses, btnBersih;
    private javax.swing.JCheckBox chkKtp, chkIjazah, chkCv, chkSkck, chkNpwp;
    private JPanel formPanel;
    private JLabel lblInfoChoose;

    public SeleksiAdministrasiView() {
        initComponents();
        loadPendingPeserta();
    }

    private void initComponents() {
        setTitle("Transaksi: Seleksi Administrasi Berkas");
        setSize(780, 500);
        setClosable(true);
        setIconifiable(true);
        setResizable(true);
        setMaximizable(true);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(null);
        leftPanel.setPreferredSize(new Dimension(320, 500));
        leftPanel.setBackground(javax.swing.UIManager.getColor("Panel.background"));

        JLabel lblTitle = new JLabel("SELEKSI ADMINISTRASI / VERIFIKASI BERKAS");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTitle.setForeground(javax.swing.UIManager.getColor("Label.foreground"));
        lblTitle.setBounds(20, 15, 290, 20);
        leftPanel.add(lblTitle);

        // Guide panel
        lblInfoChoose = new JLabel("<html><center><div style='padding: 10px;'><b>Petunjuk Verifikasi Berkas:</b><br><br>Silakan pilih salah satu data peserta dari tabel <b>Pending</b> di sebelah kanan untuk memulai verifikasi kelengkapan berkas.</div></center></html>", javax.swing.SwingConstants.CENTER);
        lblInfoChoose.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfoChoose.setForeground(new Color(100, 116, 139));
        lblInfoChoose.setBounds(10, 100, 300, 250);
        lblInfoChoose.setVisible(true);
        leftPanel.add(lblInfoChoose);

        // Form wrapper panel
        formPanel = new JPanel(null);
        formPanel.setBounds(0, 0, 320, 500);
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

        JLabel lblStatus = new JLabel("Status Berkas:");
        lblStatus.setBounds(20, 140, 150, 25);
        formPanel.add(lblStatus);
        cbStatusBerkas = new JComboBox<>(new String[]{"Lengkap", "Tidak Lengkap"});
        cbStatusBerkas.setBounds(175, 140, 125, 25);
        cbStatusBerkas.setEnabled(false); // updated automatically by checklist!
        formPanel.add(cbStatusBerkas);

        JLabel lblChecklist = new JLabel("Kelengkapan Berkas:");
        lblChecklist.setBounds(20, 180, 150, 25);
        formPanel.add(lblChecklist);

        chkKtp = new javax.swing.JCheckBox("KTP");
        chkKtp.setBounds(175, 180, 60, 25);
        chkKtp.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        chkKtp.addActionListener(e -> checkAutoStatus());
        formPanel.add(chkKtp);

        chkIjazah = new javax.swing.JCheckBox("Ijazah");
        chkIjazah.setBounds(240, 180, 70, 25);
        chkIjazah.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        chkIjazah.addActionListener(e -> checkAutoStatus());
        formPanel.add(chkIjazah);

        chkCv = new javax.swing.JCheckBox("CV");
        chkCv.setBounds(175, 210, 60, 25);
        chkCv.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        chkCv.addActionListener(e -> checkAutoStatus());
        formPanel.add(chkCv);

        chkSkck = new javax.swing.JCheckBox("SKCK");
        chkSkck.setBounds(240, 210, 70, 25);
        chkSkck.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        chkSkck.addActionListener(e -> checkAutoStatus());
        formPanel.add(chkSkck);

        chkNpwp = new javax.swing.JCheckBox("NPWP");
        chkNpwp.setBounds(175, 240, 60, 25);
        chkNpwp.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        chkNpwp.addActionListener(e -> checkAutoStatus());
        formPanel.add(chkNpwp);

        JLabel lblKeterangan = new JLabel("Keterangan:");
        lblKeterangan.setBounds(20, 275, 150, 25);
        formPanel.add(lblKeterangan);
        txtKeterangan = new JTextField();
        txtKeterangan.setBounds(175, 275, 125, 25);
        formPanel.add(txtKeterangan);

        JLabel lblTanggal = new JLabel("Tgl Seleksi:");
        lblTanggal.setBounds(20, 315, 150, 25);
        formPanel.add(lblTanggal);
        txtTanggal = new JTextField();
        txtTanggal.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        txtTanggal.setBounds(175, 315, 125, 25);
        formPanel.add(txtTanggal);

        // Buttons
        btnProses = new JButton("Simpan Keputusan");
        btnProses.setBounds(20, 365, 150, 35);
        btnProses.setBackground(new Color(63, 136, 197));
        btnProses.setForeground(Color.WHITE);
        btnProses.addActionListener(e -> prosesSeleksi());
        formPanel.add(btnProses);

        btnBersih = new JButton("Bersih");
        btnBersih.setBounds(180, 365, 110, 35);
        btnBersih.addActionListener(e -> bersihForm());
        formPanel.add(btnBersih);

        // Right Panel (Table) - BorderLayout with margin
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 15));

        JLabel lblTableInfo = new JLabel("Daftar Peserta Menunggu Seleksi (Pending):");
        rightPanel.add(lblTableInfo, BorderLayout.NORTH);

        String[] headers = {"ID", "NIK", "Nama", "Pendidikan"};
        tabModel = new DefaultTableModel(null, headers) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tblPending = new JTable(tabModel);
        tblPending.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrTable = new JScrollPane(tblPending);
        rightPanel.add(scrTable, BorderLayout.CENTER);

        tblPending.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblPending.getSelectedRow();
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

    private void loadPendingPeserta() {
        tabModel.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, nik, nama, pendidikan_terakhir FROM peserta WHERE status_seleksi = 'Pending' ORDER BY id ASC");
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

    private void prosesSeleksi() {
        String idPesertaStr = txtIdPeserta.getText();
        String statusBerkas = cbStatusBerkas.getSelectedItem().toString();
        String keterangan = txtKeterangan.getText().trim();
        String tanggal = txtTanggal.getText().trim();

        if (idPesertaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silakan pilih salah satu peserta dari tabel pending!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idPeserta = Integer.parseInt(idPesertaStr);
        String statusPesertaBaru = "Lengkap".equals(statusBerkas) ? "Lolos Administrasi" : "Tidak Lolos Administrasi";

        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        try {
            // Non-autocommit untuk transaksi database terintegrasi (ACID principle)
            conn.setAutoCommit(false);

            // Build list of checked documents
            java.util.ArrayList<String> docs = new java.util.ArrayList<>();
            if (chkKtp.isSelected()) docs.add("KTP");
            if (chkIjazah.isSelected()) docs.add("Ijazah");
            if (chkCv.isSelected()) docs.add("CV");
            if (chkSkck.isSelected()) docs.add("SKCK");
            if (chkNpwp.isSelected()) docs.add("NPWP");
            String docList = String.join(", ", docs);
            String finalKeterangan = "Berkas Ada: [" + docList + "]" + (keterangan.isEmpty() ? "" : ". Catatan: " + keterangan);

            // 1. Simpan ke tabel seleksi_administrasi
            String sqlSeleksi = "INSERT INTO seleksi_administrasi (id_peserta, status_berkas, keterangan, tanggal_seleksi) VALUES (?, ?, ?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(sqlSeleksi);
            ps1.setInt(1, idPeserta);
            ps1.setString(2, statusBerkas);
            ps1.setString(3, finalKeterangan);
            ps1.setString(4, tanggal);
            ps1.executeUpdate();

            // 2. Update status_seleksi di tabel peserta
            String sqlUpdatePeserta = "UPDATE peserta SET status_seleksi = ? WHERE id = ?";
            PreparedStatement ps2 = conn.prepareStatement(sqlUpdatePeserta);
            ps2.setString(1, statusPesertaBaru);
            ps2.setInt(2, idPeserta);
            ps2.executeUpdate();

            // Commit transaksi
            conn.commit();
            conn.setAutoCommit(true);

            JOptionPane.showMessageDialog(this, "Keputusan Seleksi Administrasi berhasil disimpan!");
            loadPendingPeserta();
            bersihForm();
        } catch (SQLException e) {
            try {
                conn.rollback();
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                System.err.println("Rollback gagal: " + ex.getMessage());
            }
            JOptionPane.showMessageDialog(this, "Gagal memproses seleksi: " + e.getMessage(), "Error Transaksi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihForm() {
        txtIdPeserta.setText("");
        txtNik.setText("");
        txtNama.setText("");
        txtKeterangan.setText("");
        cbStatusBerkas.setSelectedIndex(1); // Set to "Tidak Lengkap" since checkboxes will be empty
        txtTanggal.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        tblPending.clearSelection();
        if (chkKtp != null) {
            chkKtp.setSelected(false);
            chkIjazah.setSelected(false);
            chkCv.setSelected(false);
            chkSkck.setSelected(false);
            chkNpwp.setSelected(false);
        }
        if (formPanel != null) {
            formPanel.setVisible(false);
            lblInfoChoose.setVisible(true);
        }
    }

    private void checkAutoStatus() {
        if (chkKtp.isSelected() && chkIjazah.isSelected() && chkCv.isSelected() && 
            chkSkck.isSelected() && chkNpwp.isSelected()) {
            cbStatusBerkas.setSelectedIndex(0); // Lengkap
        } else {
            cbStatusBerkas.setSelectedIndex(1); // Tidak Lengkap
        }
    }
}





