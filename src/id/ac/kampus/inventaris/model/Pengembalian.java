package id.ac.kampus.inventaris.model;

import java.time.LocalDate;

public class Pengembalian {
    private final String idPengembalian;
    private final LocalDate tanggalKembali;
    private final KondisiBarang kondisiKembali;
    private final Petugas petugas;
    private final String catatan;

    public Pengembalian(String idPengembalian, LocalDate tanggalKembali, KondisiBarang kondisiKembali,
                        Petugas petugas, String catatan) {
        this.idPengembalian = idPengembalian;
        this.tanggalKembali = tanggalKembali;
        this.kondisiKembali = kondisiKembali;
        this.petugas = petugas;
        this.catatan = catatan;
    }

    public String getIdPengembalian() {
        return idPengembalian;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public KondisiBarang getKondisiKembali() {
        return kondisiKembali;
    }

    public Petugas getPetugas() {
        return petugas;
    }

    public String getCatatan() {
        return catatan;
    }
}
