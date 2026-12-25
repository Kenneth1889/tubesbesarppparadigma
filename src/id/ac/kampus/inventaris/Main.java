package id.ac.kampus.inventaris;

import id.ac.kampus.inventaris.service.AuthService;
import id.ac.kampus.inventaris.service.InventarisService;
import id.ac.kampus.inventaris.service.PeminjamanService;
import id.ac.kampus.inventaris.ui.LoginFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            AuthService authService = new AuthService();
            InventarisService inventarisService = new InventarisService();
            PeminjamanService peminjamanService = new PeminjamanService();
            new LoginFrame(authService, inventarisService, peminjamanService).setVisible(true);
        });
    }
}
