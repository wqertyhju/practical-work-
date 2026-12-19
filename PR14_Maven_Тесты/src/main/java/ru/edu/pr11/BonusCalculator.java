package ru.edu.pr11;

public class BonusCalculator {
    public static final int BASE_LIMIT = 19;

    public double calculate(double sales) {
        if (sales < 0) throw new IllegalArgumentException("Продажи не могут быть отрицательными");
        if (sales >= 100000) return sales * 0.15;
        return sales * 0.05;
    }

    // Часть Б варианта 19: новый метод-проверка
    public boolean checkThreshold(double sales) {
        return sales >= BASE_LIMIT;
    }
}