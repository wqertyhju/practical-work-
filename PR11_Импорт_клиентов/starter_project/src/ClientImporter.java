import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ClientImporter {
    private final ClientCsvParser parser = new ClientCsvParser();
    private final ClientValidator validator = new ClientValidator();
    
    public ImportResult importFile(Path path) throws IOException {
        ImportResult result = new ImportResult();
        List<String> lines;
        
        try {
            lines = Files.readAllLines(path); // Чтение всего файла
        } catch (IOException e) {
            throw new IOException("Ошибка открытия файла: " + e.getMessage());
        }

        // Пропускаем заголовок (первую строку)
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.trim().isEmpty()) continue;

            try {
                ClientDraft draft = parser.parse(line, i + 1);
                if (validator.validate(draft)) {
                    result.addAccepted();
                } else {
                    result.addError(i + 1, "Ошибка валидации данных (ИНН или Email)");
                }
            } catch (Exception e) {
                result.addError(i + 1, e.getMessage());
            }
        }
        return result;
    }
}