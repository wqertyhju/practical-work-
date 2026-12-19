import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class BatchProcessor {
    public static final int DEFAULT_POOL_SIZE = 4;
    public static final int MAX_POOL_SIZE = 4;

    private final ExecutorService executor;
    private final DocumentProcessor processor;
    private final int poolSize;

    public BatchProcessor(int poolSize) {
        if (poolSize < 1) throw new IllegalArgumentException("Размер пула должен быть >= 1");
        // Часть А варианта 19: 5-8 приводятся к 4
        this.poolSize = Math.min(poolSize, MAX_POOL_SIZE);
        this.executor = Executors.newFixedThreadPool(this.poolSize);
        this.processor = new DocumentProcessor();
    }

    public int getPoolSize() {
        return poolSize;
    }

    // Часть Б варианта 19: новый метод
    public int addPoolSizeCorrectionCount(int requested) {
        return requested > MAX_POOL_SIZE ? requested - MAX_POOL_SIZE : 0;
    }

    public BatchResult processAll(List<Document> docs) {
        BatchResult result = new BatchResult();
        List<Future<?>> futures = new ArrayList<>();

        for (Document doc : docs) {
            Future<?> future = executor.submit(() -> {
                try {
                    processor.process(doc);
                    result.registerSuccess();
                } catch (Exception e) {
                    result.registerError(doc.getId(), e.getMessage());
                }
            });
            futures.add(future);
        }

        for (Future<?> f : futures) {
            try { f.get(); } catch (Exception e) { /* ошибки уже собраны */ }
        }

        return result;
    }

    public void shutdown() {
        executor.shutdown();
    }
}