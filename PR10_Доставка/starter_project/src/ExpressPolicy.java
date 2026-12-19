public class ExpressPolicy implements DeliveryPolicy {
    public static final double BASE_COST = 1500;
    public static final double PER_KM = 25;
    public static final double MAX_EXPRESS_WEIGHT = 20.0;

    @Override
    public boolean supports(DeliveryRequest request) {
        return request != null;
    }

    @Override
    public double calculateCost(DeliveryRequest request) {
        return BASE_COST + (request.getDistanceKm() * PER_KM);
    }

    // Часть Б варианта 19: экспресс допустим только для лёгких отправлений
    public boolean addExpressOnly(DeliveryRequest request) {
        return request != null && request.getWeightKg() <= MAX_EXPRESS_WEIGHT;
    }
}