package pkkp;

import javax.swing.SwingUtilities;
import pkkp.view.LoginView;

public class Main {
    public static void main(String[] args) {
        // Auto scale UI for all Java versions on High-DPI screens
        try {
            int dpi = getWindowsAppliedDPI();
            if (dpi <= 96) {
                // Fallback to screen resolution check
                java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
                if (screenSize.width >= 2560) {
                    dpi = 144; // 150% scaling
                } else if (screenSize.width >= 1920) {
                    dpi = 120; // 125% scaling
                }
            }
            float scale = dpi / 96.0f;
            // For screens >= 1920 width, enforce at least 1.35x scale to make it look large and modern
            java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
            if (screenSize.width >= 1920 && scale < 1.35f) {
                scale = 1.35f;
            }
            System.setProperty("flatlaf.uiScale", String.valueOf(scale));
        } catch (Exception e) {
            // Ignore
        }

        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
            // Set global UI defaults for FlatLaf to instantly make components look rounded and modern
            javax.swing.UIManager.put("Button.arc", 999); // fully round buttons
            javax.swing.UIManager.put("Component.arc", 8); // rounded comboboxes & checkboxes
            javax.swing.UIManager.put("TextComponent.arc", 8); // rounded text fields
            javax.swing.UIManager.put("ScrollBar.thumbArc", 999);
            javax.swing.UIManager.put("Table.rowHeight", 24);
            javax.swing.UIManager.put("Table.showHorizontalLines", true);
            javax.swing.UIManager.put("Table.showVerticalLines", false);
            javax.swing.UIManager.put("Table.intercellSpacing", new java.awt.Dimension(0, 1));
        } catch (Exception ex) {
            System.err.println("Gagal mengatur Look and Feel FlatLaf: " + ex.getMessage());
            try {
                javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // Jalankan LoginView di Event Dispatch Thread (EDT) Swing
        SwingUtilities.invokeLater(() -> {
            new LoginView().setVisible(true);
        });
    }

    private static int getWindowsAppliedDPI() {
        try {
            Process process = Runtime.getRuntime().exec("reg query \"HKCU\\Control Panel\\Desktop\\WindowMetrics\" /v AppliedDPI");
            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("AppliedDPI")) {
                    String[] parts = line.split("\\s+");
                    for (String part : parts) {
                        if (part.startsWith("0x")) {
                            return Integer.parseInt(part.substring(2), 16);
                        } else {
                            try {
                                return Integer.parseInt(part);
                            } catch (NumberFormatException e) {
                                // continue
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            // Ignore and fallback
        }
        return 96;
    }
}
