package id.ac.kampus.inventaris.service;

import id.ac.kampus.inventaris.model.*;
import id.ac.kampus.inventaris.repository.InMemoryDatabase;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PeminjamanService {
    private final InMemoryDatabase db = InMemoryDatabase.getInstance();

    public List<Peminjaman> getAllPeminjaman() {
        return db.getPeminjamanList();
    }

    public List<Peminjaman> getByPeminjam(Peminjam peminjam) {
        return db.getPeminjamanList().stream()
                .filter(p -> p.getPeminjam().getIdUser().equals(peminjam.getIdUser()))
                .collect(Collectors.toList());
    }

    /**
     * Mengajukan peminjaman baru dengan validasi stok & kondisi barang.
     * Jika tidak valid, melempar IllegalArgumentException (data TIDAK disimpan).
     */
    public Peminjaman ajukanPeminjaman(Peminjam peminjam, Barang barang, int jumlah,
                                       LocalDate tglPinjam, LocalDate tglJatuhTempo,
                                       String keperluan, String catatan) {
        if (barang == null) {
            throw new IllegalArgumentException("Pilih barang terlebih dahulu.");
        }
        if (barang.getKondisi() != KondisiBarang.BAIK) {
            throw new IllegalArgumentException("Barang sedang " + barang.getKondisi().getLabel() + " dan tidak dapat dipinjam.");
        }
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah pinjam harus lebih dari 0.");
        }
        if (jumlah > barang.getStokTersedia()) {
            throw new IllegalArgumentException("Stok tidak cukup! Stok tersedia: " + barang.getStokTersedia());
        }
        if (tglJatuhTempo.isBefore(tglPinjam)) {
            throw new IllegalArgumentException("Tanggal jatuh tempo tidak boleh sebelum tanggal pinjam.");
        }
        if (keperluan == null || keperluan.trim().isEmpty()) {
            throw new IllegalArgumentException("Keperluan peminjaman wajib diisi.");
        }

        String id = String.format("PJ-%03d", db.getPeminjamanList().size() + 1);
        Peminjaman p = new Peminjaman(id, peminjam, LocalDate.now(), tglPinjam, tglJatuhTempo,
                keperluan.trim(), StatusPeminjaman.MENUNGGU);
        p.addDetail(new DetailPeminjaman("D-" + System.currentTimeMillis() % 10000, barang, jumlah, catatan));
        db.getPeminjamanList().add(p);
        return p;
    }

    public void setujuiPeminjaman(Peminjaman p) {
        if (p.getStatus() != StatusPeminjaman.MENUNGGU) {
            throw new IllegalStateException("Hanya pengajuan berstatus Menunggu yang dapat disetujui.");
        }
        p.setStatus(StatusPeminjaman.DISETUJUI);
    }

    public void tolakPeminjaman(Peminjaman p, String alasan) {
        if (p.getStatus() != StatusPeminjaman.MENUNGGU) {
            throw new IllegalStateException("Hanya pengajuan berstatus Menunggu yang dapat ditolak.");
        }
        p.setStatus(StatusPeminjaman.DITOLAK);
        p.setAlasanPenolakan(alasan == null || alasan.trim().isEmpty() ? "Tidak disetujui petugas" : alasan.trim());
    }

    public void serahTerimaBarang(Peminjaman p) {
        if (p.getStatus() != StatusPeminjaman.DISETUJUI) {
            throw new IllegalStateException("Pengajuan harus berstatus Disetujui sebelum serah terima.");
        }
        for (DetailPeminjaman d : p.getDetails()) {
            Barang b = d.getBarang();
            if (b.getStokTersedia() < d.getJumlahPinjam()) {
                throw new IllegalStateException("Stok " + b.getNamaBarang() + " tidak mencukupi untuk serah terima.");
            }
            b.setStokTersedia(b.getStokTersedia() - d.getJumlahPinjam());
        }
        p.setStatus(StatusPeminjaman.DIPINJAM);
    }

    public void prosesPengembalian(Peminjaman p, Petugas petugas, KondisiBarang kondisiKembali, String catatan) {
        if (p.getStatus() != StatusPeminjaman.DIPINJAM) {
            throw new IllegalStateException("Hanya peminjaman berstatus Dipinjam yang dapat dikembalikan.");
        }
        for (DetailPeminjaman d : p.getDetails()) {
            Barang b = d.getBarang();
            if (kondisiKembali == KondisiBarang.BAIK) {
                b.setStokTersedia(Math.min(b.getStokTotal(), b.getStokTersedia() + d.getJumlahPinjam()));
            } else {
                b.setKondisi(kondisiKembali);
            }
        }
        String idKembali = String.format("PG-%03d", db.getPeminjamanList().size() + 1);
        p.setPengembalian(new Pengembalian(idKembali, LocalDate.now(), kondisiKembali, petugas, catatan));
        p.setStatus(StatusPeminjaman.SELESAI);
    }
}
