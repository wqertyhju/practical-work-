public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== SelfCheck PR15 ===");

        NotificationService service = new NotificationService(new ChannelFactory());

        // 1. Email — корректный
        try { if (service.notify(ChannelType.EMAIL, "test@mail.ru", "Hi")) passed++; else failed++; }
        catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. SMS — корректный
        try { if (service.notify(ChannelType.SMS, "+79991234567", "Code")) passed++; else failed++; }
        catch (Exception e) { failed++; System.out.println("FAIL 2: " + e.getMessage()); }

        // 3. Internal — корректный
        try { if (service.notify(ChannelType.INTERNAL, "ivanov", "Task")) passed++; else failed++; }
        catch (Exception e) { failed++; System.out.println("FAIL 3: " + e.getMessage()); }

        // 4. Push — 25 символов (граница)
        try {
            String msg = new String(new char[25]).replace('\0', 'a');
            if (service.notify(ChannelType.PUSH, "device-001", msg)) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 4: " + e.getMessage()); }

        // 5. Push — 26 символов (превышение)
        try {
            String msg = new String(new char[26]).replace('\0', 'a');
            service.notify(ChannelType.PUSH, "device-001", msg);
            failed++; System.out.println("FAIL 5");
        } catch (IllegalArgumentException e) { passed++; }

        // 6. Email — неверный
        try {
            service.notify(ChannelType.EMAIL, "wrong", "Hi");
            failed++; System.out.println("FAIL 6");
        } catch (IllegalArgumentException e) { passed++; }

        // 7. SMS — неверный
        try {
            service.notify(ChannelType.SMS, "89991234567", "Hi");
            failed++; System.out.println("FAIL 7");
        } catch (IllegalArgumentException e) { passed++; }

        // 8. Неизвестный тип
        try {
            service.notify(null, "x", "y");
            failed++; System.out.println("FAIL 8");
        } catch (IllegalArgumentException e) { passed++; }

        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
    }
}