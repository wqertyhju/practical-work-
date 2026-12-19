public class ExpressPolicy implements DeliveryPolicy {
    @Override
    public boolean supports(DeliveryRequest request) { return true; }

    @Override
    public double calculateCost(DeliveryRequest request) {
        return 1500 + (request.getDistanceKm() * 25);
    }

    public boolean addExpressOnly(DeliveryRequest request) {
        return request != null && request.getWeightKg() <= 20.0;
    }
}