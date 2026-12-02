import java.util.ArrayList;
import java.util.List;

public class ImportResult {
    private int accepted = 0;
    private final List<ImportError> errors = new ArrayList<>();

    public void addAccepted() { accepted++; }
    public void addError(int line, String reason) { errors.add(new ImportError(line, reason)); }

    public int getAccepted() { return accepted; }
    public List<ImportError> getErrors() { return errors; }
}