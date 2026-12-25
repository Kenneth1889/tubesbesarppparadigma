package id.ac.kampus.inventaris.service;

import id.ac.kampus.inventaris.model.*;
import id.ac.kampus.inventaris.repository.InMemoryDatabase;

import java.util.List;
import java.util.stream.Collectors;

public class InventarisService {
    private final InMemoryDatabase db = InMemoryDatabase.getInstance();

    public List<Barang> getAllBarang() {
        return db.getBarangList();
    }

    public List<Barang> searchBarang(String keyword, KategoriBarang kategori, LokasiRuangan lokasi) {
        String kw = keyword == null ? "" : keyword.trim().toLowerCase();
        return db.getBarangList().stream()
                .filter(b -> kw.isEmpty()
                        || b.getNamaBarang().toLowerCase().contains(kw)
                        || b.getKodeBarang().toLowerCase().contains(kw))
                .filter(b -> kategori == null || b.getKategori().getIdKategori().equals(kategori.getIdKategori()))
                .filter(b -> lokasi == null || b.getLokasi().getIdLokasi().equals(lokasi.getIdLokasi()))
                .collect(Collectors.toList());
    }

    public void addBarang(Barang barang) {
        db.getBarangList().add(barang);
    }

    public void deleteBarang(String idBarang) {
        db.getBarangList().removeIf(b -> b.getIdBarang().equals(idBarang));
    }

    public List<KategoriBarang> getAllKategori() {
        return db.getKategoriList();
    }

    public void addKategori(KategoriBarang kategori) {
        db.getKategoriList().add(kategori);
    }

    public void deleteKategori(String idKategori) {
        db.getKategoriList().removeIf(k -> k.getIdKategori().equals(idKategori));
    }

    public List<LokasiRuangan> getAllLokasi() {
        return db.getLokasiList();
    }

    public void addLokasi(LokasiRuangan lokasi) {
        db.getLokasiList().add(lokasi);
    }

    public void deleteLokasi(String idLokasi) {
        db.getLokasiList().removeIf(l -> l.getIdLokasi().equals(idLokasi));
    }

    public List<Barang> getBarangRusakAtauMaintenance() {
        return db.getBarangList().stream()
                .filter(b -> b.getKondisi() != KondisiBarang.BAIK)
                .collect(Collectors.toList());
    }

    public String generateBarangId() {
        return String.format("B-%03d", db.getBarangList().size() + 1);
    }

    public String generateKategoriId() {
        return String.format("K-%03d", db.getKategoriList().size() + 1);
    }

    public String generateLokasiId() {
        return String.format("L-%03d", db.getLokasiList().size() + 1);
    }
}
