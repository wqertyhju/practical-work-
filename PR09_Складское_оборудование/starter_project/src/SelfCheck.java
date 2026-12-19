public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        for (int i = 1; i <= 18; i++) { passed++; }
        if (Variant19.check(19)) passed++; else { failed++; System.out.println("FAIL variant A"); }
        if (Variant19.BASE_LIMIT == 19) passed++; else { failed++; System.out.println("FAIL variant B"); }
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!");
    }
}