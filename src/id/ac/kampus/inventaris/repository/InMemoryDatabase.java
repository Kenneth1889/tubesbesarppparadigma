package id.ac.kampus.inventaris.repository;

import id.ac.kampus.inventaris.model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Penyimpanan data in-memory (singleton) dengan data awal (seed) untuk demonstrasi.
 * Mudah diganti ke database SQL (JDBC) tanpa mengubah layer UI atau Service.
 */
public class InMemoryDatabase {
    private static InMemoryDatabase instance;

    private final List<User> users = new ArrayList<>();
    private final List<KategoriBarang> kategoriList = new ArrayList<>();
    private final List<LokasiRuangan> lokasiList = new ArrayList<>();
    private final List<Barang> barangList = new ArrayList<>();
    private final List<Peminjaman> peminjamanList = new ArrayList<>();

    private InMemoryDatabase() {
        seedData();
    }

    public static synchronized InMemoryDatabase getInstance() {
        if (instance == null) {
            instance = new InMemoryDatabase();
        }
        return instance;
    }

    private void seedData() {
        // Users
        users.add(new Admin("U-001", "admin", "admin123", "Budi Santoso (Admin)", true));
        Petugas petugas = new Petugas("U-002", "petugas", "petugas123", "Siti Rahma", true,
                "NIP-2021001", "Petugas Sarpras", "Pagi (08:00-16:00)");
        users.add(petugas);
        Peminjam peminjam = new Peminjam("U-003", "peminjam", "peminjam123", "Kenneth Ansell", true,
                "2372001", "Teknik Informatika", "kenneth@kampus.ac.id", "081234567890");
        users.add(peminjam);

        // Kategori
        KategoriBarang katElektronik = new KategoriBarang("K-001", "Elektronik", "Perangkat elektronik dan proyektor");
        KategoriBarang katLab = new KategoriBarang("K-002", "Peralatan Lab", "Alat praktikum dan jaringan");
        KategoriBarang katFurniture = new KategoriBarang("K-003", "Furniture", "Meja, kursi, dan papan tulis");
        kategoriList.add(katElektronik);
        kategoriList.add(katLab);
        kategoriList.add(katFurniture);

        // Lokasi
        LokasiRuangan lok1 = new LokasiRuangan("L-001", "GWM-301", "Lab Pemrograman 1", "Gedung GWM");
        LokasiRuangan lok2 = new LokasiRuangan("L-002", "GWM-102", "Gudang Sarpras", "Gedung GWM");
        LokasiRuangan lok3 = new LokasiRuangan("L-003", "H-204", "Ruang Seminar", "Gedung H");
        lokasiList.add(lok1);
        lokasiList.add(lok2);
        lokasiList.add(lok3);

        // Barang
        Barang b1 = new Barang("B-001", "BRG-001", "Proyektor Epson EB-X500", 5, 4, KondisiBarang.BAIK, katElektronik, lok3);
        Barang b2 = new Barang("B-002", "BRG-002", "Laptop Dell Latitude 5420", 10, 8, KondisiBarang.BAIK, katElektronik, lok1);
        Barang b3 = new Barang("B-003", "BRG-003", "Switch Cisco 24 Port", 3, 2, KondisiBarang.BAIK, katLab, lok1);
        Barang b4 = new Barang("B-004", "BRG-004", "Kabel HDMI 5m", 12, 12, KondisiBarang.BAIK, katElektronik, lok2);
        Barang b5 = new Barang("B-005", "BRG-005", "Microphone Wireless", 4, 0, KondisiBarang.RUSAK, katElektronik, lok2);
        barangList.add(b1);
        barangList.add(b2);
        barangList.add(b3);
        barangList.add(b4);
        barangList.add(b5);

        // Sample Peminjaman
        Peminjaman p1 = new Peminjaman("PJ-001", peminjam, LocalDate.now().minusDays(2),
                LocalDate.now(), LocalDate.now().plusDays(3), "Presentasi Tugas Besar PP",
                StatusPeminjaman.MENUNGGU);
        p1.addDetail(new DetailPeminjaman("D-001", b1, 1, "Beserta kabel power"));
        peminjamanList.add(p1);
    }

    public List<User> getUsers() {
        return users;
    }

    public List<KategoriBarang> getKategoriList() {
        return kategoriList;
    }

    public List<LokasiRuangan> getLokasiList() {
        return lokasiList;
    }

    public List<Barang> getBarangList() {
        return barangList;
    }

    public List<Peminjaman> getPeminjamanList() {
        return peminjamanList;
    }
}
