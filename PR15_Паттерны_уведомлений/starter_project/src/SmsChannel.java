public class SmsChannel implements NotificationChannel {
    @Override
    public boolean supports(String recipient) {
        return recipient != null && recipient.matches("\\+\\d{10,15}");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (!supports(recipient)) throw new IllegalArgumentException("Некорректный номер: " + recipient);
        System.out.println("SMS -> " + recipient + ": " + message);
        return true;
    }
}