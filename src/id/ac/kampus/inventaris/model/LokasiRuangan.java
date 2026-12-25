package id.ac.kampus.inventaris.model;

public class LokasiRuangan {
    private final String idLokasi;
    private String kodeRuangan;
    private String namaRuangan;
    private String gedung;

    public LokasiRuangan(String idLokasi, String kodeRuangan, String namaRuangan, String gedung) {
        this.idLokasi = idLokasi;
        this.kodeRuangan = kodeRuangan;
        this.namaRuangan = namaRuangan;
        this.gedung = gedung;
    }

    public String getIdLokasi() {
        return idLokasi;
    }

    public String getKodeRuangan() {
        return kodeRuangan;
    }

    public void setKodeRuangan(String kodeRuangan) {
        this.kodeRuangan = kodeRuangan;
    }

    public String getNamaRuangan() {
        return namaRuangan;
    }

    public void setNamaRuangan(String namaRuangan) {
        this.namaRuangan = namaRuangan;
    }

    public String getGedung() {
        return gedung;
    }

    public void setGedung(String gedung) {
        this.gedung = gedung;
    }

    @Override
    public String toString() {
        return namaRuangan + " (" + gedung + ")";
    }
}
