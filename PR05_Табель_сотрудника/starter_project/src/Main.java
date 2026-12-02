import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TimesheetAnalyzer analyzer = new TimesheetAnalyzer();

        System.out.println("=== Анализ табеля сотрудника ===");
        System.out.println("Введите часы за 5 дней через точку с запятой (например, 8;8;10;8;6):");

        String input = scanner.nextLine();

        try {
            int[] hours = analyzer.parseHours(input);

            int total = analyzer.total(hours);
            double avg = analyzer.average(hours);
            int overtimeDays = analyzer.overtimeDays(hours);
            int weeklyOvertime = analyzer.weeklyOvertime(hours);

            System.out.println("---------------------------------");
            System.out.println("Суммарное время: " + total + " ч.");
            System.out.printf("Среднее время: %.2f ч.%n", avg);
            System.out.println("Дней с переработкой: " + overtimeDays);
            System.out.println("Недельная переработка: " + weeklyOvertime + " ч.");
            System.out.println("---------------------------------");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
