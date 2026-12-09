public class PushChannel implements NotificationChannel {
    public static final int MAX_MESSAGE_LENGTH = 25; // Вариант 4: лимит длины сообщения

    @Override
    public boolean supports(String recipient) {
        // Push-адресат: device-id (буквы/цифры/дефис)
        return recipient != null && recipient.matches("[A-Za-z0-9-]{3,}");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (!supports(recipient)) throw new IllegalArgumentException("Некорректный device-id: " + recipient);
        if (message == null) throw new IllegalArgumentException("Сообщение не может быть null");
        if (message.length() > MAX_MESSAGE_LENGTH) {
            throw new IllegalArgumentException("Сообщение для push превышает " + MAX_MESSAGE_LENGTH + " символов");
        }
        System.out.println("Push -> " + recipient + ": " + message);
        return true;
    }
}