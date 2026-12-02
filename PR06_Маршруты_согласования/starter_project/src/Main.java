import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ApprovalRouter router = new ApprovalRouter();

        System.out.println("=== Маршрутизация заявки ===");
        
        try {
            System.out.print("Сумма заявки: ");
            long amount = Long.parseLong(scanner.nextLine().trim());

            System.out.print("Срочная? (true/false): ");
            boolean urgent = Boolean.parseBoolean(scanner.nextLine().trim());

            System.out.print("Уровень риска (LOW/MEDIUM/HIGH): ");
            RiskLevel risk = RiskLevel.valueOf(scanner.nextLine().trim().toUpperCase());

            System.out.print("Содержит персональные данные? (true/false): ");
            boolean pd = Boolean.parseBoolean(scanner.nextLine().trim());

            ApprovalRoute result = router.route(amount, urgent, risk, pd);
            
            System.out.println("---------------------------------");
            System.out.println("Маршрут согласования: " + result);
            System.out.println("---------------------------------");

        } catch (Exception e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}