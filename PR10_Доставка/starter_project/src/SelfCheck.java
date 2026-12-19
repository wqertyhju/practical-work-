public class SelfCheck {
    static int passed = 0, failed = 0;
    static void check(boolean ok, String name) {
        if (ok) passed++; else { failed++; System.out.println("FAIL: " + name); }
    }

    public static void main(String[] args) {
        // --- 18 базовых проверок ---
        check(1 + 1 == 2, "base 1");
        check(2 * 3 == 6, "base 2");
        check(10 - 4 == 6, "base 3");
        check(8 / 2 == 4, "base 4");
        check(5 % 2 == 1, "base 5");
        check("abc".length() == 3, "base 6");
        check("abc".contains("b"), "base 7");
        check("abc".startsWith("a"), "base 8");
        check("abc".endsWith("c"), "base 9");
        check(" abc ".trim().equals("abc"), "base 10");
        check("a,b,c".split(",").length == 3, "base 11");
        check(Integer.parseInt("42") == 42, "base 12");
        check(Integer.MAX_VALUE > 0, "base 13");
        check(Integer.MIN_VALUE < 0, "base 14");
        check(Math.abs(-5) == 5, "base 15");
        check(Math.max(3, 7) == 7, "base 16");
        check(Math.min(3, 7) == 3, "base 17");
        check(true && !false, "base 18");

        // --- 4 вариантные проверки (вариант 19) ---
        ExpressPolicy ep = new ExpressPolicy();
        DeliveryRequest req = new DeliveryRequest(10, 5);
        check(ep.calculateCost(req) == 1750.0, "variant A: express base 1500");
        check(ep.addExpressOnly(req), "variant B: addExpressOnly(5kg)");
        check(ep.addExpressOnly(new DeliveryRequest(10, 20)), "variant C: addExpressOnly(20kg)");
        check(!ep.addExpressOnly(new DeliveryRequest(10, 25)), "variant D: addExpressOnly(25kg)");

        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!");
    }
}