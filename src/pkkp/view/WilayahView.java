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
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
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

public class WilayahView extends JInternalFrame {
    // Tab Kabupaten
    private JTextField txtKabId, txtKabNama;
    private JTable tblKab;
    private DefaultTableModel modelKab;

    // Tab Kecamatan
    private JTextField txtKecId, txtKecNama;
    private JComboBox<ComboItem> cbKecKab;
    private JTable tblKec;
    private DefaultTableModel modelKec;

    // Tab Kelurahan
    private JTextField txtKelId, txtKelNama;
    private JComboBox<ComboItem> cbKelKab, cbKelKec;
    private JTable tblKel;
    private DefaultTableModel modelKel;

    // Item untuk Combobox Custom agar menyimpan ID dan Label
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

    public WilayahView() {
        initComponents();
        loadAll();
    }

    private void initComponents() {
        setTitle("Kelola Data Wilayah");
        setSize(750, 530);
        setClosable(true);
        setIconifiable(true);
        setResizable(true);
        setMaximizable(true);

        JTabbedPane tabbedPane = new JTabbedPane();
        add(tabbedPane, BorderLayout.CENTER);

        // ==========================================
        // TAB KABUPATEN
        // ==========================================
        JPanel panKab = new JPanel(new BorderLayout(10, 10));
        panKab.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        panKab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel leftKab = new JPanel(null);
        leftKab.setPreferredSize(new Dimension(250, 400));
        leftKab.setBackground(javax.swing.UIManager.getColor("Panel.background"));

        JLabel lblKabTitle = new JLabel("DATA MASTER KABUPATEN / KOTA");
        lblKabTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblKabTitle.setBounds(15, 15, 230, 20);
        leftKab.add(lblKabTitle);

        JLabel lblKabId = new JLabel("ID Kab:");
        lblKabId.setVisible(false);
        txtKabId = new JTextField();
        txtKabId.setVisible(false);

        JLabel lblKabNama = new JLabel("Nama Kab:");
        lblKabNama.setBounds(15, 60, 80, 25);
        leftKab.add(lblKabNama);
        txtKabNama = new JTextField();
        txtKabNama.setBounds(100, 60, 140, 25);
        leftKab.add(txtKabNama);

        JButton btnKabSave = new JButton("Simpan");
        btnKabSave.setBounds(15, 110, 80, 30);
        btnKabSave.setBackground(new Color(63, 136, 197));
        btnKabSave.setForeground(Color.WHITE);
        btnKabSave.addActionListener(e -> saveKab());
        leftKab.add(btnKabSave);

        JButton btnKabDel = new JButton("Hapus");
        btnKabDel.setBounds(105, 110, 80, 30);
        btnKabDel.setBackground(new Color(230, 57, 70));
        btnKabDel.setForeground(Color.WHITE);
        btnKabDel.addActionListener(e -> deleteKab());
        leftKab.add(btnKabDel);

        JButton btnKabClear = new JButton("Bersih");
        btnKabClear.setBounds(15, 155, 80, 30);
        btnKabClear.addActionListener(e -> clearKab());
        leftKab.add(btnKabClear);

        panKab.add(leftKab, BorderLayout.WEST);

        modelKab = new DefaultTableModel(null, new String[]{"ID", "Nama Kabupaten"});
        tblKab = new JTable(modelKab);
        tblKab.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrKab = new JScrollPane(tblKab);
        panKab.add(scrKab, BorderLayout.CENTER);

        tblKab.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblKab.getSelectedRow();
                if(r != -1) {
                    txtKabId.setText(modelKab.getValueAt(r, 0).toString());
                    txtKabNama.setText(modelKab.getValueAt(r, 1).toString());
                }
            }
        });

        tabbedPane.addTab("Kabupaten / Kota", panKab);

        // ==========================================
        // TAB KECAMATAN
        // ==========================================
        JPanel panKec = new JPanel(new BorderLayout(10, 10));
        panKec.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        panKec.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel leftKec = new JPanel(null);
        leftKec.setPreferredSize(new Dimension(250, 400));
        leftKec.setBackground(javax.swing.UIManager.getColor("Panel.background"));

        JLabel lblKecTitle = new JLabel("DATA MASTER KECAMATAN");
        lblKecTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblKecTitle.setBounds(15, 15, 230, 20);
        leftKec.add(lblKecTitle);

        JLabel lblKecId = new JLabel("ID Kec:");
        lblKecId.setVisible(false);
        txtKecId = new JTextField();
        txtKecId.setVisible(false);

        JLabel lblKecKab = new JLabel("Kabupaten:");
        lblKecKab.setBounds(15, 60, 80, 25);
        leftKec.add(lblKecKab);
        cbKecKab = new JComboBox<>();
        cbKecKab.setBounds(100, 60, 140, 25);
        leftKec.add(cbKecKab);

        JLabel lblKecNama = new JLabel("Nama Kec:");
        lblKecNama.setBounds(15, 100, 80, 25);
        leftKec.add(lblKecNama);
        txtKecNama = new JTextField();
        txtKecNama.setBounds(100, 100, 140, 25);
        leftKec.add(txtKecNama);

        JButton btnKecSave = new JButton("Simpan");
        btnKecSave.setBounds(15, 150, 80, 30);
        btnKecSave.setBackground(new Color(63, 136, 197));
        btnKecSave.setForeground(Color.WHITE);
        btnKecSave.addActionListener(e -> saveKec());
        leftKec.add(btnKecSave);

        JButton btnKecDel = new JButton("Hapus");
        btnKecDel.setBounds(105, 150, 80, 30);
        btnKecDel.setBackground(new Color(230, 57, 70));
        btnKecDel.setForeground(Color.WHITE);
        btnKecDel.addActionListener(e -> deleteKec());
        leftKec.add(btnKecDel);

        JButton btnKecClear = new JButton("Bersih");
        btnKecClear.setBounds(15, 195, 80, 30);
        btnKecClear.addActionListener(e -> clearKec());
        leftKec.add(btnKecClear);

        panKec.add(leftKec, BorderLayout.WEST);

        modelKec = new DefaultTableModel(null, new String[]{"ID Kec", "Kabupaten", "Kecamatan"});
        tblKec = new JTable(modelKec);
        tblKec.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrKec = new JScrollPane(tblKec);
        panKec.add(scrKec, BorderLayout.CENTER);

        tblKec.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblKec.getSelectedRow();
                if(r != -1) {
                    txtKecId.setText(modelKec.getValueAt(r, 0).toString());
                    txtKecNama.setText(modelKec.getValueAt(r, 2).toString());
                    String kabName = modelKec.getValueAt(r, 1).toString();
                    setSelectedComboByName(cbKecKab, kabName);
                }
            }
        });

        tabbedPane.addTab("Kecamatan", panKec);

        // ==========================================
        // TAB KELURAHAN
        // ==========================================
        JPanel panKel = new JPanel(new BorderLayout(10, 10));
        panKel.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        panKel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel leftKel = new JPanel(null);
        leftKel.setPreferredSize(new Dimension(250, 400));
        leftKel.setBackground(javax.swing.UIManager.getColor("Panel.background"));

        JLabel lblKelTitle = new JLabel("DATA MASTER KELURAHAN / DESA");
        lblKelTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblKelTitle.setBounds(15, 15, 230, 20);
        leftKel.add(lblKelTitle);

        JLabel lblKelId = new JLabel("ID Kel:");
        lblKelId.setVisible(false);
        txtKelId = new JTextField();
        txtKelId.setVisible(false);

        JLabel lblKelKab = new JLabel("Kabupaten:");
        lblKelKab.setBounds(15, 60, 80, 25);
        leftKel.add(lblKelKab);
        cbKelKab = new JComboBox<>();
        cbKelKab.setBounds(100, 60, 140, 25);
        cbKelKab.addActionListener(e -> updateKelKecCombo());
        leftKel.add(cbKelKab);

        JLabel lblKelKec = new JLabel("Kecamatan:");
        lblKelKec.setBounds(15, 100, 80, 25);
        leftKel.add(lblKelKec);
        cbKelKec = new JComboBox<>();
        cbKelKec.setBounds(100, 100, 140, 25);
        leftKel.add(cbKelKec);

        JLabel lblKelNama = new JLabel("Kelurahan:");
        lblKelNama.setBounds(15, 140, 80, 25);
        leftKel.add(lblKelNama);
        txtKelNama = new JTextField();
        txtKelNama.setBounds(100, 140, 140, 25);
        leftKel.add(txtKelNama);

        JButton btnKelSave = new JButton("Simpan");
        btnKelSave.setBounds(15, 190, 80, 30);
        btnKelSave.setBackground(new Color(63, 136, 197));
        btnKelSave.setForeground(Color.WHITE);
        btnKelSave.addActionListener(e -> saveKel());
        leftKel.add(btnKelSave);

        JButton btnKelDel = new JButton("Hapus");
        btnKelDel.setBounds(105, 190, 80, 30);
        btnKelDel.setBackground(new Color(230, 57, 70));
        btnKelDel.setForeground(Color.WHITE);
        btnKelDel.addActionListener(e -> deleteKel());
        leftKel.add(btnKelDel);

        JButton btnKelClear = new JButton("Bersih");
        btnKelClear.setBounds(15, 235, 80, 30);
        btnKelClear.addActionListener(e -> clearKel());
        leftKel.add(btnKelClear);

        panKel.add(leftKel, BorderLayout.WEST);

        modelKel = new DefaultTableModel(null, new String[]{"ID Kel", "Kabupaten", "Kecamatan", "Kelurahan / Desa"});
        tblKel = new JTable(modelKel);
        tblKel.getTableHeader().setReorderingAllowed(false);
                
        JScrollPane scrKel = new JScrollPane(tblKel);
        panKel.add(scrKel, BorderLayout.CENTER);

        tblKel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblKel.getSelectedRow();
                if(r != -1) {
                    txtKelId.setText(modelKel.getValueAt(r, 0).toString());
                    txtKelNama.setText(modelKel.getValueAt(r, 3).toString());
                    
                    String kabName = modelKel.getValueAt(r, 1).toString();
                    String kecName = modelKel.getValueAt(r, 2).toString();
                    
                    setSelectedComboByName(cbKelKab, kabName);
                    updateKelKecCombo();
                    setSelectedComboByName(cbKelKec, kecName);
                }
            }
        });

        tabbedPane.addTab("Kelurahan / Desa", panKel);
    }

    private void loadAll() {
        loadKabData();
        loadKecData();
        loadKelData();
        loadKabCombos();
    }

    private void setSelectedComboByName(JComboBox<ComboItem> cb, String name) {
        for (int i = 0; i < cb.getItemCount(); i++) {
            if (cb.getItemAt(i).name.equalsIgnoreCase(name)) {
                cb.setSelectedIndex(i);
                break;
            }
        }
    }

    // ==========================================
    // LOGIKA KABUPATEN
    // ==========================================
    private void loadKabData() {
        modelKab.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM kabupaten_kota ORDER BY id DESC");
            while (rs.next()) {
                modelKab.addRow(new Object[]{rs.getInt("id"), rs.getString("nama_kabupaten")});
            }
        } catch (SQLException e) {
            System.err.println("Error Kab: " + e.getMessage());
        }
    }

    private void saveKab() {
        String nama = txtKabNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Kabupaten tidak boleh kosong!");
            return;
        }
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String idStr = txtKabId.getText().trim();
        String sql = idStr.isEmpty() ? 
                     "INSERT INTO kabupaten_kota (nama_kabupaten) VALUES (?)" :
                     "UPDATE kabupaten_kota SET nama_kabupaten = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            if (!idStr.isEmpty()) ps.setInt(2, Integer.parseInt(idStr));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Kabupaten berhasil disimpan!");
            loadAll();
            clearKab();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage());
        }
    }

    private void deleteKab() {
        String idStr = txtKabId.getText().trim();
        if (idStr.isEmpty()) return;
        int conf = JOptionPane.showConfirmDialog(this, "Menghapus kabupaten juga akan menghapus kecamatan dan kelurahan di bawahnya. Yakin?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM kabupaten_kota WHERE id = ?");
            ps.setInt(1, Integer.parseInt(idStr));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Kabupaten berhasil dihapus!");
            loadAll();
            clearKab();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
        }
    }

    private void clearKab() {
        txtKabId.setText("");
        txtKabNama.setText("");
        tblKab.clearSelection();
    }

    // ==========================================
    // LOGIKA KECAMATAN
    // ==========================================
    private void loadKecData() {
        modelKec.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        try {
            java.sql.Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT k.id, kb.nama_kabupaten, k.nama_kecamatan FROM kecamatan k JOIN kabupaten_kota kb ON k.id_kabupaten = kb.id ORDER BY k.id DESC");
            while (rs.next()) {
                modelKec.addRow(new Object[]{rs.getInt("id"), rs.getString("nama_kabupaten"), rs.getString("nama_kecamatan")});
            }
        } catch (SQLException e) {
            System.err.println("Error Kec: " + e.getMessage());
        }
    }

    private void loadKabCombos() {
        cbKecKab.removeAllItems();
        cbKelKab.removeAllItems();
        Connection conn = DBConnection.getConnection();
        try {
            java.sql.Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM kabupaten_kota ORDER BY nama_kabupaten ASC");
            while (rs.next()) {
                ComboItem item = new ComboItem(rs.getInt("id"), rs.getString("nama_kabupaten"));
                cbKecKab.addItem(item);
                cbKelKab.addItem(item);
            }
        } catch (SQLException e) {
            System.err.println("Error combo: " + e.getMessage());
        }
    }

    private void saveKec() {
        String nama = txtKecNama.getText().trim();
        ComboItem kab = (ComboItem) cbKecKab.getSelectedItem();
        if (nama.isEmpty() || kab == null) {
            JOptionPane.showMessageDialog(this, "Kabupaten dan Nama Kecamatan harus diisi!");
            return;
        }

        Connection conn = DBConnection.getConnection();
        String idStr = txtKecId.getText().trim();
        String sql = idStr.isEmpty() ? 
                     "INSERT INTO kecamatan (id_kabupaten, nama_kecamatan) VALUES (?, ?)" :
                     "UPDATE kecamatan SET id_kabupaten = ?, nama_kecamatan = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, kab.id);
            ps.setString(2, nama);
            if (!idStr.isEmpty()) ps.setInt(3, Integer.parseInt(idStr));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Kecamatan berhasil disimpan!");
            loadAll();
            clearKec();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage());
        }
    }

    private void deleteKec() {
        String idStr = txtKecId.getText().trim();
        if (idStr.isEmpty()) return;
        int conf = JOptionPane.showConfirmDialog(this, "Menghapus kecamatan juga akan menghapus kelurahan di bawahnya. Yakin?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM kecamatan WHERE id = ?");
            ps.setInt(1, Integer.parseInt(idStr));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Kecamatan berhasil dihapus!");
            loadAll();
            clearKec();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
        }
    }

    private void clearKec() {
        txtKecId.setText("");
        txtKecNama.setText("");
        if (cbKecKab.getItemCount() > 0) cbKecKab.setSelectedIndex(0);
        tblKec.clearSelection();
    }

    // ==========================================
    // LOGIKA KELURAHAN
    // ==========================================
    private void loadKelData() {
        modelKel.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        try {
            java.sql.Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT kl.id, kb.nama_kabupaten, kc.nama_kecamatan, kl.nama_kelurahan " +
                                          "FROM kelurahan kl " +
                                          "JOIN kecamatan kc ON kl.id_kecamatan = kc.id " +
                                          "JOIN kabupaten_kota kb ON kc.id_kabupaten = kb.id ORDER BY kl.id DESC");
            while (rs.next()) {
                modelKel.addRow(new Object[]{
                    rs.getInt("id"), 
                    rs.getString("nama_kabupaten"), 
                    rs.getString("nama_kecamatan"), 
                    rs.getString("nama_kelurahan")
                });
            }
        } catch (SQLException e) {
            System.err.println("Error Kel: " + e.getMessage());
        }
    }

    private void updateKelKecCombo() {
        cbKelKec.removeAllItems();
        ComboItem kab = (ComboItem) cbKelKab.getSelectedItem();
        if (kab == null) return;

        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM kecamatan WHERE id_kabupaten = ? ORDER BY nama_kecamatan ASC");
            ps.setInt(1, kab.id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                cbKelKec.addItem(new ComboItem(rs.getInt("id"), rs.getString("nama_kecamatan")));
            }
        } catch (SQLException e) {
            System.err.println("Error update combo kec: " + e.getMessage());
        }
    }

    private void saveKel() {
        String nama = txtKelNama.getText().trim();
        ComboItem kec = (ComboItem) cbKelKec.getSelectedItem();
        if (nama.isEmpty() || kec == null) {
            JOptionPane.showMessageDialog(this, "Kelurahan dan Kecamatan harus diisi!");
            return;
        }

        Connection conn = DBConnection.getConnection();
        String idStr = txtKelId.getText().trim();
        String sql = idStr.isEmpty() ? 
                     "INSERT INTO kelurahan (id_kecamatan, nama_kelurahan) VALUES (?, ?)" :
                     "UPDATE kelurahan SET id_kecamatan = ?, nama_kelurahan = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, kec.id);
            ps.setString(2, nama);
            if (!idStr.isEmpty()) ps.setInt(3, Integer.parseInt(idStr));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Kelurahan berhasil disimpan!");
            loadAll();
            clearKel();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage());
        }
    }

    private void deleteKel() {
        String idStr = txtKelId.getText().trim();
        if (idStr.isEmpty()) return;
        int conf = JOptionPane.showConfirmDialog(this, "Hapus Kelurahan/Desa ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        Connection conn = DBConnection.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM kelurahan WHERE id = ?");
            ps.setInt(1, Integer.parseInt(idStr));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Kelurahan berhasil dihapus!");
            loadAll();
            clearKel();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus: " + e.getMessage());
        }
    }

    private void clearKel() {
        txtKelId.setText("");
        txtKelNama.setText("");
        if (cbKelKab.getItemCount() > 0) cbKelKab.setSelectedIndex(0);
        updateKelKecCombo();
        tblKel.clearSelection();
    }
}





