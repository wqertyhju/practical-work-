public class PickupPolicy implements DeliveryPolicy {
    @Override
    public boolean supports(DeliveryRequest request) {
        return request.getWeightKg() <= 50.0; // Самовывоз до 50 кг
    }

    @Override
    public double calculateCost(DeliveryRequest request) {
        if (!supports(request)) throw new IllegalArgumentException("Вес превышает лимит для самовывоза");
        return 0.0; // Бесплатно
    }
}