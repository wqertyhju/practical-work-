public class Sale {
    private final String id;
    private final String manager;
    private final String region;
    private final double amount;

    public Sale(String id, String manager, String region, double amount) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID не может быть пустым");
        if (manager == null || manager.trim().isEmpty()) throw new IllegalArgumentException("Менеджер не может быть пустым");
        if (region == null || region.trim().isEmpty()) throw new IllegalArgumentException("Регион не может быть пустым");
        if (amount < 0) throw new IllegalArgumentException("Сумма не может быть отрицательной");
        
        this.id = id;
        this.manager = manager;
        this.region = region;
        this.amount = amount;
    }

    public String getId() { return id; }
    public String getManager() { return manager; }
    public String getRegion() { return region; }
    public double getAmount() { return amount; }
}