package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.Barang;
import id.ac.kampus.inventaris.model.Peminjam;
import id.ac.kampus.inventaris.service.InventarisService;
import id.ac.kampus.inventaris.service.PeminjamanService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class AjukanPeminjamanPanel extends JPanel {
    private final Peminjam peminjam;
    private final InventarisService inventarisService;
    private final PeminjamanService peminjamanService;
    private final Runnable onSubmitted;

    private final JComboBox<Barang> cbBarang = new JComboBox<>();
    private final JSpinner spJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JTextField txtTglPinjam = new JTextField(LocalDate.now().toString(), 12);
    private final JTextField txtTglKembali = new JTextField(LocalDate.now().plusDays(3).toString(), 12);
    private final JTextField txtKeperluan = new JTextField(25);
    private final JTextField txtCatatan = new JTextField(25);

    public AjukanPeminjamanPanel(Peminjam peminjam, InventarisService inventarisService,
                                 PeminjamanService peminjamanService, Runnable onSubmitted) {
        this.peminjam = peminjam;
        this.inventarisService = inventarisService;
        this.peminjamanService = peminjamanService;
        this.onSubmitted = onSubmitted;

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        initUI();
        refreshBarang();
    }

    private void initUI() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        addRow(gbc, row++, "Pilih Barang:", cbBarang);
        addRow(gbc, row++, "Jumlah Pinjam:", spJumlah);
        addRow(gbc, row++, "Tanggal Pinjam (YYYY-MM-DD):", txtTglPinjam);
        addRow(gbc, row++, "Tanggal Jatuh Tempo (YYYY-MM-DD):", txtTglKembali);
        addRow(gbc, row++, "Keperluan:", txtKeperluan);
        addRow(gbc, row++, "Catatan Item:", txtCatatan);

        JButton btnAjukan = new JButton("Ajukan Peminjaman");
        btnAjukan.setFont(new Font("SansSerif", Font.BOLD, 13));
        gbc.gridx = 1; gbc.gridy = row;
        add(btnAjukan, gbc);

        btnAjukan.addActionListener(e -> submit());
    }

    private void addRow(GridBagConstraints gbc, int row, String label, Component comp) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        add(comp, gbc);
    }

    public void refreshBarang() {
        cbBarang.removeAllItems();
        for (Barang b : inventarisService.getAllBarang()) {
            cbBarang.addItem(b);
        }
    }

    private void submit() {
        try {
            Barang barang = (Barang) cbBarang.getSelectedItem();
            int jumlah = (int) spJumlah.getValue();
            LocalDate tglPinjam = LocalDate.parse(txtTglPinjam.getText().trim());
            LocalDate tglKembali = LocalDate.parse(txtTglKembali.getText().trim());
            peminjamanService.ajukanPeminjaman(peminjam, barang, jumlah, tglPinjam, tglKembali,
                    txtKeperluan.getText(), txtCatatan.getText());
            JOptionPane.showMessageDialog(this,
                    "Pengajuan peminjaman berhasil dikirim (Status: Menunggu).",
                    "Berhasil", JOptionPane.INFORMATION_MESSAGE);
            txtKeperluan.setText("");
            txtCatatan.setText("");
            refreshBarang();
            if (onSubmitted != null) onSubmitted.run();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}
