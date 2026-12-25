package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.Peminjam;
import id.ac.kampus.inventaris.model.Petugas;
import id.ac.kampus.inventaris.model.Role;
import id.ac.kampus.inventaris.model.User;
import id.ac.kampus.inventaris.service.AuthService;
import id.ac.kampus.inventaris.service.InventarisService;
import id.ac.kampus.inventaris.service.PeminjamanService;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final User currentUser;
    private final AuthService authService;
    private final InventarisService inventarisService;
    private final PeminjamanService peminjamanService;

    public MainFrame(User currentUser, AuthService authService,
                     InventarisService inventarisService, PeminjamanService peminjamanService) {
        this.currentUser = currentUser;
        this.authService = authService;
        this.inventarisService = inventarisService;
        this.peminjamanService = peminjamanService;

        setTitle(currentUser.getDashboardTitle());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 620);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(4, 8, 8, 8));
        JLabel lblWelcome = new JLabel("Selamat datang, " + currentUser.getNamaLengkap()
                + "  [" + currentUser.getRole().getLabel() + "]");
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 15));
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            authService.logout();
            dispose();
            new LoginFrame(authService, inventarisService, peminjamanService).setVisible(true);
        });
        header.add(lblWelcome, BorderLayout.WEST);
        header.add(btnLogout, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        // Tabs based on Role (Polymorphic dashboard)
        JTabbedPane tabs = new JTabbedPane();
        Role role = currentUser.getRole();

        if (role == Role.PEMINJAM && currentUser instanceof Peminjam peminjam) {
            RiwayatPeminjamanPanel riwayatPanel = new RiwayatPeminjamanPanel(peminjam, peminjamanService);
            KatalogBarangPanel katalogPanel = new KatalogBarangPanel(inventarisService);
            AjukanPeminjamanPanel ajukanPanel = new AjukanPeminjamanPanel(peminjam, inventarisService, peminjamanService, () -> {
                katalogPanel.refreshTable();
                riwayatPanel.refreshTable();
            });
            tabs.addTab("Katalog Barang", katalogPanel);
            tabs.addTab("Ajukan Peminjaman", ajukanPanel);
            tabs.addTab("Riwayat Peminjaman", riwayatPanel);
        } else if (role == Role.PETUGAS && currentUser instanceof Petugas petugas) {
            KatalogBarangPanel katalogPanel = new KatalogBarangPanel(inventarisService);
            VerifikasiPanel verifikasiPanel = new VerifikasiPanel(petugas, peminjamanService, katalogPanel::refreshTable);
            tabs.addTab("Verifikasi & Pengembalian", verifikasiPanel);
            tabs.addTab("Katalog Barang", katalogPanel);
        } else if (role == Role.ADMIN) {
            LaporanPanel laporanPanel = new LaporanPanel(inventarisService, peminjamanService);
            MasterBarangPanel masterBarangPanel = new MasterBarangPanel(inventarisService, laporanPanel::refreshLaporan);
            MasterKategoriLokasiPanel katLokPanel = new MasterKategoriLokasiPanel(inventarisService, () -> {
                masterBarangPanel.refreshCombos();
                laporanPanel.refreshLaporan();
            });
            KelolaPenggunaPanel penggunaPanel = new KelolaPenggunaPanel(authService);
            tabs.addTab("Master Barang", masterBarangPanel);
            tabs.addTab("Kategori & Lokasi", katLokPanel);
            tabs.addTab("Kelola Pengguna", penggunaPanel);
            tabs.addTab("Laporan Inventaris", laporanPanel);
        }

        root.add(tabs, BorderLayout.CENTER);
        setContentPane(root);
    }
}
