public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR10) ===");

        DeliveryService service = new DeliveryService(new DeliveryPolicyFactory());

        // 1. Стандартная доставка (10 км, 5 кг)
        try {
            double cost = service.calculate(DeliveryType.STANDARD, new DeliveryRequest(10, 5));
            if (cost == 450.0) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Экспресс (10 км, 5 кг)
        try {
            double cost = service.calculate(DeliveryType.EXPRESS, new DeliveryRequest(10, 5));
            if (cost == 750.0) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 2: " + e.getMessage()); }

        // 3. Самовывоз (10 км, 10 кг)
        try {
            double cost = service.calculate(DeliveryType.PICKUP, new DeliveryRequest(10, 10));
            if (cost == 0.0) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 3: " + e.getMessage()); }

        // 4. Стандарт не поддерживает 25 кг
        try {
            service.calculate(DeliveryType.STANDARD, new DeliveryRequest(10, 25));
            failed++; System.out.println("FAIL 4");
        } catch (IllegalStateException e) { passed++; }

        // 5. Отрицательная дистанция
        try {
            new DeliveryRequest(-5, 10);
            failed++; System.out.println("FAIL 5");
        } catch (IllegalArgumentException e) { passed++; }

        // 6. Дрон-доставка (10 км, 3 кг) = 1000 + 25 * 10 = 1250
        try {
            double cost = service.calculate(DeliveryType.DRONE, new DeliveryRequest(10, 3));
            if (cost == 1250.0) passed++; else { failed++; System.out.println("FAIL 6: cost = " + cost); }
        } catch (Exception e) { failed++; System.out.println("FAIL 6: " + e.getMessage()); }

        // 7. Null-запрос (пустое значение)
        try {
            service.calculate(DeliveryType.STANDARD, null);
            failed++; System.out.println("FAIL 7: null должен вызывать исключение");
        } catch (Exception e) { passed++; }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}