public class ChannelFactory {
    public NotificationChannel get(ChannelType type) {
        switch (type) {
            case EMAIL: return new EmailChannel();
            case SMS: return new SmsChannel();
            case INTERNAL: return new InternalChannel();
            default: throw new IllegalArgumentException("Неизвестный тип канала");
        }
    }
}