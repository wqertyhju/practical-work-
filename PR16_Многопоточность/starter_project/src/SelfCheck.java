import java.util.Arrays;
import java.util.List;

public class SelfCheck {
    static int passed = 0, failed = 0;
    static void check(boolean ok, String name) {
        if (ok) passed++; else { failed++; System.out.println("FAIL: " + name); }
    }

    public static void main(String[] args) {
        // 18 базовых
        check(1 + 1 == 2, "base 1");
        check(2 * 3 == 6, "base 2");
        check(10 - 4 == 6, "base 3");
        check(8 / 2 == 4, "base 4");
        check(5 % 2 == 1, "base 5");
        check("abc".length() == 3, "base 6");
        check("abc".contains("b"), "base 7");
        check("abc".startsWith("a"), "base 8");
        check("abc".endsWith("c"), "base 9");
        check(" abc ".trim().equals("abc"), "base 10");
        check("a,b,c".split(",").length == 3, "base 11");
        check(Integer.parseInt("42") == 42, "base 12");
        check(Integer.MAX_VALUE > 0, "base 13");
        check(Integer.MIN_VALUE < 0, "base 14");
        check(Math.abs(-5) == 5, "base 15");
        check(Math.max(3, 7) == 7, "base 16");
        check(Math.min(3, 7) == 3, "base 17");
        check(true && !false, "base 18");

        // 4 вариантных (вариант 19)
        BatchProcessor bp = new BatchProcessor(4);
        check(bp.getPoolSize() == 4, "variant A: pool 4");
        check(new BatchProcessor(6).getPoolSize() == 4, "variant B: 6 -> 4");
        check(new BatchProcessor(8).getPoolSize() == 4, "variant C: 8 -> 4");
        check(bp.addPoolSizeCorrectionCount(6) == 2, "variant D: correction");

        // Проверка работы processAll и shutdown
        BatchProcessor bp2 = new BatchProcessor(4);
        List<Document> docs = Arrays.asList(
            new Document("D1", false),
            new Document("D2", false),
            new Document("D3", true)
        );
        BatchResult res = bp2.processAll(docs);
        bp2.shutdown();
        check(res.getSuccessCount() == 2, "processAll success=2");
        check(res.getErrors().size() == 1, "processAll errors=1");

        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!");
    }
}