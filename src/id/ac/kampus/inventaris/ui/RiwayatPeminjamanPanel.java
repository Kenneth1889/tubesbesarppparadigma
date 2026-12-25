package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.DetailPeminjaman;
import id.ac.kampus.inventaris.model.Peminjam;
import id.ac.kampus.inventaris.model.Peminjaman;
import id.ac.kampus.inventaris.service.PeminjamanService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class RiwayatPeminjamanPanel extends JPanel {
    private final Peminjam peminjam;
    private final PeminjamanService peminjamanService;
    private final DefaultTableModel tableModel;
    private final JLabel lblInfo = new JLabel();

    public RiwayatPeminjamanPanel(Peminjam peminjam, PeminjamanService peminjamanService) {
        this.peminjam = peminjam;
        this.peminjamanService = peminjamanService;

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel(new BorderLayout());
        top.add(lblInfo, BorderLayout.WEST);
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refreshTable());
        top.add(btnRefresh, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Barang", "Jumlah", "Tgl Pinjam", "Jatuh Tempo", "Keperluan", "Status", "Catatan"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refreshTable();
    }

    public void refreshTable() {
        List<Peminjaman> list = peminjamanService.getByPeminjam(peminjam);
        tableModel.setRowCount(0);
        if (list.isEmpty()) {
            lblInfo.setText("Belum ada riwayat peminjaman.");
            return;
        }
        lblInfo.setText("Total riwayat: " + list.size() + " pengajuan");
        for (Peminjaman p : list) {
            String barang = p.getDetails().stream()
                    .map(d -> d.getBarang().getNamaBarang())
                    .collect(Collectors.joining(", "));
            String jumlah = p.getDetails().stream()
                    .map(d -> String.valueOf(d.getJumlahPinjam()))
                    .collect(Collectors.joining(", "));
            String catatan = p.getAlasanPenolakan() != null ? "Ditolak: " + p.getAlasanPenolakan()
                    : p.getPengembalian() != null ? "Kembali: " + p.getPengembalian().getKondisiKembali().getLabel() : "-";
            tableModel.addRow(new Object[]{
                    p.getIdPeminjaman(),
                    barang,
                    jumlah,
                    p.getTanggalPinjam(),
                    p.getTanggalJatuhTempo(),
                    p.getKeperluan(),
                    p.getStatus().getLabel(),
                    catatan
            });
        }
    }
}
