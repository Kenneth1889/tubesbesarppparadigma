package id.ac.kampus.inventaris.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Peminjaman {
    private final String idPeminjaman;
    private final Peminjam peminjam;
    private final LocalDate tanggalPengajuan;
    private LocalDate tanggalPinjam;
    private LocalDate tanggalJatuhTempo;
    private String keperluan;
    private StatusPeminjaman status;
    private String alasanPenolakan;
    private final List<DetailPeminjaman> details = new ArrayList<>();
    private Pengembalian pengembalian;

    public Peminjaman(String idPeminjaman, Peminjam peminjam, LocalDate tanggalPengajuan,
                      LocalDate tanggalPinjam, LocalDate tanggalJatuhTempo, String keperluan,
                      StatusPeminjaman status) {
        this.idPeminjaman = idPeminjaman;
        this.peminjam = peminjam;
        this.tanggalPengajuan = tanggalPengajuan;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalJatuhTempo = tanggalJatuhTempo;
        this.keperluan = keperluan;
        this.status = status;
    }

    public void addDetail(DetailPeminjaman detail) {
        details.add(detail);
    }

    public String getIdPeminjaman() {
        return idPeminjaman;
    }

    public Peminjam getPeminjam() {
        return peminjam;
    }

    public LocalDate getTanggalPengajuan() {
        return tanggalPengajuan;
    }

    public LocalDate getTanggalPinjam() {
        return tanggalPinjam;
    }

    public void setTanggalPinjam(LocalDate tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public LocalDate getTanggalJatuhTempo() {
        return tanggalJatuhTempo;
    }

    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) {
        this.tanggalJatuhTempo = tanggalJatuhTempo;
    }

    public String getKeperluan() {
        return keperluan;
    }

    public void setKeperluan(String keperluan) {
        this.keperluan = keperluan;
    }

    public StatusPeminjaman getStatus() {
        return status;
    }

    public void setStatus(StatusPeminjaman status) {
        this.status = status;
    }

    public String getAlasanPenolakan() {
        return alasanPenolakan;
    }

    public void setAlasanPenolakan(String alasanPenolakan) {
        this.alasanPenolakan = alasanPenolakan;
    }

    public List<DetailPeminjaman> getDetails() {
        return details;
    }

    public Pengembalian getPengembalian() {
        return pengembalian;
    }

    public void setPengembalian(Pengembalian pengembalian) {
        this.pengembalian = pengembalian;
    }
}
