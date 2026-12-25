package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.KategoriBarang;
import id.ac.kampus.inventaris.model.LokasiRuangan;
import id.ac.kampus.inventaris.service.InventarisService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MasterKategoriLokasiPanel extends JPanel {
    private final InventarisService inventarisService;
    private final Runnable onDataChanged;
    private final DefaultTableModel katModel;
    private final DefaultTableModel lokModel;

    public MasterKategoriLokasiPanel(InventarisService inventarisService, Runnable onDataChanged) {
        this.inventarisService = inventarisService;
        this.onDataChanged = onDataChanged;
        setLayout(new GridLayout(1, 2, 12, 12));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Kategori panel
        JPanel katPanel = new JPanel(new BorderLayout(6, 6));
        katPanel.setBorder(BorderFactory.createTitledBorder("Kategori Barang"));
        katModel = new DefaultTableModel(new String[]{"ID", "Nama Kategori", "Deskripsi"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable katTable = new JTable(katModel);
        katPanel.add(new JScrollPane(katTable), BorderLayout.CENTER);
        JPanel katForm = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtKatNama = new JTextField(10);
        JTextField txtKatDesk = new JTextField(12);
        JButton btnAddKat = new JButton("Tambah");
        JButton btnDelKat = new JButton("Hapus");
        katForm.add(new JLabel("Nama:")); katForm.add(txtKatNama);
        katForm.add(new JLabel("Desk:")); katForm.add(txtKatDesk);
        katForm.add(btnAddKat); katForm.add(btnDelKat);
        katPanel.add(katForm, BorderLayout.SOUTH);

        btnAddKat.addActionListener(e -> {
            if (txtKatNama.getText().trim().isEmpty()) return;
            inventarisService.addKategori(new KategoriBarang(
                    inventarisService.generateKategoriId(), txtKatNama.getText().trim(), txtKatDesk.getText().trim()));
            txtKatNama.setText(""); txtKatDesk.setText("");
            refreshTables();
            if (onDataChanged != null) onDataChanged.run();
        });
        btnDelKat.addActionListener(e -> {
            int row = katTable.getSelectedRow();
            if (row >= 0) {
                inventarisService.deleteKategori(katModel.getValueAt(row, 0).toString());
                refreshTables();
                if (onDataChanged != null) onDataChanged.run();
            }
        });

        // Lokasi panel
        JPanel lokPanel = new JPanel(new BorderLayout(6, 6));
        lokPanel.setBorder(BorderFactory.createTitledBorder("Lokasi Ruangan"));
        lokModel = new DefaultTableModel(new String[]{"ID", "Kode", "Ruangan", "Gedung"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable lokTable = new JTable(lokModel);
        lokPanel.add(new JScrollPane(lokTable), BorderLayout.CENTER);
        JPanel lokForm = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtKode = new JTextField(6);
        JTextField txtRuang = new JTextField(10);
        JTextField txtGedung = new JTextField(8);
        JButton btnAddLok = new JButton("Tambah");
        JButton btnDelLok = new JButton("Hapus");
        lokForm.add(new JLabel("Kode:")); lokForm.add(txtKode);
        lokForm.add(new JLabel("Ruang:")); lokForm.add(txtRuang);
        lokForm.add(new JLabel("Gedung:")); lokForm.add(txtGedung);
        lokForm.add(btnAddLok); lokForm.add(btnDelLok);
        lokPanel.add(lokForm, BorderLayout.SOUTH);

        btnAddLok.addActionListener(e -> {
            if (txtRuang.getText().trim().isEmpty()) return;
            inventarisService.addLokasi(new LokasiRuangan(
                    inventarisService.generateLokasiId(), txtKode.getText().trim(),
                    txtRuang.getText().trim(), txtGedung.getText().trim()));
            txtKode.setText(""); txtRuang.setText(""); txtGedung.setText("");
            refreshTables();
            if (onDataChanged != null) onDataChanged.run();
        });
        btnDelLok.addActionListener(e -> {
            int row = lokTable.getSelectedRow();
            if (row >= 0) {
                inventarisService.deleteLokasi(lokModel.getValueAt(row, 0).toString());
                refreshTables();
                if (onDataChanged != null) onDataChanged.run();
            }
        });

        add(katPanel);
        add(lokPanel);
        refreshTables();
    }

    public void refreshTables() {
        katModel.setRowCount(0);
        for (KategoriBarang k : inventarisService.getAllKategori()) {
            katModel.addRow(new Object[]{k.getIdKategori(), k.getNamaKategori(), k.getDeskripsi()});
        }
        lokModel.setRowCount(0);
        for (LokasiRuangan l : inventarisService.getAllLokasi()) {
            lokModel.addRow(new Object[]{l.getIdLokasi(), l.getKodeRuangan(), l.getNamaRuangan(), l.getGedung()});
        }
    }
}
