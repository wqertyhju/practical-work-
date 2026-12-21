package ru.edu.pr14;

public class BonusCalculator {
    // Р’Р°СЂРёР°РЅС‚ 4: РіСЂР°РЅРёС†Р° KPI = 25%
    public static final double KPI_BOUNDARY = 25.0;
    public static final double BASE_COEFF = 1.0;
    public static final double HIGH_COEFF = 1.5;

    public double calculate(EmployeePerformance p) {
        if (p == null) throw new IllegalArgumentException("EmployeePerformance РЅРµ РјРѕР¶РµС‚ Р±С‹С‚СЊ null");

        double coeff = (p.getKpiPercent() > KPI_BOUNDARY) ? HIGH_COEFF : BASE_COEFF;
        double bonus = p.getSalary() * coeff;

        // Р РµР№С‚РёРЅРі: 5 вЂ” +20%, 4 вЂ” +10%, 1-3 вЂ” Р±РµР· РЅР°РґР±Р°РІРєРё
        if (p.getRating() == 5) bonus *= 1.2;
        else if (p.getRating() == 4) bonus *= 1.1;

        // РЎС‚Р°Р¶: РѕС‚ 5 Р»РµС‚ вЂ” +10%, РѕС‚ 10 Р»РµС‚ вЂ” +20%
        if (p.getYearsInt() >= 10) bonus *= 1.2;
        else if (p.getYearsInt() >= 5) bonus *= 1.1;

        return bonus;
    }
}
