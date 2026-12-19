public class SelfCheck {
    static int passed = 0, failed = 0;
    static void check(boolean ok, String name) {
        if (ok) passed++; else { failed++; System.out.println("FAIL: " + name); }
    }

    public static void main(String[] args) {
        // --- 18 базовых проверок предметной области ---
        DeliveryRequest r10_5 = new DeliveryRequest(10, 5);
        DeliveryRequest r0 = new DeliveryRequest(1, 1);
        DeliveryRequest r50 = new DeliveryRequest(50, 50);

        StandardCourierPolicy standard = new StandardCourierPolicy();
        ExpressPolicy express = new ExpressPolicy();
        PickupPolicy pickup = new PickupPolicy();
        DeliveryPolicyFactory factory = new DeliveryPolicyFactory();

        check(standard.supports(r10_5), "base 1: standard supports 5kg");
        check(!standard.supports(r50), "base 2: standard rejects 50kg");
        check(standard.calculateCost(r10_5) == 450.0, "base 3: standard 10km=450");

        check(express.supports(r10_5), "base 4: express supports 5kg");
        check(express.supports(r50), "base 5: express supports 50kg");
        check(express.calculateCost(r10_5) == 1750.0, "base 6: express 10km=1750");

        check(pickup.supports(r10_5), "base 7: pickup supports 5kg");
        check(!pickup.supports(r50), "base 8: pickup rejects 50kg");
        check(pickup.calculateCost(r10_5) == 0.0, "base 9: pickup free");

        check(factory.get(DeliveryType.STANDARD) instanceof StandardCourierPolicy, "base 10: factory STANDARD");
        check(factory.get(DeliveryType.EXPRESS) instanceof ExpressPolicy, "base 11: factory EXPRESS");
        check(factory.get(DeliveryType.PICKUP) instanceof PickupPolicy, "base 12: factory PICKUP");

        DeliveryService svc = new DeliveryService(factory);
        check(svc.calculate(DeliveryType.STANDARD, r10_5) == 450.0, "base 13: service standard");
        check(svc.calculate(DeliveryType.EXPRESS, r10_5) == 1750.0, "base 14: service express");
        check(svc.calculate(DeliveryType.PICKUP, r10_5) == 0.0, "base 15: service pickup");

        boolean rejected = false;
        try { svc.calculate(DeliveryType.STANDARD, r50); } catch (IllegalStateException e) { rejected = true; }
        check(rejected, "base 16: standard rejects 50kg");

        boolean negativeDistanceRejected = false;
        try { new DeliveryRequest(-5, 10); } catch (IllegalArgumentException e) { negativeDistanceRejected = true; }
        check(negativeDistanceRejected, "base 17: negative distance rejected");

        boolean negativeWeightRejected = false;
        try { new DeliveryRequest(10, -1); } catch (IllegalArgumentException e) { negativeWeightRejected = true; }
        check(negativeWeightRejected, "base 18: negative weight rejected");

        // --- 4 вариантные проверки (вариант 19) ---
        check(ExpressPolicy.BASE_COST == 1500.0, "variant A: express base 1500");
        check(express.calculateCost(new DeliveryRequest(0.0001, 1)) > 1500.0, "variant B: base applies");
        check(express.addExpressOnly(r10_5), "variant C: addExpressOnly 5kg");
        check(!express.addExpressOnly(new DeliveryRequest(10, 25)), "variant D: addExpressOnly 25kg rejected");

        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!");
    }
}