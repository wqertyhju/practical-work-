import java.util.Arrays;
import java.util.List;

public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR16) ===");

        List<Document> docs = Arrays.asList(
            new Document("D1", false),
            new Document("D2", false),
            new Document("D3", true),  // Ошибка
            new Document("D4", false),
            new Document("D5", true)   // Ошибка
        );

        // 1. Успешная обработка
        try {
            BatchProcessor processor = new BatchProcessor(3);
            BatchResult result = processor.processAll(docs);
            
            if (result.getSuccessCount() == 3) passed++; else failed++;
            if (result.getErrors().size() == 2) passed++; else failed++;
            if (result.getErrors().containsKey("D3") && result.getErrors().containsKey("D5")) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Некорректный размер пула (0)
        try {
            new BatchProcessor(0);
            failed++; System.out.println("FAIL 4");
        } catch (IllegalArgumentException e) { passed++; }

        // 3. Некорректный размер пула (9)
        try {
            new BatchProcessor(9);
            failed++; System.out.println("FAIL 5");
        } catch (IllegalArgumentException e) { passed++; }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}