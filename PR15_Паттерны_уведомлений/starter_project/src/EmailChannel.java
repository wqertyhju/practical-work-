public class EmailChannel implements NotificationChannel {
    @Override
    public boolean supports(String recipient) {
        return recipient != null && recipient.contains("@");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (!supports(recipient)) throw new IllegalArgumentException("Некорректный email");
        System.out.println("Email отправлен на " + recipient + ": " + message);
        return true;
    }
}