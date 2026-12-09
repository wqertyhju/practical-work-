import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Document> docs = Arrays.asList(
            new Document("D1", false),
            new Document("D2", false),
            new Document("D3", true),
            new Document("D4", false)
        );
        BatchProcessor bp = new BatchProcessor(BatchProcessor.DEFAULT_POOL_SIZE);
        try {
            BatchResult r = bp.processAll(docs);
            System.out.println("Успешно: " + r.getSuccessCount());
            System.out.println("Ошибок: " + r.getErrors().size());
        } finally {
            bp.shutdown();
        }
    }
}