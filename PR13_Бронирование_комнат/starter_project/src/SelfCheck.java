import java.time.LocalDateTime;

public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR13) ===");

        BookingRepository repo = new BookingRepository();
        BookingService service = new BookingService(repo);
        LocalDateTime now = LocalDateTime.of(2026, 12, 9, 9, 0);
        LocalDateTime base = LocalDateTime.of(2026, 12, 10, 10, 0);

        // 1. Успешное бронирование (1 час)
        try {
            service.book("B1", "R1", base, base.plusHours(1), now);
            passed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Пересечение (начало внутри)
        try {
            service.book("B2", "R1", base.plusMinutes(30), base.plusHours(2), now);
            failed++; System.out.println("FAIL 2");
        } catch (IllegalStateException e) { passed++; }

        // 3. Точное соприкосновение без буфера — из-за буфера 5 мин это конфликт
        try {
            service.book("B3", "R1", base.plusHours(1), base.plusHours(2), now);
            failed++; System.out.println("FAIL 3: буфер должен был сработать");
        } catch (IllegalStateException e) { passed++; }

        // 4. Окончание раньше начала
        try {
            new Booking("B4", "R1", base.plusHours(2), base.plusHours(1));
            failed++; System.out.println("FAIL 4");
        } catch (IllegalArgumentException e) { passed++; }

        // 5. Слишком короткая (14 минут)
        try {
            new Booking("B5", "R1", base, base.plusMinutes(14));
            failed++; System.out.println("FAIL 5");
        } catch (IllegalArgumentException e) { passed++; }

        // 6. Слишком длинная (26 часов — больше варианта 4: 25 ч)
        try {
            new Booking("B6", "R1", base, base.plusHours(26));
            failed++; System.out.println("FAIL 6");
        } catch (IllegalArgumentException e) { passed++; }

        // 7. Время в прошлом
        try {
            service.book("B7", "R1", now.minusHours(1), now.plusHours(1), now);
            failed++; System.out.println("FAIL 7");
        } catch (IllegalStateException e) { passed++; }

        // 8. Ровно 25 часов — граница варианта 4 (разрешено)
        try {
            new Booking("B8", "R2", base, base.plusHours(25));
            passed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 8: " + e.getMessage()); }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}