public class NotificationService {
    private final ChannelFactory factory;

    public NotificationService(ChannelFactory factory) {
        this.factory = factory;
    }

    public boolean notify(ChannelType type, String recipient, String message) {
        NotificationChannel channel = factory.get(type);
        if (!channel.supports(recipient)) {
            throw new IllegalArgumentException("Канал не поддерживает данного адресата");
        }
        return channel.send(recipient, message);
    }
}