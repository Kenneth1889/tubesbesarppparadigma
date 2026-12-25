package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.KondisiBarang;
import id.ac.kampus.inventaris.model.Peminjaman;
import id.ac.kampus.inventaris.model.Petugas;
import id.ac.kampus.inventaris.service.PeminjamanService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class VerifikasiPanel extends JPanel {
    private final Petugas petugas;
    private final PeminjamanService peminjamanService;
    private final Runnable onDataChanged;
    private final DefaultTableModel tableModel;
    private final JTable table;

    public VerifikasiPanel(Petugas petugas, PeminjamanService peminjamanService, Runnable onDataChanged) {
        this.petugas = petugas;
        this.peminjamanService = peminjamanService;
        this.onDataChanged = onDataChanged;

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Peminjam", "Barang", "Jumlah", "Tgl Pinjam", "Jatuh Tempo", "Keperluan", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        JButton btnSetujui = new JButton("Setujui");
        JButton btnTolak = new JButton("Tolak");
        JButton btnSerahTerima = new JButton("Serah Terima (Keluar)");
        JButton btnKembali = new JButton("Proses Pengembalian");
        JButton btnRefresh = new JButton("Refresh");
        actions.add(btnSetujui);
        actions.add(btnTolak);
        actions.add(btnSerahTerima);
        actions.add(btnKembali);
        actions.add(btnRefresh);
        add(actions, BorderLayout.SOUTH);

        btnSetujui.addActionListener(e -> handleAction("setujui"));
        btnTolak.addActionListener(e -> handleAction("tolak"));
        btnSerahTerima.addActionListener(e -> handleAction("serah"));
        btnKembali.addActionListener(e -> handleAction("kembali"));
        btnRefresh.addActionListener(e -> refreshTable());

        refreshTable();
    }

    public void refreshTable() {
        List<Peminjaman> list = peminjamanService.getAllPeminjaman();
        tableModel.setRowCount(0);
        for (Peminjaman p : list) {
            String barang = p.getDetails().stream()
                    .map(d -> d.getBarang().getNamaBarang())
                    .collect(Collectors.joining(", "));
            String jumlah = p.getDetails().stream()
                    .map(d -> String.valueOf(d.getJumlahPinjam()))
                    .collect(Collectors.joining(", "));
            tableModel.addRow(new Object[]{
                    p.getIdPeminjaman(),
                    p.getPeminjam().getNamaLengkap(),
                    barang,
                    jumlah,
                    p.getTanggalPinjam(),
                    p.getTanggalJatuhTempo(),
                    p.getKeperluan(),
                    p.getStatus().getLabel()
            });
        }
    }

    private void handleAction(String action) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih satu baris pengajuan terlebih dahulu.");
            return;
        }
        String id = tableModel.getValueAt(row, 0).toString();
        Peminjaman p = peminjamanService.getAllPeminjaman().stream()
                .filter(x -> x.getIdPeminjaman().equals(id))
                .findFirst().orElse(null);
        if (p == null) return;

        try {
            switch (action) {
                case "setujui" -> {
                    peminjamanService.setujuiPeminjaman(p);
                    JOptionPane.showMessageDialog(this, "Pengajuan disetujui. Siap untuk serah terima.");
                }
                case "tolak" -> {
                    String alasan = JOptionPane.showInputDialog(this, "Masukkan alasan penolakan:");
                    if (alasan == null) return;
                    peminjamanService.tolakPeminjaman(p, alasan);
                    JOptionPane.showMessageDialog(this, "Pengajuan ditolak.");
                }
                case "serah" -> {
                    peminjamanService.serahTerimaBarang(p);
                    JOptionPane.showMessageDialog(this, "Serah terima berhasil. Stok tersedia dikurangi & status menjadi Dipinjam.");
                }
                case "kembali" -> {
                    KondisiBarang kondisi = (KondisiBarang) JOptionPane.showInputDialog(
                            this, "Pilih kondisi barang saat dikembalikan:",
                            "Cek Kondisi Pengembalian", JOptionPane.QUESTION_MESSAGE,
                            null, KondisiBarang.values(), KondisiBarang.BAIK);
                    if (kondisi == null) return;
                    String catatan = JOptionPane.showInputDialog(this, "Catatan pengembalian (opsional):");
                    peminjamanService.prosesPengembalian(p, petugas, kondisi, catatan == null ? "" : catatan);
                    JOptionPane.showMessageDialog(this, "Pengembalian berhasil dicatat (Status: Selesai).");
                }
            }
            refreshTable();
            if (onDataChanged != null) onDataChanged.run();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal Memproses", JOptionPane.ERROR_MESSAGE);
        }
    }
}
