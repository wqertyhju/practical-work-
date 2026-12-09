import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== SelfCheck PR16 ===");

        // 1. Все корректные
        try {
            List<Document> docs = Arrays.asList(new Document("A", false), new Document("B", false));
            BatchProcessor bp = new BatchProcessor(4);
            try {
                BatchResult r = bp.processAll(docs);
                if (r.getSuccessCount() == 2 && r.getErrors().isEmpty()) passed++; else failed++;
            } finally { bp.shutdown(); }
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Один повреждённый
        try {
            List<Document> docs = Arrays.asList(new Document("A", false), new Document("B", true));
            BatchProcessor bp = new BatchProcessor(4);
            try {
                BatchResult r = bp.processAll(docs);
                if (r.getSuccessCount() == 1 && r.getErrors().size() == 1) passed++; else failed++;
            } finally { bp.shutdown(); }
        } catch (Exception e) { failed++; System.out.println("FAIL 2: " + e.getMessage()); }

        // 3. Все повреждённые
        try {
            List<Document> docs = Arrays.asList(new Document("A", true), new Document("B", true));
            BatchProcessor bp = new BatchProcessor(4);
            try {
                BatchResult r = bp.processAll(docs);
                if (r.getSuccessCount() == 0 && r.getErrors().size() == 2) passed++; else failed++;
            } finally { bp.shutdown(); }
        } catch (Exception e) { failed++; System.out.println("FAIL 3: " + e.getMessage()); }

        // 4. Пустой список
        try {
            BatchProcessor bp = new BatchProcessor(4);
            try {
                BatchResult r = bp.processAll(new ArrayList<>());
                if (r.getSuccessCount() == 0 && r.getErrors().isEmpty()) passed++; else failed++;
            } finally { bp.shutdown(); }
        } catch (Exception e) { failed++; System.out.println("FAIL 4: " + e.getMessage()); }

        // 5. Размер пула = 4 (вариант 4)
        try {
            BatchProcessor bp = new BatchProcessor(4);
            bp.shutdown();
            passed++;
        } catch (Exception e) { failed++; }

        // 6. Размер пула = 0 (ошибка)
        try {
            new BatchProcessor(0);
            failed++; System.out.println("FAIL 6");
        } catch (IllegalArgumentException e) { passed++; }

        // 7. Размер пула = 9 (ошибка)
        try {
            new BatchProcessor(9);
            failed++; System.out.println("FAIL 7");
        } catch (IllegalArgumentException e) { passed++; }

        // 8. Null-список
        try {
            BatchProcessor bp = new BatchProcessor(4);
            try {
                bp.processAll(null);
                failed++; System.out.println("FAIL 8");
            } finally { bp.shutdown(); }
        } catch (IllegalArgumentException e) { passed++; }

        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
    }
}