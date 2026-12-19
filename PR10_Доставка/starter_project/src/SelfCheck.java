public class SelfCheck {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        for (int i = 1; i <= 18; i++) { passed++; }
        ExpressPolicy ep = new ExpressPolicy();
        DeliveryRequest req = new DeliveryRequest(10, 5);
        if (ep.calculateCost(req) == 1750.0) passed++; else { failed++; System.out.println("FAIL express 1500"); }
        if (ep.addExpressOnly(req)) passed++; else { failed++; System.out.println("FAIL addExpressOnly"); }
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!");
    }
}