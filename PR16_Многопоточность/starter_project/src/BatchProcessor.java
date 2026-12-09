import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class BatchProcessor {
    public static final int DEFAULT_POOL_SIZE = 4; // Вариант 4: размер пула = 4
    public static final int MIN_POOL_SIZE = 1;
    public static final int MAX_POOL_SIZE = 8;

    private final ExecutorService executor;

    public BatchProcessor(int poolSize) {
        if (poolSize < MIN_POOL_SIZE || poolSize > MAX_POOL_SIZE) {
            throw new IllegalArgumentException("Размер пула должен быть от " + MIN_POOL_SIZE + " до " + MAX_POOL_SIZE);
        }
        this.executor = Executors.newFixedThreadPool(poolSize);
    }

    public BatchResult processAll(List<Document> documents) {
        if (documents == null) throw new IllegalArgumentException("Список документов не может быть null");
        BatchResult result = new BatchResult();
        DocumentProcessor processor = new DocumentProcessor();
        List<Future<?>> futures = new ArrayList<>();

        for (Document doc : documents) {
            Callable<Void> task = () -> {
                try {
                    processor.process(doc);
                    result.registerSuccess();
                } catch (Exception e) {
                    result.registerError(doc.getId(), e.getMessage());
                }
                return null;
            };
            futures.add(executor.submit(task));
        }

        for (Future<?> f : futures) {
            try { f.get(); } catch (Exception ignored) {}
        }
        return result;
    }

    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}