public class BatchProcessor {
    public static final int MAX_POOL_SIZE = 4;

    private final int poolSize;

    public BatchProcessor(int poolSize) {
        if (poolSize < 1) throw new IllegalArgumentException("Размер пула должен быть >= 1");
        // Часть А варианта 19: 5-8 приводятся к 4
        this.poolSize = Math.min(poolSize, MAX_POOL_SIZE);
    }

    public int getPoolSize() {
        return poolSize;
    }

    // Часть Б варианта 19: новый метод
    public int addPoolSizeCorrectionCount(int requested) {
        return requested > MAX_POOL_SIZE ? requested - MAX_POOL_SIZE : 0;
    }
}