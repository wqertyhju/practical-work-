import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class BatchResult {
    private final AtomicInteger successCount = new AtomicInteger(0);
    private final ConcurrentHashMap<String, String> errors = new ConcurrentHashMap<>();

    public void registerSuccess() {
        successCount.incrementAndGet();
    }

    public void registerError(String docId, String reason) {
        errors.put(docId, reason);
    }

    public int getSuccessCount() { return successCount.get(); }
    public ConcurrentHashMap<String, String> getErrors() { return errors; }
}