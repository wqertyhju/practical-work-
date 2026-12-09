package ru.edu.pr14;

public class SelfCheck {
    public static void main(String[] args) {
        BonusCalculator calc = new BonusCalculator();
        int passed = 0, failed = 0;
        System.out.println("=== SelfCheck PR14 ===");

        // 1. Типовой расчёт
        try {
            double b = calc.calculate(new EmployeePerformance(100000, 50, 5, 10));
            if (b > 0) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 2. Граница KPI 25 (базовый)
        try {
            double b = calc.calculate(new EmployeePerformance(1000, 25.0, 3, 0));
            if (b == 1000.0) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 3. KPI 25.01 (повышенный)
        try {
            double b = calc.calculate(new EmployeePerformance(1000, 25.01, 3, 0));
            if (b == 1500.0) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 4. KPI 24.99 (базовый)
        try {
            double b = calc.calculate(new EmployeePerformance(1000, 24.99, 3, 0));
            if (b == 1000.0) passed++; else failed++;
        } catch (Exception e) { failed++; }

        // 5. Отрицательная зарплата
        try {
            new EmployeePerformance(-1, 50, 3, 0);
            failed++;
        } catch (IllegalArgumentException e) { passed++; }

        // 6. Отрицательный KPI
        try {
            new EmployeePerformance(1000, -1, 3, 0);
            failed++;
        } catch (IllegalArgumentException e) { passed++; }

        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
    }
}