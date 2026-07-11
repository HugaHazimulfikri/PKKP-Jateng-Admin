package pkkp.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
import com.formdev.flatlaf.util.UIScale;

public class UserView extends JInternalFrame {
    private JTextField txtId, txtUsername, txtPassword, txtNama, txtCari;
    private JComboBox<String> cbRole;
    private JTable tblUser;
    private DefaultTableModel tabModel;
    private JButton btnSimpan, btnEdit, btnHapus, btnBersih;

    public UserView() {
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Kelola Data User");
        setSize(UIScale.scale(700), UIScale.scale(500));
        setClosable(true);
        setIconifiable(true);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        add(panel);

        JLabel lblTitle = new JLabel("MANAJEMEN PENGGUNA (USERS)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitle.setForeground(javax.swing.UIManager.getColor("Label.foreground"));
        lblTitle.setBounds(UIScale.scale(20), UIScale.scale(15), UIScale.scale(300), UIScale.scale(20));
        panel.add(lblTitle);

        // Form Labels & Inputs
        JLabel lblId = new JLabel("ID User:");
        lblId.setBounds(UIScale.scale(20), UIScale.scale(60), UIScale.scale(80), UIScale.scale(25));
        panel.add(lblId);

        txtId = new JTextField();
        txtId.setEditable(false);
        txtId.setBounds(UIScale.scale(110), UIScale.scale(60), UIScale.scale(150), UIScale.scale(25));
        panel.add(txtId);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(UIScale.scale(20), UIScale.scale(100), UIScale.scale(80), UIScale.scale(25));
        panel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(UIScale.scale(110), UIScale.scale(100), UIScale.scale(150), UIScale.scale(25));
        panel.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(UIScale.scale(20), UIScale.scale(140), UIScale.scale(80), UIScale.scale(25));
        panel.add(lblPassword);

        txtPassword = new JTextField();
        txtPassword.setBounds(UIScale.scale(110), UIScale.scale(140), UIScale.scale(150), UIScale.scale(25));
        panel.add(txtPassword);

        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(UIScale.scale(20), UIScale.scale(180), UIScale.scale(80), UIScale.scale(25));
        panel.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(UIScale.scale(110), UIScale.scale(180), UIScale.scale(150), UIScale.scale(25));
        panel.add(txtNama);

        JLabel lblRole = new JLabel("Role:");
        lblRole.setBounds(UIScale.scale(20), UIScale.scale(220), UIScale.scale(80), UIScale.scale(25));
        panel.add(lblRole);

        cbRole = new JComboBox<>(new String[]{"petugas", "admin"});
        cbRole.setBounds(UIScale.scale(110), UIScale.scale(220), UIScale.scale(150), UIScale.scale(25));
        panel.add(cbRole);

        // Buttons
        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(UIScale.scale(20), UIScale.scale(270), UIScale.scale(85), UIScale.scale(30));
        btnSimpan.setBackground(new Color(63, 136, 197));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.addActionListener(e -> simpanData());
        panel.add(btnSimpan);

        btnEdit = new JButton("Edit");
        btnEdit.setBounds(UIScale.scale(115), UIScale.scale(270), UIScale.scale(85), UIScale.scale(30));
        btnEdit.setBackground(new Color(244, 211, 94));
        btnEdit.setForeground(Color.BLACK);
        btnEdit.addActionListener(e -> editData());
        panel.add(btnEdit);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(UIScale.scale(20), UIScale.scale(315), UIScale.scale(85), UIScale.scale(30));
        btnHapus.setBackground(new Color(230, 57, 70));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.addActionListener(e -> hapusData());
        panel.add(btnHapus);

        btnBersih = new JButton("Bersih");
        btnBersih.setBounds(UIScale.scale(115), UIScale.scale(315), UIScale.scale(85), UIScale.scale(30));
        btnBersih.setBackground(new Color(224, 224, 224));
        btnBersih.addActionListener(e -> bersihForm());
        panel.add(btnBersih);

        // Table & Search
        JLabel lblCari = new JLabel("Cari Nama:");
        lblCari.setBounds(UIScale.scale(290), UIScale.scale(60), UIScale.scale(80), UIScale.scale(25));
        panel.add(lblCari);

        txtCari = new JTextField();
        txtCari.setBounds(UIScale.scale(370), UIScale.scale(60), UIScale.scale(200), UIScale.scale(25));
        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                loadData();
            }
        });
        panel.add(txtCari);

        // Set Table Model
        String[] header = {"ID", "Username", "Password", "Nama", "Role"};
        tabModel = new DefaultTableModel(null, header) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Table cells read-only
            }
        };

        tblUser = new JTable(tabModel);

        tblUser.getTableHeader().setReorderingAllowed(false);
        
        JScrollPane scrollTable = new JScrollPane(tblUser);
        scrollTable.setBounds(UIScale.scale(290), UIScale.scale(100), UIScale.scale(380), UIScale.scale(340));
        panel.add(scrollTable);

        tblUser.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblUser.getSelectedRow();
                if (row != -1) {
                    txtId.setText(tabModel.getValueAt(row, 0).toString());
                    txtUsername.setText(tabModel.getValueAt(row, 1).toString());
                    txtPassword.setText(tabModel.getValueAt(row, 2).toString());
                    txtNama.setText(tabModel.getValueAt(row, 3).toString());
                    cbRole.setSelectedItem(tabModel.getValueAt(row, 4).toString());
                }
            }
        });
    }

    private void loadData() {
        tabModel.setRowCount(0);
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String query = "SELECT * FROM users WHERE nama LIKE ? ORDER BY id DESC";
        try {
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, "%" + txtCari.getText().trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tabModel.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("nama"),
                    rs.getString("role")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }

    private void simpanData() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String nama = txtNama.getText().trim();
        String role = cbRole.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua input harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String sql = "INSERT INTO users (username, password, nama, role) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, nama);
            ps.setString(4, role);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Data User berhasil disimpan!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            bersihForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan (Username mungkin sudah digunakan): " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editData() {
        String idStr = txtId.getText().trim();
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String nama = txtNama.getText().trim();
        String role = cbRole.getSelectedItem().toString();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data user yang ingin diedit di tabel!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (username.isEmpty() || password.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua input harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String sql = "UPDATE users SET username = ?, password = ?, nama = ?, role = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, nama);
            ps.setString(4, role);
            ps.setInt(5, Integer.parseInt(idStr));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data User berhasil diperbarui!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            bersihForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengedit data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusData() {
        String idStr = txtId.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data user yang ingin dihapus di tabel!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus user ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String sql = "DELETE FROM users WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(idStr));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data User berhasil dihapus!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            bersihForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihForm() {
        txtId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtNama.setText("");
        cbRole.setSelectedIndex(0);
        tblUser.clearSelection();
    }
}





