package id.ac.kampus.inventaris.model;

/**
 * Kelas abstrak User sebagai base class untuk Admin, Petugas, dan Peminjam.
 * Menerapkan konsep enkapsulasi, inheritance, dan polymorphism (OOP).
 */
public abstract class User {
    private final String idUser;
    private String username;
    private String password;
    private String namaLengkap;
    private Role role;
    private boolean statusAktif;

    protected User(String idUser, String username, String password, String namaLengkap, Role role, boolean statusAktif) {
        this.idUser = idUser;
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.role = role;
        this.statusAktif = statusAktif;
    }

    public abstract String getDashboardTitle();

    public String getIdUser() {
        return idUser;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isStatusAktif() {
        return statusAktif;
    }

    public void setStatusAktif(boolean statusAktif) {
        this.statusAktif = statusAktif;
    }

    @Override
    public String toString() {
        return namaLengkap + " (" + role.getLabel() + ")";
    }
}
