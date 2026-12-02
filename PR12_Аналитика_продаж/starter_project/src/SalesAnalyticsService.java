import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalyticsService {
    private static final double LARGE_SALE_THRESHOLD = 10000.0;

    // 1. Топ-N продаж (сортировка по убыванию суммы)
    public List<Sale> topSales(List<Sale> sales, int n) {
        if (sales == null || n <= 0) return Collections.emptyList();
        return sales.stream()
                .sorted(Comparator.comparingDouble(Sale::getAmount).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    // 2. Максимальная продажа (Optional)
    public Optional<Sale> maxSale(List<Sale> sales) {
        if (sales == null) return Optional.empty();
        return sales.stream().max(Comparator.comparingDouble(Sale::getAmount));
    }

    // 3. Группировка по менеджеру (сумма продаж)
    public Map<String, Double> totalsByManager(List<Sale> sales) {
        if (sales == null) return Collections.emptyMap();
        return sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::getManager,
                        Collectors.summingDouble(Sale::getAmount)
                ));
    }

    // 4. Средняя продажа по региону (дополнительный агрегат)
    public double averageByRegion(List<Sale> sales, String region) {
        if (sales == null) return 0.0;
        return sales.stream()
                .filter(s -> s.getRegion().equals(region))
                .mapToDouble(Sale::getAmount)
                .average()
                .orElse(0.0);
    }

    // 5. Сортировка по двум полям (Сумма убывание, затем ID возрастание)
    public List<Sale> sortByAmountThenId(List<Sale> sales) {
        if (sales == null) return Collections.emptyList();
        return sales.stream()
                .sorted(Comparator.comparingDouble(Sale::getAmount).reversed()
                        .thenComparing(Sale::getId))
                .collect(Collectors.toList());
    }
}