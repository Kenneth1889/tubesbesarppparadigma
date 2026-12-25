package id.ac.kampus.inventaris.model;

public class Petugas extends User {
    private String nipPetugas;
    private String jabatan;
    private String shiftKerja;

    public Petugas(String idUser, String username, String password, String namaLengkap,
                   boolean statusAktif, String nipPetugas, String jabatan, String shiftKerja) {
        super(idUser, username, password, namaLengkap, Role.PETUGAS, statusAktif);
        this.nipPetugas = nipPetugas;
        this.jabatan = jabatan;
        this.shiftKerja = shiftKerja;
    }

    @Override
    public String getDashboardTitle() {
        return "Dashboard Petugas — Sistem Peminjaman Inventaris";
    }

    public String getNipPetugas() {
        return nipPetugas;
    }

    public void setNipPetugas(String nipPetugas) {
        this.nipPetugas = nipPetugas;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public String getShiftKerja() {
        return shiftKerja;
    }

    public void setShiftKerja(String shiftKerja) {
        this.shiftKerja = shiftKerja;
    }
}
