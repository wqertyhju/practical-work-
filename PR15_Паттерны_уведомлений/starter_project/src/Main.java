public class Main {
    public static void main(String[] args) {
        NotificationService service = new NotificationService(new ChannelFactory());
        service.notify(ChannelType.EMAIL, "test@mail.ru", "Привет");
        service.notify(ChannelType.SMS, "+79991234567", "Код 1234");
        service.notify(ChannelType.INTERNAL, "ivanov", "Задача");
        service.notify(ChannelType.PUSH, "device-001", "Push");
    }
}