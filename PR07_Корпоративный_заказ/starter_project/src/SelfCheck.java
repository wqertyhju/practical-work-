public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0;
        int failed = 0;

        System.out.println("=== Запуск SelfCheck (PR07) ===");

        Product laptop = new Product("P001", "Ноутбук", 50000.0);
        Product mouse = new Product("P002", "Мышь", 1500.0);

        // 1. Успешное добавление и расчет стоимости
        try {
            Order order = new Order("O-1");
            order.addProduct(laptop, 2); // 100 000
            order.addProduct(mouse, 3);  // 4 500
            if (order.getTotalCost() == 104500.0) passed++;
            else { failed++; System.out.println("FAIL 1"); }
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Объединение одинаковых товаров
        try {
            Order order = new Order("O-2");
            order.addProduct(laptop, 1);
            order.addProduct(laptop, 2);
            if (order.getItems().size() == 1 && order.getItems().get(0).getQuantity() == 3) passed++;
            else { failed++; System.out.println("FAIL 2"); }
        } catch (Exception e) { failed++; System.out.println("FAIL 2: " + e.getMessage()); }

        // 3. Ограничение количества (больше 100)
        try {
            Order order = new Order("O-3");
            order.addProduct(laptop, 101);
            failed++; System.out.println("FAIL 3: Ожидалось исключение");
        } catch (IllegalArgumentException e) { passed++; }

        // 4. Запрет изменения после confirm
        try {
            Order order = new Order("O-4");
            order.addProduct(laptop, 1);
            order.confirm();
            order.addProduct(mouse, 1);
            failed++; System.out.println("FAIL 4: Ожидалось исключение после confirm");
        } catch (IllegalStateException e) { passed++; }

        // 5. Нельзя создать Product с отрицательной ценой
        try {
            new Product("P003", "Брак", -100.0);
            failed++; System.out.println("FAIL 5: Ожидалось исключение для цены < 0");
        } catch (IllegalArgumentException e) { passed++; }

        // 6. Нельзя подтвердить пустой заказ
        try {
            Order order = new Order("O-6");
            order.confirm();
            failed++; System.out.println("FAIL 6: Ожидалось исключение для пустого заказа");
        } catch (IllegalStateException e) { passed++; }

        // 7. Удаление товара (проверка изменяемости)
        try {
            Order order = new Order("O-7");
            order.addProduct(laptop, 1);
            order.removeProduct(laptop);
            if (order.getTotalCost() == 0) passed++;
            else { failed++; System.out.println("FAIL 7"); }
        } catch (Exception e) { failed++; System.out.println("FAIL 7: " + e.getMessage()); }

        // 8. Защитная копия списка (нельзя изменить извне)
        try {
            Order order = new Order("O-8");
            order.addProduct(laptop, 1);
            order.getItems().clear();
            if (order.getItems().size() == 1) passed++;
            else { failed++; System.out.println("FAIL 8: Защитная копия не сработала"); }
        } catch (Exception e) { failed++; System.out.println("FAIL 8: " + e.getMessage()); }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed);
        System.out.println("Провалено: " + failed);
        
        if (failed == 0) {
            System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!");
        } else {
            System.out.println("ЕСТЬ ОШИБКИ!");
        }
    }
}