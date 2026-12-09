package ru.edu.pr14;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class BonusCalculatorTest {
    private final BonusCalculator calc = new BonusCalculator();

    // 1. Типовой расчёт
    @Test
    void typicalCalculation() {
        EmployeePerformance p = new EmployeePerformance(100000, 50, 5, 10);
        double expected = 100000 * 1.5 * 1.2 * 1.2;
        assertEquals(expected, calc.calculate(p), 0.01);
    }

    // 2. Граница KPI: ровно 25 — базовый
    @Test
    void kpiBoundary25Base() {
        EmployeePerformance p = new EmployeePerformance(1000, 25.0, 3, 0);
        assertEquals(1000.0, calc.calculate(p), 0.01);
    }

    // 3. Граница KPI: 25.01 — повышенный
    @Test
    void kpiBoundary25High() {
        EmployeePerformance p = new EmployeePerformance(1000, 25.01, 3, 0);
        assertEquals(1500.0, calc.calculate(p), 0.01);
    }

    // 4. Граница KPI: 24.99 — базовый
    @Test
    void kpiBoundary2499Base() {
        EmployeePerformance p = new EmployeePerformance(1000, 24.99, 3, 0);
        assertEquals(1000.0, calc.calculate(p), 0.01);
    }

    // 5. KPI 80 (из методички) — повышенный
    @Test
    void kpi80High() {
        EmployeePerformance p = new EmployeePerformance(1000, 80.0, 3, 0);
        assertEquals(1500.0, calc.calculate(p), 0.01);
    }

    // 6. Отрицательная зарплата
    @Test
    void negativeSalaryThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            new EmployeePerformance(-1, 50, 3, 0));
    }

    // 7. Отрицательный KPI
    @Test
    void negativeKpiThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            new EmployeePerformance(1000, -1, 3, 0));
    }

    // 8. Рейтинг вне диапазона
    @Test
    void invalidRatingThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            new EmployeePerformance(1000, 50, 6, 0));
    }

    // 9. Null в calculate
    @Test
    void nullPerformanceThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(null));
    }

    // 10. Стаж 0 — корректно
    @Test
    void zeroExperience() {
        EmployeePerformance p = new EmployeePerformance(1000, 50, 3, 0);
        assertEquals(1500.0, calc.calculate(p), 0.01);
    }

    // 11. Параметризованный тест
    @ParameterizedTest
    @CsvSource({
        "1000, 25.0, 1000.0",
        "1000, 25.01, 1500.0",
        "1000, 24.99, 1000.0",
        "2000, 50.0, 3000.0"
    })
    void parameterizedKpi(double salary, double kpi, double expected) {
        EmployeePerformance p = new EmployeePerformance(salary, kpi, 3, 0);
        assertEquals(expected, calc.calculate(p), 0.01);
    }
}