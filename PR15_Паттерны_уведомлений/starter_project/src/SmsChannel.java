public class SmsChannel implements NotificationChannel {
    @Override
    public boolean supports(String recipient) {
        // Должен начинаться с + и содержать только цифры
        return recipient != null && recipient.matches("\\+\\d{10,15}");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (!supports(recipient)) throw new IllegalArgumentException("Некорректный номер телефона");
        System.out.println("SMS отправлено на " + recipient + ": " + message);
        return true;
    }
}