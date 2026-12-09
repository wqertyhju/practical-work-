public class EmailChannel implements NotificationChannel {
    @Override
    public boolean supports(String recipient) {
        return recipient != null && recipient.contains("@") && recipient.indexOf("@") > 0
                && recipient.indexOf("@") < recipient.length() - 1;
    }

    @Override
    public boolean send(String recipient, String message) {
        if (!supports(recipient)) throw new IllegalArgumentException("Некорректный email: " + recipient);
        System.out.println("Email -> " + recipient + ": " + message);
        return true;
    }
}