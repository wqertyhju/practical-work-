public class SelfCheck {
    public static void main(String[] args) {
        TimesheetAnalyzer analyzer = new TimesheetAnalyzer();
        int passed = 0;
        int failed = 0;

        System.out.println("=== Запуск SelfCheck ===");

        // 1. Корректное типовое значение
        try {
            int[] h = analyzer.parseHours("8;8;8;8;8");
            if (analyzer.total(h) == 40 && analyzer.overtimeDays(h) == 0) {
                passed++;
            } else { failed++; System.out.println("FAIL 1"); }
        } catch (Exception e) { failed++; System.out.println("FAIL 1: " + e.getMessage()); }

        // 2. Нижняя граница (0)
        try {
            int[] h = analyzer.parseHours("0;0;0;0;0");
            if (analyzer.total(h) == 0) {
                passed++;
            } else { failed++; System.out.println("FAIL 2"); }
        } catch (Exception e) { failed++; System.out.println("FAIL 2: " + e.getMessage()); }

        // 3. Верхняя граница (16)
        try {
            int[] h = analyzer.parseHours("16;16;16;16;16");
            if (analyzer.total(h) == 80 && analyzer.weeklyOvertime(h) == 40) {
                passed++;
            } else { failed++; System.out.println("FAIL 3"); }
        } catch (Exception e) { failed++; System.out.println("FAIL 3: " + e.getMessage()); }

        // 4. Пустая строка
        try {
            analyzer.parseHours("");
            failed++; System.out.println("FAIL 4: Ожидалось исключение для пустой строки");
        } catch (IllegalArgumentException e) {
            passed++;
        }

        // 5. Значение 17 (превышение верхней границы)
        try {
            analyzer.parseHours("8;8;17;8;8");
            failed++; System.out.println("FAIL 5: Ожидалось исключение для значения 17");
        } catch (IllegalArgumentException e) {
            passed++;
        }

        // 6. Неверный формат
        try {
            analyzer.parseHours("8;8;a;8;8");
            failed++; System.out.println("FAIL 6: Ожидалось исключение для неверного формата");
        } catch (IllegalArgumentException e) {
            passed++;
        }

        // 7. Неверное количество дней
        try {
            analyzer.parseHours("8;8;8;8");
            failed++; System.out.println("FAIL 7: Ожидалось исключение для неверного количества дней");
        } catch (IllegalArgumentException e) {
            passed++;
        }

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
