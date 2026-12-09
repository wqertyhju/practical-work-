package ru.edu.pr14;

public class BonusCalculator {
    // Вариант 4: граница KPI = 25%
    public static final double KPI_BOUNDARY = 25.0;
    public static final double BASE_COEFF = 1.0;
    public static final double HIGH_COEFF = 1.5;

    public double calculate(EmployeePerformance p) {
        if (p == null) throw new IllegalArgumentException("EmployeePerformance не может быть null");

        double coeff = (p.getKpiPercent() > KPI_BOUNDARY) ? HIGH_COEFF : BASE_COEFF;
        double bonus = p.getSalary() * coeff;

        // Рейтинг: 5 — +20%, 4 — +10%, 1-3 — без надбавки
        if (p.getRating() == 5) bonus *= 1.2;
        else if (p.getRating() == 4) bonus *= 1.1;

        // Стаж: от 5 лет — +10%, от 10 лет — +20%
        if (p.getYearsInt() >= 10) bonus *= 1.2;
        else if (p.getYearsInt() >= 5) bonus *= 1.1;

        return bonus;
    }
}