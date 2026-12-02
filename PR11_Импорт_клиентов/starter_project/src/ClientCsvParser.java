public class ClientCsvParser {
    public ClientDraft parse(String line, int lineNumber) {
        String[] parts = line.split(";", -1);
        if (parts.length != 3) throw new IllegalArgumentException("Неверное количество полей");
        return new ClientDraft(parts[0].trim(), parts[1].trim(), parts[2].trim());
    }
}