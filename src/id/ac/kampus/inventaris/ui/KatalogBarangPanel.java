package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.Barang;
import id.ac.kampus.inventaris.model.KategoriBarang;
import id.ac.kampus.inventaris.model.LokasiRuangan;
import id.ac.kampus.inventaris.service.InventarisService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KatalogBarangPanel extends JPanel {
    private final InventarisService inventarisService;
    private final JTextField txtKeyword = new JTextField(16);
    private final JComboBox<Object> cbKategori = new JComboBox<>();
    private final JComboBox<Object> cbLokasi = new JComboBox<>();
    private final DefaultTableModel tableModel;

    public KatalogBarangPanel(InventarisService inventarisService) {
        this.inventarisService = inventarisService;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filterPanel.add(new JLabel("Cari:"));
        filterPanel.add(txtKeyword);
        filterPanel.add(new JLabel("Kategori:"));
        filterPanel.add(cbKategori);
        filterPanel.add(new JLabel("Lokasi:"));
        filterPanel.add(cbLokasi);
        JButton btnFilter = new JButton("Filter");
        JButton btnReset = new JButton("Reset");
        filterPanel.add(btnFilter);
        filterPanel.add(btnReset);
        add(filterPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"Kode", "Nama Barang", "Kategori", "Lokasi", "Stok Total", "Tersedia", "Kondisi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnFilter.addActionListener(e -> refreshTable());
        btnReset.addActionListener(e -> {
            txtKeyword.setText("");
            cbKategori.setSelectedIndex(0);
            cbLokasi.setSelectedIndex(0);
            refreshTable();
        });

        loadFilters();
        refreshTable();
    }

    private void loadFilters() {
        cbKategori.removeAllItems();
        cbKategori.addItem("Semua Kategori");
        for (KategoriBarang k : inventarisService.getAllKategori()) {
            cbKategori.addItem(k);
        }

        cbLokasi.removeAllItems();
        cbLokasi.addItem("Semua Lokasi");
        for (LokasiRuangan l : inventarisService.getAllLokasi()) {
            cbLokasi.addItem(l);
        }
    }

    public void refreshTable() {
        KategoriBarang kat = cbKategori.getSelectedItem() instanceof KategoriBarang k ? k : null;
        LokasiRuangan lok = cbLokasi.getSelectedItem() instanceof LokasiRuangan l ? l : null;
        List<Barang> list = inventarisService.searchBarang(txtKeyword.getText(), kat, lok);

        tableModel.setRowCount(0);
        for (Barang b : list) {
            tableModel.addRow(new Object[]{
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
}
