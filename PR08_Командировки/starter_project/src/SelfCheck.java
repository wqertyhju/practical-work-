import java.time.LocalDate;

public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR08) ===");
        
        Employee emp = new Employee("E1", "Иван");
        LocalDate start = LocalDate.now().minusDays(5);
        LocalDate end = LocalDate.now().plusDays(5);

        // 1. Успешный цикл
        try {
            BusinessTrip trip = new BusinessTrip("T1", emp, start, end);
            trip.submit();
            trip.approve();
            trip.complete(LocalDate.now().plusDays(6));
            if (trip.getStatus() == TripStatus.COMPLETED) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Нельзя утвердить из DRAFT
        try {
            BusinessTrip trip = new BusinessTrip("T2", emp, start, end);
            trip.approve();
            failed++; System.out.println("FAIL 2");
        } catch (IllegalStateException e) { passed++; }

        // 3. Причина отклонения < 10 символов
        try {
            BusinessTrip trip = new BusinessTrip("T3", emp, start, end);
            trip.submit();
            trip.reject("Мало");
            failed++; System.out.println("FAIL 3");
        } catch (IllegalArgumentException e) { passed++; }

        // 4. Отмена из APPROVED
        try {
            BusinessTrip trip = new BusinessTrip("T4", emp, start, end);
            trip.submit(); trip.approve();
            trip.cancel();
            if (trip.getStatus() == TripStatus.CANCELLED) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 4: " + e.getMessage()); }

        // 5. Нельзя завершить до даты окончания
        try {
            BusinessTrip trip = new BusinessTrip("T5", emp, start, end);
            trip.submit(); trip.approve();
            trip.complete(LocalDate.now());
            failed++; System.out.println("FAIL 5");
        } catch (IllegalStateException e) { passed++; }

        // 6. Служба поиска по статусу
        try {
            BusinessTripService service = new BusinessTripService();
            BusinessTrip t1 = new BusinessTrip("T6", emp, start, end); t1.submit();
            BusinessTrip t2 = new BusinessTrip("T7", emp, start, end);
            service.addTrip(t1); service.addTrip(t2);
            if (service.findByStatus(TripStatus.SUBMITTED).size() == 1) passed++; else failed++;
        } catch (Exception e) { failed++; System.out.println("FAIL 6"); }

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}