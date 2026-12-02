public class ExpressPolicy implements DeliveryPolicy {
    @Override
    public boolean supports(DeliveryRequest request) {
        return true; // Экспресс может возить всё
    }

    @Override
    public double calculateCost(DeliveryRequest request) {
        return 500 + (request.getDistanceKm() * 25); // Дороже за км
    }
}