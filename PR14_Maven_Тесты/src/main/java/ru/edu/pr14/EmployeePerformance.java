package ru.edu.pr14;

public class EmployeePerformance {
    private final double salary;
    private final double kpiPercent;
    private final int rating;
    private final int yearsInt;

    public EmployeePerformance(double salary, double kpiPercent, int rating, int yearsInt) {
        if (salary < 0) throw new IllegalArgumentException("Зарплата не может быть отрицательной");
        if (kpiPercent < 0) throw new IllegalArgumentException("KPI не может быть отрицательным");
        if (rating < 1 || rating > 5) throw new IllegalArgumentException("Рейтинг должен быть от 1 до 5");
        if (yearsInt < 0) throw new IllegalArgumentException("Стаж не может быть отрицательным");
        this.salary = salary;
        this.kpiPercent = kpiPercent;
        this.rating = rating;
        this.yearsInt = yearsInt;
    }

    public double getSalary() { return salary; }
    public double getKpiPercent() { return kpiPercent; }
    public int getRating() { return rating; }
    public int getYearsInt() { return yearsInt; }
}