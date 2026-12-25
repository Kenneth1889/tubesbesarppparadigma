package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.Barang;
import id.ac.kampus.inventaris.model.KategoriBarang;
import id.ac.kampus.inventaris.model.KondisiBarang;
import id.ac.kampus.inventaris.model.LokasiRuangan;
import id.ac.kampus.inventaris.service.InventarisService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MasterBarangPanel extends JPanel {
    private final InventarisService inventarisService;
    private final Runnable onDataChanged;
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField txtKode = new JTextField(10);
    private final JTextField txtNama = new JTextField(16);
    private final JSpinner spStok = new JSpinner(new SpinnerNumberModel(1, 0, 1000, 1));
    private final JComboBox<KondisiBarang> cbKondisi = new JComboBox<>(KondisiBarang.values());
    private final JComboBox<KategoriBarang> cbKategori = new JComboBox<>();
    private final JComboBox<LokasiRuangan> cbLokasi = new JComboBox<>();

    public MasterBarangPanel(InventarisService inventarisService, Runnable onDataChanged) {
        this.inventarisService = inventarisService;
        this.onDataChanged = onDataChanged;

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        form.setBorder(BorderFactory.createTitledBorder("Tambah Barang Baru"));
        form.add(new JLabel("Kode:"));
        form.add(txtKode);
        form.add(new JLabel("Nama:"));
        form.add(txtNama);
        form.add(new JLabel("Stok:"));
        form.add(spStok);
        form.add(new JLabel("Kondisi:"));
        form.add(cbKondisi);
        form.add(new JLabel("Kategori:"));
        form.add(cbKategori);
        form.add(new JLabel("Lokasi:"));
        form.add(cbLokasi);
        JButton btnTambah = new JButton("Tambah");
        form.add(btnTambah);
        add(form, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Kode", "Nama Barang", "Kategori", "Lokasi", "Stok Total", "Tersedia", "Kondisi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        JButton btnHapus = new JButton("Hapus Barang Terpilih");
        bottom.add(btnHapus);
        add(bottom, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahBarang());
        btnHapus.addActionListener(e -> hapusBarang());

        refreshCombos();
        refreshTable();
    }

    public void refreshCombos() {
        cbKategori.removeAllItems();
        for (KategoriBarang k : inventarisService.getAllKategori()) {
            cbKategori.addItem(k);
        }
        cbLokasi.removeAllItems();
        for (LokasiRuangan l : inventarisService.getAllLokasi()) {
            cbLokasi.addItem(l);
        }
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Barang b : inventarisService.getAllBarang()) {
            tableModel.addRow(new Object[]{
                    b.getIdBarang(),
                    b.getKodeBarang(),
                    b.getNamaBarang(),
                    b.getKategori().getNamaKategori(),
                    b.getLokasi().getNamaRuangan(),
                    b.getStokTotal(),
                    b.getStokTersedia(),
                    b.getKondisi().getLabel()
            });
        }
    }

    private void tambahBarang() {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        if (kode.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kode dan nama barang wajib diisi.");
            return;
        }
        int stok = (int) spStok.getValue();
        KondisiBarang kondisi = (KondisiBarang) cbKondisi.getSelectedItem();
        KategoriBarang kategori = (KategoriBarang) cbKategori.getSelectedItem();
        LokasiRuangan lokasi = (LokasiRuangan) cbLokasi.getSelectedItem();
        if (kategori == null || lokasi == null) {
            JOptionPane.showMessageDialog(this, "Kategori dan lokasi wajib dipilih.");
            return;
        }
        Barang b = new Barang(inventarisService.generateBarangId(), kode, nama, stok,
                kondisi == KondisiBarang.BAIK ? stok : 0, kondisi, kategori, lokasi);
        inventarisService.addBarang(b);
        txtKode.setText("");
        txtNama.setText("");
        refreshTable();
        if (onDataChanged != null) onDataChanged.run();
    }

    private void hapusBarang() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih barang yang ingin dihapus.");
            return;
        }
        String id = tableModel.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus barang " + id + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            inventarisService.deleteBarang(id);
            refreshTable();
            if (onDataChanged != null) onDataChanged.run();
        }
    }
}
