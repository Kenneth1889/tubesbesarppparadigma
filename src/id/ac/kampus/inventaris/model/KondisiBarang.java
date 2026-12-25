package id.ac.kampus.inventaris.model;

public enum KondisiBarang {
    BAIK("Baik"),
    RUSAK("Rusak"),
    MAINTENANCE("Maintenance");

    private final String label;

    KondisiBarang(String label) {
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
