public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR15) ===");

        NotificationService service = new NotificationService(new ChannelFactory());

        // 1. Email (успех)
        try {
            if (service.notify(ChannelType.EMAIL, "test@mail.ru", "Привет")) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 2. SMS (успех)
        try {
            if (service.notify(ChannelType.SMS, "+79991234567", "Код 1234")) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 3. Внутренний канал (успех)
        try {
            if (service.notify(ChannelType.INTERNAL, "ivanov", "Задача")) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 4. Email с неверным адресом
        try {
            service.notify(ChannelType.EMAIL, "wrong_address", "Тест");
            failed++; System.out.println("FAIL 4");
        } catch (IllegalArgumentException e) { passed++; }

        // 5. SMS с неверным номером
        try {
            service.notify(ChannelType.SMS, "89991234567", "Тест");
            failed++; System.out.println("FAIL 5");
        } catch (IllegalArgumentException e) { passed++; }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}