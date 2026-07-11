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
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import pkkp.config.DBConnection;

public class PesertaView extends JInternalFrame {
    private JTextField txtId, txtNik, txtNama, txtTanggalLahir, txtTelepon, txtPendidikan, txtCari;
    private JRadioButton rbLaki, rbPerempuan;
    private ButtonGroup bgGender;
    private JTextArea txtAlamat;
    private JComboBox<ComboItem> cbKab, cbKec, cbKel;
    private JTable tblPeserta;
    private DefaultTableModel tabModel;
    private JButton btnSimpan, btnEdit, btnHapus, btnBersih;
    private JComboBox<String> cbFilterStatus;
    private JLabel lblNikStatus, lblTelpStatus;

    private static class ComboItem {
        int id;
        String name;
        ComboItem(int id, String name) {
            this.id = id;
            this.name = name;
        }
        @Override
        public String toString() {
            return name;
        }
    }

    public PesertaView() {
        initComponents();
        loadKabupaten();
        loadData();
    }

    private void initComponents() {
        setTitle("Pendaftaran Peserta PKKP");
        setSize(850, 600);
        setClosable(true);
        setIconifiable(true);
        setResizable(true);
        setMaximizable(true);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(null);
        leftPanel.setPreferredSize(new Dimension(335, 600));
        leftPanel.setBackground(javax.swing.UIManager.getColor("Panel.background"));

        JLabel lblTitle = new JLabel("PENDAFTARAN PESERTA PKKP JATENG");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitle.setForeground(javax.swing.UIManager.getColor("Label.foreground"));
        lblTitle.setBounds(20, 15, 300, 20);
        leftPanel.add(lblTitle);

        // Form fields
        JLabel lblId = new JLabel("ID Peserta:");
        lblId.setVisible(false);
        txtId = new JTextField();
        txtId.setVisible(false);

        JLabel lblNik = new JLabel("NIK (16 Digit):");
        lblNik.setBounds(20, 55, 120, 25);
        leftPanel.add(lblNik);
        txtNik = new JTextField();
        txtNik.setBounds(145, 55, 165, 25);
        txtNik.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { validateNik(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { validateNik(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { validateNik(); }
        });
        txtNik.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
        leftPanel.add(txtNik);

        lblNikStatus = new JLabel("NIK wajib 16 digit angka");
        lblNikStatus.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblNikStatus.setForeground(Color.RED);
        lblNikStatus.setBounds(145, 80, 165, 15);
        leftPanel.add(lblNikStatus);

        JLabel lblNama = new JLabel("Nama Lengkap:");
        lblNama.setBounds(20, 95, 120, 25);
        leftPanel.add(lblNama);
        txtNama = new JTextField();
        txtNama.setBounds(145, 95, 165, 25);
        leftPanel.add(txtNama);

        JLabel lblTanggalLahir = new JLabel("Tanggal Lahir:");
        lblTanggalLahir.setBounds(20, 135, 120, 25);
        leftPanel.add(lblTanggalLahir);
        txtTanggalLahir = new JTextField();
        txtTanggalLahir.setBounds(145, 135, 165, 25);
        txtTanggalLahir.setEditable(false);
        txtTanggalLahir.setBackground(new Color(230, 235, 240));
        txtTanggalLahir.putClientProperty("JTextField.placeholderText", "Otomatis dari NIK");
        leftPanel.add(txtTanggalLahir);

        JLabel lblGender = new JLabel("Jenis Kelamin:");
        lblGender.setBounds(20, 175, 120, 25);
        leftPanel.add(lblGender);
        
        rbLaki = new JRadioButton("Laki-laki");
        rbLaki.setSelected(true);
        rbLaki.setBounds(145, 175, 80, 25);
        rbLaki.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        
        rbPerempuan = new JRadioButton("Perempuan");
        rbPerempuan.setBounds(230, 175, 90, 25);
        rbPerempuan.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        
        bgGender = new ButtonGroup();
        bgGender.add(rbLaki);
        bgGender.add(rbPerempuan);
        leftPanel.add(rbLaki);
        leftPanel.add(rbPerempuan);

        JLabel lblTelepon = new JLabel("No. Telepon:");
        lblTelepon.setBounds(20, 215, 120, 25);
        leftPanel.add(lblTelepon);
        txtTelepon = new JTextField();
        txtTelepon.setBounds(145, 215, 165, 25);
        txtTelepon.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { validateTelepon(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { validateTelepon(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { validateTelepon(); }
        });
        txtTelepon.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
        leftPanel.add(txtTelepon);

        lblTelpStatus = new JLabel("No HP wajib angka (10-13 digit)");
        lblTelpStatus.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblTelpStatus.setForeground(Color.RED);
        lblTelpStatus.setBounds(145, 240, 165, 15);
        leftPanel.add(lblTelpStatus);

        JLabel lblAlamat = new JLabel("Alamat Rumah:");
        lblAlamat.setBounds(20, 255, 120, 25);
        leftPanel.add(lblAlamat);
        txtAlamat = new JTextArea();
        JScrollPane scrAlamat = new JScrollPane(txtAlamat);
        scrAlamat.setBounds(145, 255, 165, 60);
        leftPanel.add(scrAlamat);

        // Combobox Wilayah Hierarkis
        JLabel lblKab = new JLabel("Kabupaten/Kota:");
        lblKab.setBounds(20, 325, 120, 25);
        leftPanel.add(lblKab);
        cbKab = new JComboBox<>();
        cbKab.setBounds(145, 325, 165, 25);
        cbKab.addActionListener(e -> updateKecamatan());
        leftPanel.add(cbKab);

        JLabel lblKec = new JLabel("Kecamatan:");
        lblKec.setBounds(20, 365, 120, 25);
        leftPanel.add(lblKec);
        cbKec = new JComboBox<>();
        cbKec.setBounds(145, 365, 165, 25);
        cbKec.addActionListener(e -> updateKelurahan());
        leftPanel.add(cbKec);

        JLabel lblKel = new JLabel("Kelurahan/Desa:");
        lblKel.setBounds(20, 405, 120, 25);
        leftPanel.add(lblKel);
        cbKel = new JComboBox<>();
        cbKel.setBounds(145, 405, 165, 25);
        leftPanel.add(cbKel);

        JLabel lblPendidikan = new JLabel("Pendidikan:");
        lblPendidikan.setBounds(20, 445, 120, 25);
        leftPanel.add(lblPendidikan);
        txtPendidikan = new JTextField();
        txtPendidikan.setBounds(145, 445, 165, 25);
        leftPanel.add(txtPendidikan);

        // Buttons
        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(20, 485, 85, 30);
        btnSimpan.setBackground(new Color(63, 136, 197));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.addActionListener(e -> simpanPeserta());
        leftPanel.add(btnSimpan);

        btnEdit = new JButton("Edit");
        btnEdit.setBounds(120, 485, 85, 30);
        btnEdit.setBackground(new Color(244, 211, 94));
        btnEdit.setForeground(Color.BLACK);
        btnEdit.addActionListener(e -> editPeserta());
        leftPanel.add(btnEdit);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(220, 485, 85, 30);
        btnHapus.setBackground(new Color(230, 57, 70));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.addActionListener(e -> hapusPeserta());
        leftPanel.add(btnHapus);

        btnBersih = new JButton("Bersih");
        btnBersih.setBounds(120, 525, 85, 30);
        btnBersih.addActionListener(e -> bersihForm());
        leftPanel.add(btnBersih);

        // Right Panel (Table & Search) - BorderLayout with margin
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 15));

        // Search Bar Panel on Right-North
        JPanel searchBar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));
        searchBar.setOpaque(false);

        JLabel lblCari = new JLabel("Cari:");
        searchBar.add(lblCari);
        txtCari = new JTextField(12);
        txtCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadData(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadData(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { loadData(); }
        });
        searchBar.add(txtCari);

        JLabel lblFilter = new JLabel("Status:");
        searchBar.add(lblFilter);
        cbFilterStatus = new JComboBox<>(new String[]{"Semua", "Pending", "Lolos Administrasi", "Tidak Lolos Administrasi", "Lolos Seleksi Akhir", "Tidak Lolos Seleksi Akhir"});
        searchBar.add(cbFilterStatus);
        cbFilterStatus.addActionListener(e -> loadData());

        JButton btnResetFilter = new JButton("Reset");
        btnResetFilter.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btnResetFilter.addActionListener(e -> {
            txtCari.setText("");
            cbFilterStatus.setSelectedIndex(0);
            loadData();
        });
        searchBar.add(btnResetFilter);

        rightPanel.add(searchBar, BorderLayout.NORTH);

        String[] headers = {"ID", "NIK", "Nama", "L/P", "Telepon", "Kabupaten", "Kecamatan", "Kelurahan", "Pendidikan", "Status"};
        tabModel = new DefaultTableModel(null, headers) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tblPeserta = new JTable(tabModel);
        tblPeserta.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrTable = new JScrollPane(tblPeserta);
        rightPanel.add(scrTable, BorderLayout.CENTER);

        tblPeserta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblPeserta.getSelectedRow();
                if (r != -1) {
                    txtId.setText(tabModel.getValueAt(r, 0).toString());
                    txtNik.setText(tabModel.getValueAt(r, 1).toString());
                    txtNama.setText(tabModel.getValueAt(r, 2).toString());
                    String gender = tabModel.getValueAt(r, 3).toString();
                    if ("Laki-laki".equals(gender) || "L".equals(gender)) {
                        rbLaki.setSelected(true);
                    } else {
                        rbPerempuan.setSelected(true);
                    }
                    txtTelepon.setText(tabModel.getValueAt(r, 4).toString());
                    
                    // Alamat perlu dimuat dari database secara spesifik
                    loadAlamatPeserta(Integer.parseInt(txtId.getText()));

                    String kab = tabModel.getValueAt(r, 5).toString();
                    String kec = tabModel.getValueAt(r, 6).toString();
                    String kel = tabModel.getValueAt(r, 7).toString();

                    setSelectedComboByName(cbKab, kab);
                    updateKecamatan();
                    setSelectedComboByName(cbKec, kec);
                    updateKelurahan();
                    setSelectedComboByName(cbKel, kel);

                    txtPendidikan.setText(tabModel.getValueAt(r, 8).toString());
                }
            }
        });

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }

    private void setSelectedComboByName(JComboBox<ComboItem> cb, String name) {
        for (int i = 0; i < cb.getItemCount(); i++) {
            if (cb.getItemAt(i).name.equalsIgnoreCase(name)) {
                cb.setSelectedIndex(i);
                break;
            }
        }
    }

    private void loadAlamatPeserta(int id) {
        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT alamat FROM peserta WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                txtAlamat.setText(rs.getString("alamat"));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    private void loadKabupaten() {
        cbKab.removeAllItems();
        Connection conn = DBConnection.getConnection();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM kabupaten_kota ORDER BY nama_kabupaten ASC");
            while (rs.next()) {
                cbKab.addItem(new ComboItem(rs.getInt("id"), rs.getString("nama_kabupaten")));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    private void updateKecamatan() {
        cbKec.removeAllItems();
        ComboItem kab = (ComboItem) cbKab.getSelectedItem();
        if (kab == null) return;

        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM kecamatan WHERE id_kabupaten = ? ORDER BY nama_kecamatan ASC");
            ps.setInt(1, kab.id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                cbKec.addItem(new ComboItem(rs.getInt("id"), rs.getString("nama_kecamatan")));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        updateKelurahan();
    }

    private void updateKelurahan() {
        cbKel.removeAllItems();
        ComboItem kec = (ComboItem) cbKec.getSelectedItem();
        if (kec == null) return;

        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM kelurahan WHERE id_kecamatan = ? ORDER BY nama_kelurahan ASC");
            ps.setInt(1, kec.id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                cbKel.addItem(new ComboItem(rs.getInt("id"), rs.getString("nama_kelurahan")));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    private void loadData() {
        tabModel.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String selectedStatus = (cbFilterStatus != null) ? cbFilterStatus.getSelectedItem().toString() : "Semua";
        String query = "SELECT p.id, p.nik, p.nama, p.jenis_kelamin, p.telepon, kb.nama_kabupaten, kc.nama_kecamatan, kl.nama_kelurahan, p.pendidikan_terakhir, p.status_seleksi " +
                       "FROM peserta p " +
                       "JOIN kabupaten_kota kb ON p.id_kabupaten = kb.id " +
                       "JOIN kecamatan kc ON p.id_kecamatan = kc.id " +
                       "JOIN kelurahan kl ON p.id_kelurahan = kl.id " +
                       "WHERE (p.nama LIKE ? OR p.nik LIKE ?) ";
        if (!"Semua".equalsIgnoreCase(selectedStatus)) {
            query += "AND p.status_seleksi = ? ";
        }
        query += "ORDER BY p.id DESC";

        try {
            PreparedStatement ps = conn.prepareStatement(query);
            String search = "%" + txtCari.getText().trim() + "%";
            ps.setString(1, search);
            ps.setString(2, search);
            if (!"Semua".equalsIgnoreCase(selectedStatus)) {
                ps.setString(3, selectedStatus);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tabModel.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nik"),
                    rs.getString("nama"),
                    rs.getString("jenis_kelamin"),
                    rs.getString("telepon"),
                    rs.getString("nama_kabupaten"),
                    rs.getString("nama_kecamatan"),
                    rs.getString("nama_kelurahan"),
                    rs.getString("pendidikan_terakhir"),
                    rs.getString("status_seleksi")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat peserta: " + e.getMessage());
        }
    }

    private void simpanPeserta() {
        String nik = txtNik.getText().trim();
        String nama = txtNama.getText().trim();
        String gender = rbLaki.isSelected() ? "Laki-laki" : "Perempuan";
        String telp = txtTelepon.getText().trim();
        String alamat = txtAlamat.getText().trim();
        ComboItem kab = (ComboItem) cbKab.getSelectedItem();
        ComboItem kec = (ComboItem) cbKec.getSelectedItem();
        ComboItem kel = (ComboItem) cbKel.getSelectedItem();
        String pend = txtPendidikan.getText().trim();

        if (nik.length() != 16) {
            JOptionPane.showMessageDialog(this, "NIK harus bernilai 16 digit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (nama.isEmpty() || telp.isEmpty() || alamat.isEmpty() || kab == null || kec == null || kel == null || pend.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua input harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO peserta (nik, nama, jenis_kelamin, telepon, alamat, id_kabupaten, id_kecamatan, id_kelurahan, pendidikan_terakhir, status_seleksi) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'Pending')";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nik);
            ps.setString(2, nama);
            ps.setString(3, gender);
            ps.setString(4, telp);
            ps.setString(5, alamat);
            ps.setInt(6, kab.id);
            ps.setInt(7, kec.id);
            ps.setInt(8, kel.id);
            ps.setString(9, pend);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Pendaftaran peserta berhasil disimpan!");
            loadData();
            bersihForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan (NIK mungkin sudah terdaftar): " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editPeserta() {
        String idStr = txtId.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih peserta di tabel yang ingin diubah!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nik = txtNik.getText().trim();
        String nama = txtNama.getText().trim();
        String gender = rbLaki.isSelected() ? "Laki-laki" : "Perempuan";
        String telp = txtTelepon.getText().trim();
        String alamat = txtAlamat.getText().trim();
        ComboItem kab = (ComboItem) cbKab.getSelectedItem();
        ComboItem kec = (ComboItem) cbKec.getSelectedItem();
        ComboItem kel = (ComboItem) cbKel.getSelectedItem();
        String pend = txtPendidikan.getText().trim();

        if (nik.length() != 16 || nama.isEmpty() || telp.isEmpty() || alamat.isEmpty() || kab == null || kec == null || kel == null || pend.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mohon lengkapi semua input secara valid!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        String sql = "UPDATE peserta SET nik = ?, nama = ?, jenis_kelamin = ?, telepon = ?, alamat = ?, id_kabupaten = ?, id_kecamatan = ?, id_kelurahan = ?, pendidikan_terakhir = ? " +
                     "WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nik);
            ps.setString(2, nama);
            ps.setString(3, gender);
            ps.setString(4, telp);
            ps.setString(5, alamat);
            ps.setInt(6, kab.id);
            ps.setInt(7, kec.id);
            ps.setInt(8, kel.id);
            ps.setString(9, pend);
            ps.setInt(10, Integer.parseInt(idStr));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data peserta berhasil diperbarui!");
            loadData();
            bersihForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengedit data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusPeserta() {
        String idStr = txtId.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih peserta di tabel yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int conf = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus data peserta ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM peserta WHERE id = ?");
            ps.setInt(1, Integer.parseInt(idStr));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Peserta berhasil dihapus!");
            loadData();
            bersihForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data (terkait dengan transaksi lain): " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihForm() {
        txtId.setText("");
        txtNik.setText("");
        txtNama.setText("");
        txtTanggalLahir.setText("");
        rbLaki.setSelected(true);
        txtTelepon.setText("");
        txtAlamat.setText("");
        txtPendidikan.setText("");
        if (cbKab.getItemCount() > 0) cbKab.setSelectedIndex(0);
        updateKecamatan();
        tblPeserta.clearSelection();
        if (lblNikStatus != null) {
            lblNikStatus.setText("NIK wajib 16 digit angka");
            lblNikStatus.setForeground(Color.RED);
        }
        if (lblTelpStatus != null) {
            lblTelpStatus.setText("No HP wajib angka (10-13 digit)");
            lblTelpStatus.setForeground(Color.RED);
        }
    }

    private void validateNik() {
        String nik = txtNik.getText().trim();
        if (nik.isEmpty()) {
            lblNikStatus.setText("NIK wajib 16 digit angka");
            lblNikStatus.setForeground(Color.RED);
            txtTanggalLahir.setText("");
            return;
        }
        if (!nik.matches("\\d+")) {
            lblNikStatus.setText("NIK harus berupa angka!");
            lblNikStatus.setForeground(Color.RED);
            txtTanggalLahir.setText("");
            return;
        }
        if (nik.length() != 16) {
            lblNikStatus.setText("NIK wajib 16 digit [sekarang: " + nik.length() + "]");
            lblNikStatus.setForeground(Color.RED);
            txtTanggalLahir.setText("");
        } else {
            lblNikStatus.setText("NIK Valid (16 digit) ✓");
            lblNikStatus.setForeground(new Color(16, 185, 129));
            
            // Auto parse Tanggal Lahir & Gender from Indonesian NIK KTP format
            try {
                String dayStr = nik.substring(6, 8);
                String monthStr = nik.substring(8, 10);
                String yearStr = nik.substring(10, 12);
                
                int day = Integer.parseInt(dayStr);
                int month = Integer.parseInt(monthStr);
                int yearYY = Integer.parseInt(yearStr);
                
                // In NIK: female birth day digit is offset by +40
                if (day > 40) {
                    day -= 40;
                    rbPerempuan.setSelected(true);
                } else {
                    rbLaki.setSelected(true);
                }
                
                int currentYearYY = java.time.LocalDate.now().getYear() % 100;
                int year = (yearYY <= currentYearYY) ? (2000 + yearYY) : (1900 + yearYY);
                
                txtTanggalLahir.setText(String.format("%02d-%02d-%04d", day, month, year));
            } catch (Exception e) {
                txtTanggalLahir.setText("-");
            }
        }
    }

    private void validateTelepon() {
        String telp = txtTelepon.getText().trim();
        if (telp.isEmpty()) {
            lblTelpStatus.setText("No HP wajib angka (10-13 digit)");
            lblTelpStatus.setForeground(Color.RED);
            return;
        }
        if (!telp.matches("\\d+")) {
            lblTelpStatus.setText("No HP harus berupa angka!");
            lblTelpStatus.setForeground(Color.RED);
            return;
        }
        if (telp.length() < 10 || telp.length() > 13) {
            lblTelpStatus.setText("No HP wajib 10-13 digit [sekarang: " + telp.length() + "]");
            lblTelpStatus.setForeground(Color.RED);
        } else {
            lblTelpStatus.setText("No HP Valid ✓");
            lblTelpStatus.setForeground(new Color(16, 185, 129));
        }
    }
}





