public class Document {
    private final String id;
    private final boolean corrupted;

    public Document(String id, boolean corrupted) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID документа не может быть пустым");
        this.id = id;
        this.corrupted = corrupted;
    }

    public String getId() { return id; }
    public boolean isCorrupted() { return corrupted; }
}