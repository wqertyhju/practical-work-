public class ExpressPolicy implements DeliveryPolicy {
    @Override
    public boolean supports(DeliveryRequest request) {
        return true;
    }

    @Override
    public double calculateCost(DeliveryRequest request) {
        // Часть А варианта 19: базовая стоимость экспресса 1500
        return 1500 + (request.getDistanceKm() * 25);
    }

    // Часть Б варианта 19
    public boolean addExpressOnly(DeliveryRequest request) {
        return request != null && request.getWeightKg() <= 20.0;
    }
}