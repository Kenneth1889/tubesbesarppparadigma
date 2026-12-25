package id.ac.kampus.inventaris.model;

public enum StatusPeminjaman {
    MENUNGGU("Menunggu"),
    DISETUJUI("Disetujui"),
    DITOLAK("Ditolak"),
    DIPINJAM("Dipinjam"),
    SELESAI("Selesai");

    private final String label;

    StatusPeminjaman(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
