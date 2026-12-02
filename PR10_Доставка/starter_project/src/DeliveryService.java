public class DeliveryService {
    private final DeliveryPolicyFactory factory;

    public DeliveryService(DeliveryPolicyFactory factory) {
        this.factory = factory;
    }

    public double calculate(DeliveryType type, DeliveryRequest request) {
        DeliveryPolicy policy = factory.get(type);
        if (!policy.supports(request)) {
            throw new IllegalStateException("Выбранный способ доставки невозможен для данных параметров");
        }
        return policy.calculateCost(request);
    }
}