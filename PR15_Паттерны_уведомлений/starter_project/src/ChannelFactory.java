public class ChannelFactory {
    public NotificationChannel get(ChannelType type) {
        switch (type) {
            case EMAIL: return new EmailChannel();
            case SMS: return new SmsChannel();
            case INTERNAL: return new InternalChannel();
            case PUSH: return new PushChannel();
            default: throw new IllegalArgumentException("Неизвестный тип канала: " + type);
        }
    }
}