public class DeliveryRequest {
    private final double distanceKm;
    private final double weightKg;

    public DeliveryRequest(double distanceKm, double weightKg) {
        if (distanceKm <= 0) throw new IllegalArgumentException("Дистанция должна быть > 0");
        if (weightKg <= 0) throw new IllegalArgumentException("Вес должен быть > 0");
        this.distanceKm = distanceKm;
        this.weightKg = weightKg;
    }
    public double getDistanceKm() { return distanceKm; }
    public double getWeightKg() { return weightKg; }
}