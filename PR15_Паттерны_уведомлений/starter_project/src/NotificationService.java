public class NotificationService {
    private final ChannelFactory factory;

    public NotificationService(ChannelFactory factory) {
        if (factory == null) throw new IllegalArgumentException("Фабрика не может быть null");
        this.factory = factory;
    }

    public boolean notify(ChannelType type, String recipient, String message) {
        if (type == null) throw new IllegalArgumentException("Тип канала не может быть null");
        NotificationChannel channel = factory.get(type);
        if (!channel.supports(recipient)) {
            throw new IllegalArgumentException("Канал " + type + " не поддерживает адресата: " + recipient);
        }
        return channel.send(recipient, message);
    }
}