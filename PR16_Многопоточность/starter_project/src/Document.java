public class Document {
    private final String id;
    private final boolean isCorrupted;

    public Document(String id, boolean isCorrupted) {
        this.id = id;
        this.isCorrupted = isCorrupted;
    }
    public String getId() { return id; }
    public boolean isCorrupted() { return isCorrupted; }
}