public class SelfCheck {
    static int passed = 0, failed = 0;
    static void check(boolean ok, String name) {
        if (ok) passed++; else { failed++; System.out.println("FAIL: " + name); }
    }

    public static void main(String[] args) {
        // --- 18 базовых проверок предметной области ---
        Warehouse wh = new Warehouse();
        StockItem laptop = new StockItem("L1", "Ноутбук", Category.LAPTOP, 10);
        StockItem monitor = new StockItem("M1", "Монитор", Category.MONITOR, 5);
        wh.addItem(laptop);
        wh.addItem(monitor);

        check(wh.findByCategory(Category.LAPTOP).size() == 1, "base 1: LAPTOP found");
        check(wh.findByCategory(Category.MONITOR).size() == 1, "base 2: MONITOR found");
        check(wh.findByCategory(Category.PRINTER).isEmpty(), "base 3: PRINTER empty");

        wh.receive("L1", 5);
        check(laptop.getQuantity() == 15, "base 4: receive +5");
        wh.issue("L1", 3);
        check(laptop.getQuantity() == 12, "base 5: issue -3");

        check(monitor.getQuantity() == 5, "base 6: monitor unchanged");
        check(wh.getMovements().size() == 2, "base 7: 2 movements");
        check(wh.getMovements().get(0).getType() == MovementType.RECEIVE, "base 8: first RECEIVE");
        check(wh.getMovements().get(1).getType() == MovementType.ISSUE, "base 9: second ISSUE");

        check(wh.totalsByCategory().get(Category.LAPTOP) == 12, "base 10: total LAPTOP");
        check(wh.totalsByCategory().get(Category.MONITOR) == 5, "base 11: total MONITOR");
        check(wh.uniqueCategories().size() == 2, "base 12: 2 categories");
        check(wh.uniqueCategories().contains(Category.LAPTOP), "base 13: contains LAPTOP");

        boolean negativeRejected = false;
        try { wh.issue("M1", 10); } catch (IllegalStateException e) { negativeRejected = true; }
        check(negativeRejected, "base 14: negative stock rejected");

        boolean duplicateRejected = false;
        try { wh.addItem(new StockItem("L1", "Дубль", Category.LAPTOP, 1)); } catch (IllegalArgumentException e) { duplicateRejected = true; }
        check(duplicateRejected, "base 15: duplicate code rejected");

        boolean unknownRejected = false;
        try { wh.receive("ZZZ", 1); } catch (IllegalArgumentException e) { unknownRejected = true; }
        check(unknownRejected, "base 16: unknown code rejected");

        check(laptop.getName().equals("Ноутбук"), "base 17: name preserved");
        check(laptop.getCategory() == Category.LAPTOP, "base 18: category preserved");

        // --- 4 вариантные проверки (вариант 19) ---
        check(Variant19.MIN_STOCK == 19, "variant A: MIN_STOCK = 19");
        check(Variant19.isLowStock(18), "variant B: 18 is low");
        check(!Variant19.isLowStock(19), "variant C: 19 is not low");
        check(!Variant19.isLowStock(100), "variant D: 100 is not low");

        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!");
    }
}