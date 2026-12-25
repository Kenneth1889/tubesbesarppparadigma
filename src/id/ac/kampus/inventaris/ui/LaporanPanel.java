package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.Barang;
import id.ac.kampus.inventaris.service.InventarisService;
import id.ac.kampus.inventaris.service.PeminjamanService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LaporanPanel extends JPanel {
    private final InventarisService inventarisService;
    private final PeminjamanService peminjamanService;
    private final JLabel lblRingkasan = new JLabel();
    private final DefaultTableModel rusakModel;

    public LaporanPanel(InventarisService inventarisService, PeminjamanService peminjamanService) {
        this.inventarisService = inventarisService;
        this.peminjamanService = peminjamanService;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel top = new JPanel(new BorderLayout());
        lblRingkasan.setFont(new Font("SansSerif", Font.BOLD, 14));
        JButton btnRefresh = new JButton("Refresh Laporan");
        btnRefresh.addActionListener(e -> refreshLaporan());
        top.add(lblRingkasan, BorderLayout.WEST);
        top.add(btnRefresh, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        rusakModel = new DefaultTableModel(new String[]{"Kode", "Nama Barang", "Lokasi", "Kondisi", "Stok Total"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(rusakModel);
        table.setRowHeight(24);
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Daftar Aset Rusak / Maintenance"));
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);
        add(tablePanel, BorderLayout.CENTER);

        refreshLaporan();
    }

    public void refreshLaporan() {
        int totalBarang = inventarisService.getAllBarang().size();
        int totalPeminjaman = peminjamanService.getAllPeminjaman().size();
        List<Barang> rusakList = inventarisService.getBarangRusakAtauMaintenance();

        lblRingkasan.setText(String.format("Total Jenis Barang: %d   |   Aset Rusak/Maintenance: %d   |   Total Transaksi Peminjaman: %d",
                totalBarang, rusakList.size(), totalPeminjaman));

        rusakModel.setRowCount(0);
        for (Barang b : rusakList) {
            rusakModel.addRow(new Object[]{
                    b.getKodeBarang(), b.getNamaBarang(), b.getLokasi().getNamaRuangan(),
                    b.getKondisi().getLabel(), b.getStokTotal()
            });
        }
    }
}
