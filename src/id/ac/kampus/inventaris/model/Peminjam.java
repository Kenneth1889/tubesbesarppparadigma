package id.ac.kampus.inventaris.model;

public class Peminjam extends User {
    private String nimNip;
    private String prodiUnit;
    private String email;
    private String nomorTelepon;

    public Peminjam(String idUser, String username, String password, String namaLengkap,
                    boolean statusAktif, String nimNip, String prodiUnit, String email, String nomorTelepon) {
        super(idUser, username, password, namaLengkap, Role.PEMINJAM, statusAktif);
        this.nimNip = nimNip;
        this.prodiUnit = prodiUnit;
        this.email = email;
        this.nomorTelepon = nomorTelepon;
    }

    @Override
    public String getDashboardTitle() {
        return "Dashboard Peminjam — Sistem Peminjaman Inventaris";
    }

    public String getNimNip() {
        return nimNip;
    }

    public void setNimNip(String nimNip) {
        this.nimNip = nimNip;
    }

    public String getProdiUnit() {
        return prodiUnit;
    }

    public void setProdiUnit(String prodiUnit) {
        this.prodiUnit = prodiUnit;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }
}
