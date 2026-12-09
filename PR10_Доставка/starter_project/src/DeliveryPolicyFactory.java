public class DeliveryPolicyFactory {
    public DeliveryPolicy get(DeliveryType type) {
        switch (type) {
            case STANDARD: return new StandardCourierPolicy();
            case EXPRESS: return new ExpressPolicy();
            case PICKUP: return new PickupPolicy();
            case DRONE: return new DronePolicy();
            default: throw new IllegalArgumentException("Неизвестный тип доставки");
        }
    }
}