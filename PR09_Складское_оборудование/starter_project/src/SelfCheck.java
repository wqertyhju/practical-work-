public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR09) ===");

        Warehouse wh = new Warehouse();
        wh.addItem(new StockItem("L1", "Ноутбук", Category.LAPTOP, 10));
        wh.addItem(new StockItem("M1", "Монитор", Category.MONITOR, 5));

        // 1. Приход и выдача
        try {
            wh.receive("L1", 5);
            wh.issue("L1", 3);
            if (wh.findByCategory(Category.LAPTOP).get(0).getQuantity() == 12) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Отрицательный остаток
        try {
            wh.issue("M1", 10); // 5 - 10 = -5
            failed++; System.out.println("FAIL 2");
        } catch (IllegalStateException e) { passed++; }

        // 3. Защитная копия (изменение результата не влияет на склад)
        try {
            var list = wh.findByCategory(Category.LAPTOP);
            list.clear();
            if (wh.findByCategory(Category.LAPTOP).size() == 1) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 3"); }

        // 4. Уникальный код
        try {
            wh.addItem(new StockItem("L1", "Другой", Category.LAPTOP, 1));
            failed++; System.out.println("FAIL 4");
        } catch (IllegalArgumentException e) { passed++; }

        // 5. Подсчет по категориям
        try {
            var totals = wh.totalsByCategory();
            if (totals.get(Category.LAPTOP) == 12 && totals.get(Category.MONITOR) == 5) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 5"); }

        // 6. Фиксация операций
        try {
            if (wh.getMovements().size() == 2) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 6"); }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}