public class BonusCalculator {
    // Ошибка в логике: граница строго больше 100000, а должна быть >=
    public double calculate(double sales) {
        if (sales < 0) throw new IllegalArgumentException("Продажи не могут быть отрицательными");
        if (sales > 100000) return sales * 0.15; // 15%
        return sales * 0.05; // 5%
    }
}