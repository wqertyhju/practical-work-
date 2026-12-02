import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR12) ===");

        SalesAnalyticsService service = new SalesAnalyticsService();
        List<Sale> sales = Arrays.asList(
            new Sale("S1", "Иван", "Москва", 5000),
            new Sale("S2", "Петр", "СПб", 15000),
            new Sale("S3", "Иван", "Москва", 20000),
            new Sale("S4", "Анна", "СПб", 7000)
        );

        // 1. Топ-2 (ожидаем S3 и S2)
        try {
            List<Sale> top = service.topSales(sales, 2);
            if (top.size() == 2 && top.get(0).getId().equals("S3") && top.get(1).getId().equals("S2")) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 2. Максимальная продажа
        try {
            Optional<Sale> max = service.maxSale(sales);
            if (max.isPresent() && max.get().getId().equals("S3")) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 3. Максимальная продажа из пустого списка
        try {
            Optional<Sale> max = service.maxSale(Arrays.asList());
            if (max.isEmpty()) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 4. Сумма по менеджеру
        try {
            Map<String, Double> totals = service.totalsByManager(sales);
            if (totals.get("Иван") == 25000.0 && totals.get("Петр") == 15000.0 && totals.get("Анна") == 7000.0) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 5. Средняя по региону
        try {
            double avg = service.averageByRegion(sales, "СПб");
            if (avg == 11000.0) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 6. Сортировка по двум полям
        try {
            Sale s1 = new Sale("A1", "Иван", "Москва", 1000);
            Sale s2 = new Sale("A2", "Петр", "Москва", 1000);
            List<Sale> sorted = service.sortByAmountThenId(Arrays.asList(s2, s1));
            if (sorted.get(0).getId().equals("A1")) passed++; else failed++;
        } catch (Exception e) { failed++; }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}