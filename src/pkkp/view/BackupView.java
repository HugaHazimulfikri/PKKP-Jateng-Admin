package pkkp.view;

import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import com.formdev.flatlaf.util.UIScale;

public class BackupView extends JInternalFrame {
    private JButton btnBackup;
    private JButton btnRestore;
    private JButton btnKeluar;

    public BackupView() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Database Utility - Aplikasi PKKP");
        setSize(UIScale.scale(400), UIScale.scale(180));
        setClosable(true);
        setIconifiable(true);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(javax.swing.UIManager.getColor("Panel.background"));
        add(panel);

        JLabel lblTitle = new JLabel("UTILITY DATABASE PKKP JATENG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitle.setForeground(javax.swing.UIManager.getColor("Label.foreground"));
        lblTitle.setBounds(UIScale.scale(10), UIScale.scale(20), UIScale.scale(380), UIScale.scale(25));
        panel.add(lblTitle);

        btnBackup = new JButton("Backup");
        btnBackup.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBackup.setBackground(javax.swing.UIManager.getColor("Label.foreground"));
        btnBackup.setForeground(Color.WHITE);
        btnBackup.setBounds(UIScale.scale(35), UIScale.scale(75), UIScale.scale(100), UIScale.scale(32));
        btnBackup.addActionListener(e -> doBackup());
        panel.add(btnBackup);

        btnRestore = new JButton("Restore");
        btnRestore.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRestore.setBackground(new Color(63, 136, 197));
        btnRestore.setForeground(Color.WHITE);
        btnRestore.setBounds(UIScale.scale(145), UIScale.scale(75), UIScale.scale(100), UIScale.scale(32));
        btnRestore.addActionListener(e -> doRestore());
        panel.add(btnRestore);

        btnKeluar = new JButton("Keluar");
        btnKeluar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnKeluar.setBackground(new Color(224, 224, 224));
        btnKeluar.setForeground(Color.BLACK);
        btnKeluar.setBounds(UIScale.scale(255), UIScale.scale(75), UIScale.scale(100), UIScale.scale(32));
        btnKeluar.addActionListener(e -> this.dispose());
        panel.add(btnKeluar);
    }

    private void doBackup() {
        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
        fileChooser.setDialogTitle("Pilih Lokasi Simpan Backup Database");
        fileChooser.setSelectedFile(new java.io.File("backup_pkkp.sql"));
        javax.swing.filechooser.FileNameExtensionFilter filter = new javax.swing.filechooser.FileNameExtensionFilter("SQL Dump File (*.sql)", "sql");
        fileChooser.setFileFilter(filter);
        
        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            String path = fileToSave.getAbsolutePath();
            if (!path.toLowerCase().endsWith(".sql")) {
                fileToSave = new java.io.File(path + ".sql");
                path = fileToSave.getAbsolutePath();
            }
            
            String executeCmd = "C:/xampp/mysql/bin/mysqldump -uroot db_pkkp -r \"" + path.replace("\\", "/") + "\"";
            try {
                Process runtime = Runtime.getRuntime().exec(executeCmd);
                int processComplete = runtime.waitFor();
                if (processComplete == 0) {
                    JOptionPane.showMessageDialog(this, "Backup database db_pkkp sukses!\nBerkas disimpan di: " + path, "Backup Berhasil", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Proses backup gagal! Pastikan MySQL server aktif.", "Backup Gagal", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void doRestore() {
        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
        fileChooser.setDialogTitle("Pilih Berkas SQL untuk Memulihkan Database");
        javax.swing.filechooser.FileNameExtensionFilter filter = new javax.swing.filechooser.FileNameExtensionFilter("SQL Dump File (*.sql)", "sql");
        fileChooser.setFileFilter(filter);
        
        int userSelection = fileChooser.showOpenDialog(this);
        if (userSelection == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File fileToOpen = fileChooser.getSelectedFile();
            String path = fileToOpen.getAbsolutePath();
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Apakah Anda yakin ingin memulihkan database dari berkas:\n" + path + "\n\nTindakan ini akan menimpa data yang ada saat ini!",
                "Konfirmasi Restore Database", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                
            if (confirm == JOptionPane.YES_OPTION) {
                String executeCmd = "C:/xampp/mysql/bin/mysql -uroot db_pkkp -e \"source " + path.replace("\\", "/") + "\"";
                try {
                    Process runtime = Runtime.getRuntime().exec(executeCmd);
                    int processComplete = runtime.waitFor();
                    if (processComplete == 0) {
                        JOptionPane.showMessageDialog(this, "Restore database db_pkkp sukses!", "Restore Berhasil", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "Proses restore gagal! Pastikan format SQL benar dan MySQL aktif.", "Restore Gagal", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}





