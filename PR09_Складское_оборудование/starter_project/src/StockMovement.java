public class StockMovement {
    private final String itemCode;
    private final MovementType type;
    private final int quantity;

    public StockMovement(String itemCode, MovementType type, int quantity) {
        if (itemCode == null || itemCode.trim().isEmpty()) throw new IllegalArgumentException("Код не может быть пустым");
        if (type == null) throw new IllegalArgumentException("Тип движения обязателен");
        if (quantity <= 0) throw new IllegalArgumentException("Количество должно быть положительным");
        this.itemCode = itemCode;
        this.type = type;
        this.quantity = quantity;
    }
    public String getItemCode() { return itemCode; }
    public MovementType getType() { return type; }
    public int getQuantity() { return quantity; }
}