package ru.edu.pr14;

public class Main {
    public static void main(String[] args) {
        BonusCalculator calc = new BonusCalculator();
        EmployeePerformance p = new EmployeePerformance(100000, 50, 5, 10);
        System.out.println("Премия: " + calc.calculate(p));
    }
}