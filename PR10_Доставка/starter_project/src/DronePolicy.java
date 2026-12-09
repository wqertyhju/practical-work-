public class DronePolicy implements DeliveryPolicy {
    private static final double BASE_COST = 1000.0;
    private static final double COST_PER_KM = 25.0; // Вариант 4: стоимость километра = 25

    @Override
    public boolean supports(DeliveryRequest request) {
        // Дрон возит только лёгкие грузы (до 5 кг)
        return request.getWeightKg() <= 5.0;
    }

    @Override
    public double calculateCost(DeliveryRequest request) {
        if (!supports(request)) {
            throw new IllegalArgumentException("Вес превышает лимит для дрон-доставки (5 кг)");
        }
        return BASE_COST + request.getDistanceKm() * COST_PER_KM;
    }
}