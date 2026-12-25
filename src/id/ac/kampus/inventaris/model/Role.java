package id.ac.kampus.inventaris.model;

public enum Role {
    ADMIN("Admin"),
    PETUGAS("Petugas"),
    PEMINJAM("Peminjam");

    private final String label;

    Role(String label) {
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
