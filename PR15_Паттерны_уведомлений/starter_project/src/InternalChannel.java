public class InternalChannel implements NotificationChannel {
    @Override
    public boolean supports(String recipient) {
        return recipient != null && !recipient.isEmpty() && !recipient.contains("@") && !recipient.startsWith("+");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (!supports(recipient)) throw new IllegalArgumentException("Некорректный внутренний логин");
        System.out.println("Внутреннее сообщение отправлено пользователю " + recipient + ": " + message);
        return true;
    }
}