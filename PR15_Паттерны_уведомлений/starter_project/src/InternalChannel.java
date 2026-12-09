public class InternalChannel implements NotificationChannel {
    @Override
    public boolean supports(String recipient) {
        return recipient != null && !recipient.isEmpty()
                && !recipient.contains("@") && !recipient.startsWith("+");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (!supports(recipient)) throw new IllegalArgumentException("Некорректный логин: " + recipient);
        System.out.println("Internal -> " + recipient + ": " + message);
        return true;
    }
}