package id.ac.kampus.inventaris.model;

public class Admin extends User {
    public Admin(String idUser, String username, String password, String namaLengkap, boolean statusAktif) {
        super(idUser, username, password, namaLengkap, Role.ADMIN, statusAktif);
    }

    @Override
    public String getDashboardTitle() {
        return "Dashboard Admin — Sistem Peminjaman Inventaris";
    }
}
