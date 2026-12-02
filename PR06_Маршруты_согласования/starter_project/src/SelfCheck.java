public class SelfCheck {
    public static void main(String[] args) {
        ApprovalRouter router = new ApprovalRouter();
        int passed = 0;
        int failed = 0;

        System.out.println("=== Запуск SelfCheck (Таблица решений) ===");

        // 1. PERSONAL DATA перекрывает всё (сумма огромная, риск HIGH, срочная)
        if (router.route(1_000_000, true, RiskLevel.HIGH, true) == ApprovalRoute.SECURITY_REVIEW) passed++;
        else { failed++; System.out.println("FAIL 1"); }

        // 2. HIGH RISK (сумма 600к, но риск важнее финансов)
        if (router.route(600_000, false, RiskLevel.HIGH, false) == ApprovalRoute.DIRECTOR_REVIEW) passed++;
        else { failed++; System.out.println("FAIL 2"); }

        // 3. FINANCE LIMIT (Ровно 500 000)
        if (router.route(500_000, false, RiskLevel.MEDIUM, false) == ApprovalRoute.FINANCE_REVIEW) passed++;
        else { failed++; System.out.println("FAIL 3"); }

        // 4. Ниже порога (499 999)
        if (router.route(499_999, false, RiskLevel.MEDIUM, false) == ApprovalRoute.STANDARD) passed++;
        else { failed++; System.out.println("FAIL 4"); }

        // 5. Выше порога (500 001)
        if (router.route(500_001, true, RiskLevel.LOW, false) == ApprovalRoute.FINANCE_REVIEW) passed++;
        else { failed++; System.out.println("FAIL 5"); }

        // 6. FAST TRACK (Срочная, 100к)
        if (router.route(100_000, true, RiskLevel.LOW, false) == ApprovalRoute.FAST_TRACK) passed++;
        else { failed++; System.out.println("FAIL 6"); }

        // 7. STANDARD (Не срочная, 100к)
        if (router.route(100_000, false, RiskLevel.LOW, false) == ApprovalRoute.STANDARD) passed++;
        else { failed++; System.out.println("FAIL 7"); }

        // 8. Срочная, но ровно 500к (Финансы перекрывают срочность)
        if (router.route(500_000, true, RiskLevel.LOW, false) == ApprovalRoute.FINANCE_REVIEW) passed++;
        else { failed++; System.out.println("FAIL 8"); }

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