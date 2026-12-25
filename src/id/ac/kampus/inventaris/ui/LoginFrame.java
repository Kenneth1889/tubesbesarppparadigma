package id.ac.kampus.inventaris.ui;

import id.ac.kampus.inventaris.model.User;
import id.ac.kampus.inventaris.service.AuthService;
import id.ac.kampus.inventaris.service.InventarisService;
import id.ac.kampus.inventaris.service.PeminjamanService;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class LoginFrame extends JFrame {
    private final AuthService authService;
    private final InventarisService inventarisService;
    private final PeminjamanService peminjamanService;

    private final JTextField txtUsername = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);

    public LoginFrame(AuthService authService, InventarisService inventarisService, PeminjamanService peminjamanService) {
        this.authService = authService;
        this.inventarisService = inventarisService;
        this.peminjamanService = peminjamanService;

        setTitle("Login — Sistem Peminjaman Inventaris");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 310);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        JLabel title = new JLabel("Sistem Peminjaman Inventaris", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        root.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        form.add(txtUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        form.add(txtPassword, gbc);

        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 6, 6, 6);
        form.add(btnLogin, gbc);

        root.add(form, BorderLayout.CENTER);

        JLabel hint = new JLabel("<html><center>Akun demo: <b>admin/admin123</b> | <b>petugas/petugas123</b> | <b>peminjam/peminjam123</b></center></html>", SwingConstants.CENTER);
        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        hint.setForeground(Color.DARK_GRAY);
        root.add(hint, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> doLogin());
        txtPassword.addActionListener(e -> doLogin());
        setContentPane(root);
    }

    private void doLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        Optional<User> result = authService.login(username, password);
        if (result.isPresent()) {
            User user = result.get();
            dispose();
            new MainFrame(user, authService, inventarisService, peminjamanService).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Username atau password salah, atau akun tidak aktif.",
                    "Login Gagal", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }
}
