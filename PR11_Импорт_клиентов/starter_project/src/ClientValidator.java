public class ClientValidator {
    public boolean validate(ClientDraft draft) {
        // ИНН 10 или 12 цифр
        if (draft.inn == null || !draft.inn.matches("\\d{10}|\\d{12}")) return false;
        
        // Email: один @, непустые части
        if (draft.email == null) return false;
        String[] parts = draft.email.split("@", -1);
        if (parts.length != 2 || parts[0].isEmpty() || parts[1].isEmpty()) return false;

        return true;
    }
}