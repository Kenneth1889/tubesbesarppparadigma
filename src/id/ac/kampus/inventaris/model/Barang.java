package id.ac.kampus.inventaris.model;

public class Barang {
    private final String idBarang;
    private String kodeBarang;
    private String namaBarang;
    private int stokTotal;
    private int stokTersedia;
    private KondisiBarang kondisi;
    private KategoriBarang kategori;
    private LokasiRuangan lokasi;

    public Barang(String idBarang, String kodeBarang, String namaBarang, int stokTotal,
                  int stokTersedia, KondisiBarang kondisi, KategoriBarang kategori, LokasiRuangan lokasi) {
        this.idBarang = idBarang;
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.stokTotal = stokTotal;
        this.stokTersedia = stokTersedia;
        this.kondisi = kondisi;
        this.kategori = kategori;
        this.lokasi = lokasi;
    }

    public String getIdBarang() {
        return idBarang;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public int getStokTotal() {
        return stokTotal;
    }

    public void setStokTotal(int stokTotal) {
        this.stokTotal = stokTotal;
    }

    public int getStokTersedia() {
        return stokTersedia;
    }

    public void setStokTersedia(int stokTersedia) {
        this.stokTersedia = stokTersedia;
    }

    public KondisiBarang getKondisi() {
        return kondisi;
    }

    public void setKondisi(KondisiBarang kondisi) {
        this.kondisi = kondisi;
    }

    public KategoriBarang getKategori() {
        return kategori;
    }

    public void setKategori(KategoriBarang kategori) {
        this.kategori = kategori;
    }

    public LokasiRuangan getLokasi() {
        return lokasi;
    }

    public void setLokasi(LokasiRuangan lokasi) {
        this.lokasi = lokasi;
    }

    @Override
    public String toString() {
        return kodeBarang + " - " + namaBarang + " (Stok: " + stokTersedia + ")";
    }
}
