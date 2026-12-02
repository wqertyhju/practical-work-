public interface NotificationChannel {
    boolean supports(String recipient);
    boolean send(String recipient, String message);
}