package id.ac.kampus.inventaris.model;

public class DetailPeminjaman {
    private final String idDetail;
    private final Barang barang;
    private int jumlahPinjam;
    private String catatanItem;

    public DetailPeminjaman(String idDetail, Barang barang, int jumlahPinjam, String catatanItem) {
        this.idDetail = idDetail;
        this.barang = barang;
        this.jumlahPinjam = jumlahPinjam;
        this.catatanItem = catatanItem;
    }

    public String getIdDetail() {
        return idDetail;
    }

    public Barang getBarang() {
        return barang;
    }

    public int getJumlahPinjam() {
        return jumlahPinjam;
    }

    public void setJumlahPinjam(int jumlahPinjam) {
        this.jumlahPinjam = jumlahPinjam;
    }

    public String getCatatanItem() {
        return catatanItem;
    }

    public void setCatatanItem(String catatanItem) {
        this.catatanItem = catatanItem;
    }
}
