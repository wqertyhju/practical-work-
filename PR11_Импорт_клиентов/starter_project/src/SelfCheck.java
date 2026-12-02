import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SelfCheck {
    public static void main(String[] args) throws IOException {
        int passed = 0, failed = 0;
        System.out.println("=== Запуск SelfCheck (PR11) ===");

        // Создаем временный файл для теста
        Path tempFile = Files.createTempFile("clients", ".csv");
        Files.write(tempFile, java.util.Arrays.asList(
            "name;inn;email",
            "Иван;1234567890;ivan@mail.ru",   // Корректно (10 цифр)
            "Петр;123456789012;petr@mail.ru", // Корректно (12 цифр)
            "Олег;12345;oleg@mail.ru",        // Ошибка ИНН
            "Анна;1234567890;anna.mail.ru",   // Ошибка Email (нет @)
            "Мария;1234567890;@mail.ru",      // Ошибка Email (пустая левая часть)
            "Сбой"                            // Ошибка формата
        ));

        ClientImporter importer = new ClientImporter();
        ImportResult result = importer.importFile(tempFile);

        // 1. Проверка количества принятых
        if (result.getAccepted() == 2) passed++; else { failed++; System.out.println("FAIL 1: Accepted = " + result.getAccepted()); }

        // 2. Проверка количества ошибок
        if (result.getErrors().size() == 4) passed++; else { failed++; System.out.println("FAIL 2: Errors = " + result.getErrors().size()); }

        // 3. Ошибка открытия файла
        try {
            importer.importFile(Path.of("nonexistent.csv"));
            failed++; System.out.println("FAIL 3");
        } catch (IOException e) { passed++; }

        // 4. Ошибка ИНН содержит правильный номер строки
        boolean foundInnError = result.getErrors().stream().anyMatch(e -> e.getLineNumber() == 4 && e.getReason().contains("валидации"));
        if (foundInnError) passed++; else { failed++; System.out.println("FAIL 4"); }

        // 5. Ошибка формата строки
        boolean foundFormatError = result.getErrors().stream().anyMatch(e -> e.getReason().contains("количество полей"));
        if (foundFormatError) passed++; else { failed++; System.out.println("FAIL 5"); }

        Files.deleteIfExists(tempFile);

        System.out.println("---------------------------------");
        System.out.println("Пройдено: " + passed + ", Провалено: " + failed);
        if (failed == 0) System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!"); else System.out.println("ЕСТЬ ОШИБКИ!");
    }
}