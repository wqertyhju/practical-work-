public class StockItem {
    private final String code;
    private final String name;
    private final Category category;
    private int quantity;

    public StockItem(String code, String name, Category category, int quantity) {
        if (code == null || code.trim().isEmpty()) throw new IllegalArgumentException("Код не может быть пустым");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Имя не может быть пустым");
        if (category == null) throw new IllegalArgumentException("Категория обязательна");
        if (quantity < 0) throw new IllegalArgumentException("Начальное количество не может быть отрицательным");
        this.code = code;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public int getQuantity() { return quantity; }

    public void increase(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Приход должен быть > 0");
        this.quantity += amount;
    }

    public void decrease(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Выдача должна быть > 0");
        if (this.quantity - amount < 0) throw new IllegalStateException("Остаток не может стать отрицательным");
        this.quantity -= amount;
    }
}