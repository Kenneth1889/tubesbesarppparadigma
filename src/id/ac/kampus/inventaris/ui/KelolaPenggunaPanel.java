package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.*;
import id.ac.kampus.inventaris.service.AuthService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KelolaPenggunaPanel extends JPanel {
    private final AuthService authService;
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField txtUsername = new JTextField(10);
    private final JTextField txtPassword = new JTextField(10);
    private final JTextField txtNama = new JTextField(14);
    private final JComboBox<Role> cbRole = new JComboBox<>(Role.values());

    public KelolaPenggunaPanel(AuthService authService) {
        this.authService = authService;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        form.setBorder(BorderFactory.createTitledBorder("Tambah Pengguna Baru"));
        form.add(new JLabel("Username:")); form.add(txtUsername);
        form.add(new JLabel("Password:")); form.add(txtPassword);
        form.add(new JLabel("Nama:")); form.add(txtNama);
        form.add(new JLabel("Role:")); form.add(cbRole);
        JButton btnTambah = new JButton("Tambah");
        form.add(btnTambah);
        add(form, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID", "Username", "Nama Lengkap", "Role", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        JButton btnToggle = new JButton("Toggle Aktif/Nonaktif");
        JButton btnHapus = new JButton("Hapus Pengguna");
        bottom.add(btnToggle);
        bottom.add(btnHapus);
        add(bottom, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahPengguna());
        btnToggle.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                authService.toggleStatusAktif(tableModel.getValueAt(row, 0).toString());
                refreshTable();
            }
        });
        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String id = tableModel.getValueAt(row, 0).toString();
                int c = JOptionPane.showConfirmDialog(this, "Hapus pengguna " + id + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (c == JOptionPane.YES_OPTION) {
                    authService.deleteUser(id);
                    refreshTable();
                }
            }
        });

        refreshTable();
    }

    private void tambahPengguna() {
        String u = txtUsername.getText().trim();
        String p = txtPassword.getText().trim();
        String n = txtNama.getText().trim();
        if (u.isEmpty() || p.isEmpty() || n.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi.");
            return;
        }
        Role role = (Role) cbRole.getSelectedItem();
        String id = authService.generateUserId();
        User newUser = switch (role) {
            case ADMIN -> new Admin(id, u, p, n, true);
            case PETUGAS -> new Petugas(id, u, p, n, true, "NIP-" + id, "Petugas", "Pagi");
            case PEMINJAM -> new Peminjam(id, u, p, n, true, "NIM-" + id, "-", u + "@kampus.ac.id", "-");
        };
        authService.addUser(newUser);
        txtUsername.setText(""); txtPassword.setText(""); txtNama.setText("");
        refreshTable();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (User u : authService.getAllUsers()) {
            tableModel.addRow(new Object[]{
                    u.getIdUser(), u.getUsername(), u.getNamaLengkap(),
                    u.getRole().getLabel(), u.isStatusAktif() ? "Aktif" : "Nonaktif"
            });
        }
    }
}
