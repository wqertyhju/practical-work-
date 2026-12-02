public class StandardCourierPolicy implements DeliveryPolicy {
    @Override
    public boolean supports(DeliveryRequest request) {
        return request.getWeightKg() <= 20.0; // Ограничение по весу
    }

    @Override
    public double calculateCost(DeliveryRequest request) {
        if (!supports(request)) throw new IllegalArgumentException("Вес превышает лимит для стандартного курьера");
        return 300 + (request.getDistanceKm() * 15); // Базовая ставка + за км
    }
}