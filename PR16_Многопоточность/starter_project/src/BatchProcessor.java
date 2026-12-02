import java.util.List;
import java.util.concurrent.*;

public class BatchProcessor {
    private final ExecutorService executor;
    private final DocumentProcessor processor;

    public BatchProcessor(int poolSize) {
        if (poolSize < 1 || poolSize > 8) throw new IllegalArgumentException("Размер пула от 1 до 8");
        this.executor = Executors.newFixedThreadPool(poolSize);
        this.processor = new DocumentProcessor();
    }

    public BatchResult processAll(List<Document> docs) {
        BatchResult result = new BatchResult();
        List<Future<?>> futures = new java.util.ArrayList<>();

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

        // Ожидание завершения всех задач
        for (Future<?> f : futures) {
            try { f.get(); } catch (Exception e) { /* Игнорируем, ошибки уже собраны */ }
        }

        executor.shutdown();
        return result;
    }
}